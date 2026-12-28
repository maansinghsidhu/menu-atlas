package com.northfield.menuatlas

import com.northfield.menuatlas.domain.engine.MenuAllergenAnalyzer
import com.northfield.menuatlas.domain.model.AllergenType
import com.northfield.menuatlas.domain.model.DishRiskLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MenuAllergenAnalyzerTest {

    @Test
    fun flagsHiddenCulinaryBasesAcrossWorldCuisines() {
        val menu = """
            Tonkotsu Ramen — rich pork broth with dashi and shoyu
            Chicken Satay — grilled skewers with satay glaze
            French Onion Gratin — simmered with roux and beurre
            Pad Thai — tamarind rice noodles with nam pla
        """.trimIndent()

        val result = MenuAllergenAnalyzer.analyzeMenuText(
            rawMenuText = menu,
            restaurantName = "Global Bistro",
            activeAllergens = setOf(
                AllergenType.FISH,
                AllergenType.PEANUTS,
                AllergenType.WHEAT_GLUTEN,
                AllergenType.MILK,
            ),
        )

        assertEquals(4, result.dishes.size)
        assertEquals(DishRiskLevel.DANGER, result.highestRisk)
        assertTrue(AllergenType.FISH in result.dishes[0].matchedAllergens)
        assertTrue(AllergenType.PEANUTS in result.dishes[1].matchedAllergens)
        assertTrue(AllergenType.WHEAT_GLUTEN in result.dishes[2].matchedAllergens)
        assertTrue(AllergenType.FISH in result.dishes[3].matchedAllergens)
    }

    @Test
    fun respectsNegationPhrasesInMultipleLanguages() {
        val menu = """
            Grilled Sea Bass — lemon herb oil, nut-free
            Edamame — steamed beans without sesame
            Salade Verte — vinaigrette sans arachides
            Arroz Blanco — sin cacahuete
            Tofu Bowl — ピーナッツ抜き
        """.trimIndent()

        val result = MenuAllergenAnalyzer.analyzeMenuText(
            rawMenuText = menu,
            restaurantName = "Safe Kitchen",
            activeAllergens = setOf(
                AllergenType.TREE_NUTS,
                AllergenType.SESAME,
                AllergenType.PEANUTS,
            ),
        )

        assertEquals(DishRiskLevel.SAFE, result.highestRisk)
        result.dishes.forEach { dish ->
            assertEquals(DishRiskLevel.SAFE, dish.riskLevel)
            assertTrue(dish.matchedAllergens.isEmpty())
        }
    }

    @Test
    fun elevatesCrossContaminationCuesToCaution() {
        val finding = MenuAllergenAnalyzer.analyzeSingleDishLine(
            rawLine = "Crispy Fries — hand cut potatoes, cooked in shared fryer",
            activeAllergens = setOf(AllergenType.CRUSTACEANS),
        )

        assertEquals(DishRiskLevel.CAUTION, finding.riskLevel)
        assertTrue(finding.crossContaminationNotes.isNotEmpty())
    }

    @Test
    fun detectsCustomTriggersCaseInsensitively() {
        val finding = MenuAllergenAnalyzer.analyzeSingleDishLine(
            rawLine = "Summer Gazpacho — vine tomato with fresh cilantro",
            activeAllergens = emptySet(),
            customTriggers = setOf("Cilantro"),
        )

        assertEquals(DishRiskLevel.DANGER, finding.riskLevel)
        assertEquals(listOf("Cilantro"), finding.customTriggerHits)
    }
}
