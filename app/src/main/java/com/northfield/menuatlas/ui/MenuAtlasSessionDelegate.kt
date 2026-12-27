package com.northfield.menuatlas.ui

import android.app.Activity
import android.content.Context
import com.northfield.menuatlas.MenuAtlasContainer
import com.northfield.menuatlas.data.local.AllergenProfileEntity
import com.northfield.menuatlas.data.local.ThemePreference
import com.northfield.menuatlas.domain.engine.TravelCardPhrasebook
import com.northfield.menuatlas.domain.export.CsvBackupSanitizer
import com.northfield.menuatlas.domain.export.ImportedProfileRow
import com.northfield.menuatlas.domain.export.WalletPdfExporter
import com.northfield.menuatlas.widget.MenuAtlasGlanceWidget
import java.io.File
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MenuAtlasSessionDelegate(
    private val container: MenuAtlasContainer,
    private val scope: CoroutineScope,
    private val onBanner: (String) -> Unit,
    private val onOpenPaywall: () -> Unit,
) {
    fun setTheme(theme: ThemePreference) {
        scope.launch { container.preferencesRepository.setThemePreference(theme) }
    }

    fun setDynamicColor(enabled: Boolean) {
        scope.launch { container.preferencesRepository.setUseDynamicColor(enabled) }
    }

    fun setHighContrastCard(enabled: Boolean) {
        scope.launch { container.preferencesRepository.setHighContrastChefCard(enabled) }
    }

    fun setDebugProPreview(enabled: Boolean) {
        scope.launch { container.preferencesRepository.setDebugProPreview(enabled) }
    }

    fun launchPurchase(
        activity: Activity?,
        productId: String,
    ) {
        if (activity == null) return
        if (!container.billingRepository.launchPurchaseFlow(activity, productId)) {
            onBanner("Google Play Billing is unavailable in offline/preview mode.")
        }
    }

    fun restorePurchases() = container.billingRepository.restorePurchases()

    fun onHostResume() = container.billingRepository.onResumeReconcile()

    fun signInWithGoogle(activityContext: Context) {
        scope.launch { container.cloudSyncRepository.signInWithGoogle(activityContext) }
    }

    fun signOut() = container.cloudSyncRepository.signOut()

    fun syncNow(targetLanguageCode: String) {
        scope.launch {
            val profiles = withContext(Dispatchers.IO) { container.database.profileDao().getAllOnce() }
            val scans = withContext(Dispatchers.IO) { container.database.menuScanDao().getAllOnce() }
            val journal = withContext(Dispatchers.IO) { container.database.dishJournalDao().getAllOnce() }
            container.cloudSyncRepository.syncRecords(
                profiles = profiles,
                scans = scans,
                journal = journal,
                targetLanguageCode = targetLanguageCode,
            ).onSuccess { ts -> container.preferencesRepository.setLastSyncedEpochMs(ts) }
        }
    }

    fun exportWalletPdf(
        context: Context,
        state: MenuAtlasUiState,
    ): File? {
        if (!state.billingState.effectiveIsPro) {
            onOpenPaywall()
            return null
        }
        val lang = state.preferences.targetLanguageCode
        val cards = state.profiles.map { profile ->
            TravelCardPhrasebook.buildChefCard(
                travelerName = profile.name,
                languageCode = lang,
                activeAllergens = profile.allergens,
                customTriggers = profile.customTriggers,
            )
        }
        val file = WalletPdfExporter.exportChefCardPack(context, cards)
        onBanner("Wallet PDF allergen pack ready to share")
        return file
    }

    fun exportProfilesCsv(profiles: List<TravelerProfileUi>): String =
        CsvBackupSanitizer.exportProfilesToCsv(
            profiles.map { p ->
                ImportedProfileRow(p.id, p.name, p.targetLanguageCode, p.allergens, p.customTriggers)
            },
        )

    fun importProfilesCsv(
        appContext: Context,
        bytes: ByteArray,
    ) {
        scope.launch(Dispatchers.IO) {
            runCatching {
                val imported = CsvBackupSanitizer.parseProfilesFromCsv(bytes)
                val now = System.currentTimeMillis()
                val entities = imported.map { row ->
                    AllergenProfileEntity(
                        id = row.id,
                        name = row.name,
                        isActive = false,
                        activeAllergensCsv = row.allergens.joinToString(",") { it.name },
                        customTriggersCsv = row.customTriggers.joinToString(","),
                        targetLanguageCode = row.targetLanguageCode,
                        updatedAtEpochMs = now,
                    )
                }
                container.database.profileDao().upsertAll(entities)
                entities.size
            }.onSuccess { count ->
                onBanner("Imported $count profiles safely")
                MenuAtlasGlanceWidget.refreshAll(appContext)
            }.onFailure { err ->
                onBanner(err.localizedMessage ?: "Invalid CSV backup")
            }
        }
    }
}
