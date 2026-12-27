package com.northfield.menuatlas.ui

import android.app.Application
import android.graphics.Bitmap
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.northfield.menuatlas.MenuAtlasApp
import com.northfield.menuatlas.MenuAtlasContainer
import com.northfield.menuatlas.domain.engine.MenuAllergenAnalyzer
import com.northfield.menuatlas.domain.model.AllergenType
import com.northfield.menuatlas.domain.model.DishAllergenFinding
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MenuAtlasViewModel @JvmOverloads constructor(
    application: Application,
    private val container: MenuAtlasContainer = (application as MenuAtlasApp).container,
) : AndroidViewModel(application) {

    private val stateFlow = MutableStateFlow(MenuAtlasUiState())
    val uiState: StateFlow<MenuAtlasUiState> = stateFlow.asStateFlow()

    val session: MenuAtlasSessionDelegate = MenuAtlasSessionDelegate(
        container = container,
        scope = viewModelScope,
        onBanner = { msg -> stateFlow.update { it.copy(transientBanner = msg) } },
        onOpenPaywall = { openPaywall(true) },
    )

    val repo: MenuAtlasRepositoryDelegate = MenuAtlasRepositoryDelegate(
        appContext = application,
        container = container,
        scope = viewModelScope,
        onBanner = { msg -> stateFlow.update { it.copy(transientBanner = msg) } },
    )

    init {
        repo.seedInitialProfileIfEmpty()
        observeDataSources()
        container.billingRepository.startConnectionAndRefresh()
        container.cloudSyncRepository.refreshSessionState()
    }

    private fun observeDataSources() {
        viewModelScope.launch {
            combine(
                container.preferencesRepository.preferencesFlow,
                container.database.profileDao().observeAll(),
                container.database.dishJournalDao().observeAll(),
                container.database.menuScanDao().observeRecent(),
                container.billingRepository.entitlementState,
            ) { prefs, profileEntities, journal, scans, billing ->
                container.billingRepository.setDebugPreviewPro(prefs.debugProPreview)
                val profiles = profileEntities.map { repo.mapEntityToUi(it) }
                val effectiveBilling = billing.copy(isDebugPreviewPro = prefs.debugProPreview)
                Triple(prefs, profiles, effectiveBilling) to (journal to scans)
            }.collect { (firstTriple, secondPair) ->
                val (prefs, profiles, billing) = firstTriple
                val (journal, scans) = secondPair
                stateFlow.update { current ->
                    val defaultSelected = current.selectedMatrixProfileIds.ifEmpty {
                        profiles.map { it.id }.toSet()
                    }
                    current.copy(
                        preferences = prefs,
                        profiles = profiles,
                        selectedMatrixProfileIds = defaultSelected,
                        journalEntries = journal,
                        recentScans = scans,
                        billingState = billing,
                    )
                }
            }
        }
        viewModelScope.launch {
            container.cloudSyncRepository.syncState.collect { sync ->
                stateFlow.update { it.copy(syncState = sync) }
            }
        }
    }

    fun selectTab(tab: AtlasDeckTab) = stateFlow.update { it.copy(activeTab = tab) }

    fun flipChefCard() = stateFlow.update { it.copy(isChefCardFlipped = !it.isChefCardFlipped) }

    fun openFullScreenChefCard(open: Boolean) {
        stateFlow.update {
            it.copy(
                activeTab = if (open) AtlasDeckTab.CHEF_CARD else it.activeTab,
                isFullScreenChefCard = open,
                isChefCardFlipped = if (open) true else it.isChefCardFlipped,
            )
        }
    }

    fun toggleAllergen(allergen: AllergenType) {
        val active = stateFlow.value.activeProfile
        val updatedSet = active.allergens.toMutableSet().apply {
            if (!add(allergen)) remove(allergen)
        }
        repo.persistProfile(active.copy(allergens = updatedSet))
    }

    fun updateCustomTriggers(rawCsv: String) {
        val active = stateFlow.value.activeProfile
        val triggers = rawCsv.split(",").map { it.trim() }.filter { it.isNotBlank() }.distinct().take(20)
        repo.persistProfile(active.copy(customTriggers = triggers))
    }

    fun toggleCombinedGroupMatrix(enabled: Boolean) {
        if (enabled && !stateFlow.value.billingState.effectiveIsPro) {
            openPaywall(true)
            return
        }
        stateFlow.update { it.copy(combinedGroupMatrixEnabled = enabled) }
    }

    fun toggleMatrixProfileMembership(profileId: String) {
        stateFlow.update { current ->
            val updated = current.selectedMatrixProfileIds.toMutableSet().apply {
                if (!add(profileId)) remove(profileId)
            }
            current.copy(selectedMatrixProfileIds = updated)
        }
    }

    fun updateMenuDraft(text: String) = stateFlow.update { it.copy(menuDraftText = text.take(8000)) }

    fun updateRestaurantDraft(name: String) =
        stateFlow.update { it.copy(restaurantDraftName = name.take(100)) }

    fun loadSampleMenu(
        restaurantName: String,
        sampleLines: String,
    ) = stateFlow.update { it.copy(restaurantDraftName = restaurantName, menuDraftText = sampleLines) }

    fun analyzeOfflineMenu() {
        val current = stateFlow.value
        val text = current.menuDraftText.trim()
        if (text.isBlank()) return
        val result = MenuAllergenAnalyzer.analyzeMenuText(
            rawMenuText = text,
            restaurantName = current.restaurantDraftName,
            activeAllergens = current.effectiveScanAllergens,
            customTriggers = current.effectiveCustomTriggers,
        )
        stateFlow.update { it.copy(analysisResult = result) }
        repo.persistScan(text, result)
    }

    fun analyzeWithGeminiPro(bitmap: Bitmap? = null) {
        val current = stateFlow.value
        if (!current.billingState.effectiveIsPro) {
            openPaywall(true)
            return
        }
        val text = current.menuDraftText.trim()
        if (text.isBlank() && bitmap == null) return
        viewModelScope.launch {
            stateFlow.update { it.copy(isAnalyzing = true) }
            val result = container.aiDecoderService.decodeMenu(
                rawMenuText = text,
                restaurantName = current.restaurantDraftName,
                activeAllergens = current.effectiveScanAllergens,
                customTriggers = current.effectiveCustomTriggers,
                bitmap = bitmap,
            )
            stateFlow.update { it.copy(isAnalyzing = false, analysisResult = result) }
            repo.persistScan(text, result)
        }
    }

    fun setCameraOpen(open: Boolean) = stateFlow.update { it.copy(isCameraOpen = open) }

    fun processCameraBitmapOcr(bitmap: Bitmap) {
        val lang = stateFlow.value.preferences.targetLanguageCode
        viewModelScope.launch {
            stateFlow.update { it.copy(isAnalyzing = true, isCameraOpen = false) }
            val ocrResult = container.ocrService.recognizeBitmapText(bitmap, lang)
            val recognizedText = ocrResult.getOrNull().orEmpty()
            if (recognizedText.isNotBlank()) {
                stateFlow.update { it.copy(menuDraftText = recognizedText, isAnalyzing = false) }
                analyzeOfflineMenu()
            } else {
                stateFlow.update {
                    it.copy(
                        isAnalyzing = false,
                        transientBanner = ocrResult.exceptionOrNull()?.localizedMessage
                            ?: "No text detected; adjust framing or paste menu lines.",
                    )
                }
            }
        }
    }

    fun inspectDish(dish: DishAllergenFinding?) = stateFlow.update { it.copy(inspectedDish = dish) }

    fun openPaywall(open: Boolean) = stateFlow.update { it.copy(isPaywallOpen = open) }

    fun openSettings(open: Boolean) = stateFlow.update { it.copy(isSettingsOpen = open) }

    fun clearTransientBanner() = stateFlow.update { it.copy(transientBanner = null) }
}
