package com.northfield.menuatlas.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class AllergenType(
    val code: String,
    val defaultEnglishName: String,
    val commonAnaphylactic: Boolean,
) {
    PEANUTS("PNT", "Peanuts", true),
    TREE_NUTS("NUT", "Tree Nuts", true),
    MILK("MLK", "Dairy / Milk", false),
    EGGS("EGG", "Eggs", false),
    WHEAT_GLUTEN("GLT", "Wheat / Gluten", false),
    SOY("SOY", "Soy", false),
    FISH("FSH", "Fish", true),
    CRUSTACEANS("SHL", "Crustaceans / Shellfish", true),
    MOLLUSCS("MOL", "Molluscs", true),
    SESAME("SES", "Sesame", true),
    MUSTARD("MST", "Mustard", false),
    CELERY("CEL", "Celery", false),
    LUPIN("LPN", "Lupin", false),
    SULPHITES("SLF", "Sulphites", false),
}

@Serializable
enum class AllergenSeverity {
    SEVERE_ANAPHYLAXIS,
    INTOLERANCE,
}

@Serializable
enum class DishRiskLevel {
    SAFE,
    CAUTION,
    DANGER,
}

data class CulinaryHiddenBase(
    val keyword: String,
    val allergens: Set<AllergenType>,
    val explanation: String,
)

@Serializable
data class DishAllergenFinding(
    val dishName: String,
    val rawLine: String,
    val riskLevel: DishRiskLevel,
    val matchedAllergens: List<AllergenType> = emptyList(),
    val hiddenBases: List<String> = emptyList(),
    val negatedTerms: List<String> = emptyList(),
    val crossContaminationNotes: List<String> = emptyList(),
    val customTriggerHits: List<String> = emptyList(),
    val cookingMethod: String = "",
    val flavorProfile: String = "",
)

@Serializable
data class MenuAnalysisResult(
    val restaurantName: String,
    val dishes: List<DishAllergenFinding>,
    val highestRisk: DishRiskLevel,
    val engineSource: String,
    val usedAiDecoder: Boolean = false,
    val analyzedAtEpochMs: Long = System.currentTimeMillis(),
)

data class TravelLanguage(
    val code: String,
    val displayName: String,
    val nativeName: String,
    val isRtl: Boolean = false,
)

data class CrossContaminationRule(
    val iconType: CrossContamIconType,
    val englishRule: String,
    val localizedRule: String,
)

enum class CrossContamIconType {
    SHARED_FRYER,
    SHARED_GRILL_WOK,
    HIDDEN_BROTH_SAUCE,
    CLEAN_UTENSILS,
}

data class ChefCardPayload(
    val travelerName: String,
    val language: TravelLanguage,
    val emergencyHeadline: String,
    val severeWarningLine: String,
    val translatedAllergens: List<Pair<AllergenType, String>>,
    val crossContamRules: List<CrossContaminationRule>,
    val customTriggers: List<String>,
)
