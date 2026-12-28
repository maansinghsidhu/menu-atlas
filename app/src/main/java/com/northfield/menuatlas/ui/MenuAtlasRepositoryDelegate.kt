package com.northfield.menuatlas.ui

import android.content.Context
import com.northfield.menuatlas.MenuAtlasContainer
import com.northfield.menuatlas.data.local.AllergenProfileEntity
import com.northfield.menuatlas.data.local.DishJournalEntity
import com.northfield.menuatlas.data.local.SavedMenuScanEntity
import com.northfield.menuatlas.data.local.UserPreferencesSnapshot
import com.northfield.menuatlas.domain.model.AllergenType
import com.northfield.menuatlas.domain.model.DishAllergenFinding
import com.northfield.menuatlas.domain.model.MenuAnalysisResult
import com.northfield.menuatlas.widget.MenuAtlasGlanceWidget
import java.util.UUID
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class MenuAtlasRepositoryDelegate(
    private val appContext: Context,
    private val container: MenuAtlasContainer,
    private val scope: CoroutineScope,
    private val onBanner: (String) -> Unit,
) {
    private val json = Json { ignoreUnknownKeys = true }

    fun seedInitialProfileIfEmpty() {
        scope.launch(Dispatchers.IO) {
            val dao = container.database.profileDao()
            if (dao.getAllOnce().isEmpty()) {
                dao.upsert(
                    AllergenProfileEntity(
                        id = UserPreferencesSnapshot.DEFAULT_PROFILE_ID,
                        name = "Primary Traveler",
                        isActive = true,
                        activeAllergensCsv = listOf(
                            AllergenType.PEANUTS.name,
                            AllergenType.TREE_NUTS.name,
                            AllergenType.CRUSTACEANS.name,
                        ).joinToString(","),
                        customTriggersCsv = "",
                        targetLanguageCode = "ja",
                        updatedAtEpochMs = System.currentTimeMillis(),
                    ),
                )
            }
        }
    }

    fun persistProfile(profile: TravelerProfileUi) {
        val entity = AllergenProfileEntity(
            id = profile.id,
            name = profile.name,
            isActive = profile.isActive,
            activeAllergensCsv = profile.allergens.joinToString(",") { it.name },
            customTriggersCsv = profile.customTriggers.joinToString(","),
            targetLanguageCode = profile.targetLanguageCode,
            updatedAtEpochMs = System.currentTimeMillis(),
        )
        scope.launch(Dispatchers.IO) {
            container.database.profileDao().upsert(entity)
            MenuAtlasGlanceWidget.refreshAll(appContext)
        }
    }

    fun addCompanionProfile(
        name: String,
        targetLanguageCode: String,
    ) {
        val clean = name.trim().take(40)
        if (clean.isBlank()) return
        val newId = "traveler_${UUID.randomUUID().toString().take(8)}"
        val entity = AllergenProfileEntity(
            id = newId,
            name = clean,
            isActive = false,
            activeAllergensCsv = AllergenType.MILK.name,
            customTriggersCsv = "",
            targetLanguageCode = targetLanguageCode,
            updatedAtEpochMs = System.currentTimeMillis(),
        )
        scope.launch(Dispatchers.IO) {
            container.database.profileDao().upsert(entity)
            container.preferencesRepository.setActiveProfileId(newId)
            MenuAtlasGlanceWidget.refreshAll(appContext)
        }
    }

    fun selectActiveProfile(profileId: String) {
        scope.launch {
            container.preferencesRepository.setActiveProfileId(profileId)
            MenuAtlasGlanceWidget.refreshAll(appContext)
        }
    }

    fun selectTargetLanguage(code: String) {
        scope.launch {
            container.preferencesRepository.setTargetLanguageCode(code)
            MenuAtlasGlanceWidget.refreshAll(appContext)
        }
    }

    fun persistScan(
        rawMenuText: String,
        result: MenuAnalysisResult,
    ) {
        scope.launch(Dispatchers.IO) {
            container.database.menuScanDao().upsert(
                SavedMenuScanEntity(
                    id = "scan_${UUID.randomUUID().toString().take(8)}",
                    restaurantName = result.restaurantName,
                    rawMenuText = rawMenuText.take(4000),
                    analyzedDishesJson = json.encodeToString(result.dishes),
                    highestRisk = result.highestRisk.name,
                    usedAiDecoder = result.usedAiDecoder,
                    createdAtEpochMs = result.analyzedAtEpochMs,
                ),
            )
        }
    }

    fun saveDishToJournal(
        dish: DishAllergenFinding,
        restaurantName: String,
    ) {
        val restaurant = restaurantName.ifBlank { "Travel Dining" }
        val entry = DishJournalEntity(
            id = "dish_${UUID.randomUUID().toString().take(8)}",
            dishName = dish.dishName,
            restaurantName = restaurant,
            safetyVerdict = dish.riskLevel.name,
            notes = dish.hiddenBases.firstOrNull()
                ?: dish.negatedTerms.firstOrNull()?.let { "Negated: $it" }
                ?: dish.rawLine.take(120),
            createdAtEpochMs = System.currentTimeMillis(),
        )
        scope.launch(Dispatchers.IO) {
            container.database.dishJournalDao().upsert(entry)
            onBanner("Saved dish to Traveler Journal")
        }
    }

    fun deleteJournalEntry(entryId: String) {
        scope.launch(Dispatchers.IO) {
            container.database.dishJournalDao().deleteById(entryId)
        }
    }

    fun mapEntityToUi(entity: AllergenProfileEntity): TravelerProfileUi {
        val parsedAllergens = entity.activeAllergensCsv.split(",")
            .mapNotNull { token -> runCatching { AllergenType.valueOf(token.trim()) }.getOrNull() }
            .toSet()
        val parsedTriggers = entity.customTriggersCsv.split(",")
            .map { it.trim() }
            .filter { it.isNotBlank() }
        return TravelerProfileUi(
            id = entity.id,
            name = entity.name,
            isActive = entity.isActive,
            allergens = parsedAllergens,
            customTriggers = parsedTriggers,
            targetLanguageCode = entity.targetLanguageCode,
        )
    }
}
