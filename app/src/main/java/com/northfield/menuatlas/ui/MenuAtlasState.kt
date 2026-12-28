package com.northfield.menuatlas.ui

import com.northfield.menuatlas.data.billing.BillingEntitlementState
import com.northfield.menuatlas.data.local.DishJournalEntity
import com.northfield.menuatlas.data.local.SavedMenuScanEntity
import com.northfield.menuatlas.data.local.UserPreferencesSnapshot
import com.northfield.menuatlas.data.sync.CloudSyncUiState
import com.northfield.menuatlas.domain.engine.TravelCardPhrasebook
import com.northfield.menuatlas.domain.model.AllergenType
import com.northfield.menuatlas.domain.model.ChefCardPayload
import com.northfield.menuatlas.domain.model.DishAllergenFinding
import com.northfield.menuatlas.domain.model.MenuAnalysisResult

enum class AtlasDeckTab {
    CHEF_CARD,
    SCANNER,
    ATLAS,
}

data class TravelerProfileUi(
    val id: String,
    val name: String,
    val isActive: Boolean,
    val allergens: Set<AllergenType>,
    val customTriggers: List<String>,
    val targetLanguageCode: String,
)

data class MenuAtlasUiState(
    val activeTab: AtlasDeckTab = AtlasDeckTab.CHEF_CARD,
    val isChefCardFlipped: Boolean = false,
    val isFullScreenChefCard: Boolean = false,
    val preferences: UserPreferencesSnapshot = UserPreferencesSnapshot(),
    val profiles: List<TravelerProfileUi> = emptyList(),
    val combinedGroupMatrixEnabled: Boolean = false,
    val selectedMatrixProfileIds: Set<String> = emptySet(),
    val journalEntries: List<DishJournalEntity> = emptyList(),
    val recentScans: List<SavedMenuScanEntity> = emptyList(),
    val menuDraftText: String = "",
    val restaurantDraftName: String = "",
    val analysisResult: MenuAnalysisResult? = null,
    val isAnalyzing: Boolean = false,
    val isCameraOpen: Boolean = false,
    val inspectedDish: DishAllergenFinding? = null,
    val isPaywallOpen: Boolean = false,
    val isSettingsOpen: Boolean = false,
    val billingState: BillingEntitlementState = BillingEntitlementState(),
    val syncState: CloudSyncUiState = CloudSyncUiState(),
    val transientBanner: String? = null,
) {
    val activeProfile: TravelerProfileUi
        get() = profiles.firstOrNull { it.id == preferences.activeProfileId }
            ?: profiles.firstOrNull()
            ?: TravelerProfileUi(
                id = UserPreferencesSnapshot.DEFAULT_PROFILE_ID,
                name = "Primary Traveler",
                isActive = true,
                allergens = setOf(AllergenType.PEANUTS, AllergenType.TREE_NUTS),
                customTriggers = emptyList(),
                targetLanguageCode = preferences.targetLanguageCode,
            )

    val effectiveScanAllergens: Set<AllergenType>
        get() = if (billingState.effectiveIsPro &&
            combinedGroupMatrixEnabled &&
            selectedMatrixProfileIds.isNotEmpty()
        ) {
            profiles.filter { it.id in selectedMatrixProfileIds }
                .flatMap { it.allergens }
                .toSet()
                .ifEmpty { activeProfile.allergens }
        } else {
            activeProfile.allergens
        }

    val effectiveCustomTriggers: Set<String>
        get() = if (billingState.effectiveIsPro &&
            combinedGroupMatrixEnabled &&
            selectedMatrixProfileIds.isNotEmpty()
        ) {
            profiles.filter { it.id in selectedMatrixProfileIds }
                .flatMap { it.customTriggers }
                .toSet()
        } else {
            activeProfile.customTriggers.toSet()
        }

    val chefCardPayload: ChefCardPayload
        get() = TravelCardPhrasebook.buildChefCard(
            travelerName = activeProfile.name,
            languageCode = preferences.targetLanguageCode,
            activeAllergens = effectiveScanAllergens,
            customTriggers = effectiveCustomTriggers.toList(),
        )
}
