package com.northfield.menuatlas.data.ai

import android.content.Context
import android.graphics.Bitmap
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.northfield.menuatlas.domain.engine.MenuAllergenAnalyzer
import com.northfield.menuatlas.domain.model.AllergenType
import com.northfield.menuatlas.domain.model.DishAllergenFinding
import com.northfield.menuatlas.domain.model.DishRiskLevel
import com.northfield.menuatlas.domain.model.MenuAnalysisResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class AiMenuResponseDto(
    val dishes: List<AiDishDto> = emptyList(),
)

@Serializable
data class AiDishDto(
    val dishName: String = "",
    val translatedSummary: String = "",
    val cookingMethod: String = "",
    val flavorProfile: String = "",
    val detectedAllergens: List<String> = emptyList(),
    val hiddenBases: List<String> = emptyList(),
    val crossContaminationNotes: List<String> = emptyList(),
    val negatedTerms: List<String> = emptyList(),
)

class MenuAiDecoderService(
    private val context: Context,
) {
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    suspend fun decodeMenu(
        rawMenuText: String,
        restaurantName: String,
        activeAllergens: Set<AllergenType>,
        customTriggers: Set<String>,
        bitmap: Bitmap? = null,
    ): MenuAnalysisResult = withContext(Dispatchers.IO) {
        val firebaseAvailable = runCatching {
            FirebaseApp.getApps(context).isNotEmpty()
        }.getOrDefault(false)

        if (firebaseAvailable && (rawMenuText.isNotBlank() || bitmap != null)) {
            val remoteResult = runCatching {
                callGeminiFlash(
                    rawMenuText = rawMenuText,
                    restaurantName = restaurantName,
                    activeAllergens = activeAllergens,
                    customTriggers = customTriggers,
                    bitmap = bitmap,
                )
            }.getOrNull()

            if (remoteResult != null && remoteResult.dishes.isNotEmpty()) {
                return@withContext remoteResult
            }
        }

        buildDeterministicFallback(
            rawMenuText = rawMenuText,
            restaurantName = restaurantName,
            activeAllergens = activeAllergens,
            customTriggers = customTriggers,
        )
    }

    private suspend fun callGeminiFlash(
        rawMenuText: String,
        restaurantName: String,
        activeAllergens: Set<AllergenType>,
        customTriggers: Set<String>,
        bitmap: Bitmap?,
    ): MenuAnalysisResult {
        val model = Firebase.ai.generativeModel(
            modelName = GEMINI_MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
            },
        )
        val allergenCodes = activeAllergens.joinToString(", ") { "${it.name} (${it.defaultEnglishName})" }
        val prompt = buildString {
            appendLine("Decode this restaurant menu for a traveler with severe food allergies.")
            appendLine("Active allergens to flag: $allergenCodes.")
            if (customTriggers.isNotEmpty()) {
                appendLine("Custom triggers: ${customTriggers.joinToString(", ")}.")
            }
            appendLine("Return strict JSON matching:")
            appendLine(
                "{\"dishes\":[{\"dishName\":\"...\",\"translatedSummary\":\"...\"," +
                    "\"cookingMethod\":\"...\",\"flavorProfile\":\"...\"," +
                    "\"detectedAllergens\":[\"PEANUTS\"],\"hiddenBases\":[\"...\"]," +
                    "\"crossContaminationNotes\":[\"...\"],\"negatedTerms\":[\"...\"]}]}",
            )
            if (rawMenuText.isNotBlank()) {
                appendLine("Menu text:")
                appendLine(rawMenuText.take(4000))
            }
        }

        val response = model.generateContent(
            content {
                if (bitmap != null) {
                    image(bitmap)
                }
                text(prompt)
            },
        )
        val text = response.text.orEmpty()
        val parsed = json.decodeFromString<AiMenuResponseDto>(text)
        return mapDtoToAnalysis(
            dto = parsed,
            restaurantName = restaurantName,
            activeAllergens = activeAllergens,
            customTriggers = customTriggers,
        )
    }

    internal fun mapDtoToAnalysis(
        dto: AiMenuResponseDto,
        restaurantName: String,
        activeAllergens: Set<AllergenType>,
        customTriggers: Set<String>,
    ): MenuAnalysisResult {
        val dishes = dto.dishes.map { item ->
            val aiAllergens = item.detectedAllergens.mapNotNull { code ->
                runCatching { AllergenType.valueOf(code.trim().uppercase()) }.getOrNull()
            }.filter { it in activeAllergens }.toSet()

            val deterministic = MenuAllergenAnalyzer.analyzeSingleDishLine(
                rawLine = "${item.dishName} ${item.translatedSummary} ${item.hiddenBases.joinToString(" ")}",
                activeAllergens = activeAllergens,
                customTriggers = customTriggers,
            )

            val combinedAllergens = (aiAllergens + deterministic.matchedAllergens).toList()
            val combinedHidden = (item.hiddenBases + deterministic.hiddenBases).distinct()
            val combinedCross = (item.crossContaminationNotes + deterministic.crossContaminationNotes)
                .distinct()
            val combinedNegated = (item.negatedTerms + deterministic.negatedTerms).distinct()

            val risk = when {
                combinedAllergens.isNotEmpty() || deterministic.customTriggerHits.isNotEmpty() ->
                    DishRiskLevel.DANGER
                combinedHidden.isNotEmpty() || combinedCross.isNotEmpty() -> DishRiskLevel.CAUTION
                else -> DishRiskLevel.SAFE
            }

            DishAllergenFinding(
                dishName = item.dishName.ifBlank { deterministic.dishName },
                rawLine = item.translatedSummary.ifBlank { deterministic.rawLine },
                riskLevel = risk,
                matchedAllergens = combinedAllergens,
                hiddenBases = combinedHidden,
                negatedTerms = combinedNegated,
                crossContaminationNotes = combinedCross,
                customTriggerHits = deterministic.customTriggerHits,
                cookingMethod = item.cookingMethod,
                flavorProfile = item.flavorProfile,
            )
        }

        val highest = when {
            dishes.any { it.riskLevel == DishRiskLevel.DANGER } -> DishRiskLevel.DANGER
            dishes.any { it.riskLevel == DishRiskLevel.CAUTION } -> DishRiskLevel.CAUTION
            else -> DishRiskLevel.SAFE
        }

        return MenuAnalysisResult(
            restaurantName = restaurantName.ifBlank { "Menu Decode" },
            dishes = dishes,
            highestRisk = highest,
            engineSource = "Gemini 2.5 Flash Live",
            usedAiDecoder = true,
        )
    }

    internal fun buildDeterministicFallback(
        rawMenuText: String,
        restaurantName: String,
        activeAllergens: Set<AllergenType>,
        customTriggers: Set<String>,
    ): MenuAnalysisResult {
        val baseResult = MenuAllergenAnalyzer.analyzeMenuText(
            rawMenuText = rawMenuText,
            restaurantName = restaurantName,
            activeAllergens = activeAllergens,
            customTriggers = customTriggers,
            engineSource = "Offline Culinary Preview",
        )
        val enrichedDishes = baseResult.dishes.map { dish ->
            val lower = dish.rawLine.lowercase()
            val method = inferCookingMethod(lower)
            val flavor = inferFlavorProfile(lower)
            dish.copy(cookingMethod = method, flavorProfile = flavor)
        }
        return baseResult.copy(dishes = enrichedDishes, usedAiDecoder = false)
    }

    private fun inferCookingMethod(lower: String): String = when {
        "tempura" in lower || "fried" in lower || "crispy" in lower -> "Deep-fried / battered"
        "ramen" in lower || "dashi" in lower || "broth" in lower || "soup" in lower ->
            "Simmered stock & broth"
        "grill" in lower || "satay" in lower || "yakitori" in lower -> "Char-grilled over open grate"
        "pasta" in lower || "carbonara" in lower || "risotto" in lower -> "Pan-emulsified sauce"
        else -> "Standard kitchen preparation"
    }

    private fun inferFlavorProfile(lower: String): String = when {
        "miso" in lower || "shoyu" in lower || "dashi" in lower -> "Savory umami & fermented tare"
        "satay" in lower || "peanut" in lower -> "Rich roasted nut & spice"
        "ghee" in lower || "paneer" in lower || "cream" in lower -> "Velvety dairy-rich spice"
        "balsamic" in lower || "ponzu" in lower -> "Bright acidic glaze"
        else -> "Balanced regional seasoning"
    }

    companion object {
        const val GEMINI_MODEL_NAME = "gemini-2.5-flash"
    }
}
