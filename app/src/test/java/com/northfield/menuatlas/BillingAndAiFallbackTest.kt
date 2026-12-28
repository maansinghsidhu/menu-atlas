package com.northfield.menuatlas

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.Purchase
import com.northfield.menuatlas.data.ai.AiDishDto
import com.northfield.menuatlas.data.ai.AiMenuResponseDto
import com.northfield.menuatlas.data.ai.MenuAiDecoderService
import com.northfield.menuatlas.data.billing.BillingEntitlementState
import com.northfield.menuatlas.data.billing.PlayBillingRepository
import com.northfield.menuatlas.domain.model.AllergenType
import com.northfield.menuatlas.domain.model.DishRiskLevel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class BillingAndAiFallbackTest {

    @Test
    fun billingTracksSubsAndInAppSeparatelyAndHandlesPendingSafely() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val repo = PlayBillingRepository(context)

        val pendingPurchase = Purchase(
            """
            {"productId":"menuatlas_pro_monthly","purchaseToken":"tok1","purchaseState":4,"acknowledged":false}
            """.trimIndent(),
            "sig",
        )
        repo.applyPurchases(listOf(pendingPurchase), BillingClient.ProductType.SUBS)
        assertFalse(repo.entitlementState.value.isBillingPro)
        assertTrue(repo.entitlementState.value.hasPendingPurchase)

        val activeSub = Purchase(
            """
            {"productId":"menuatlas_pro_yearly","purchaseToken":"tok2","purchaseState":1,"acknowledged":true}
            """.trimIndent(),
            "sig",
        )
        repo.applyPurchases(listOf(activeSub), BillingClient.ProductType.SUBS)
        assertTrue(repo.entitlementState.value.isBillingPro)
        assertEquals(
            BillingEntitlementState.PRODUCT_YEARLY,
            repo.entitlementState.value.activePlanId,
        )

        // Querying empty INAPP purchases must not revoke active SUBS entitlement
        repo.applyPurchases(emptyList(), BillingClient.ProductType.INAPP)
        assertTrue(repo.entitlementState.value.isBillingPro)
    }

    @Test
    fun aiDecoderFallsBackDeterministicallyWhenUnprovisioned() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val decoder = MenuAiDecoderService(context)

        val result = decoder.decodeMenu(
            rawMenuText = "Miso Ramen — rich dashi broth with wheat noodles",
            restaurantName = "Sapporo Corner",
            activeAllergens = setOf(AllergenType.FISH, AllergenType.WHEAT_GLUTEN),
            customTriggers = emptySet(),
            bitmap = null,
        )

        assertFalse(result.usedAiDecoder)
        assertEquals(DishRiskLevel.DANGER, result.highestRisk)
        assertEquals(1, result.dishes.size)
        assertTrue(result.dishes[0].cookingMethod.isNotBlank())
    }

    @Test
    fun aiDtoMapperCombinesModelSignalsAndDictionary() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val decoder = MenuAiDecoderService(context)
        val dto = AiMenuResponseDto(
            dishes = listOf(
                AiDishDto(
                    dishName = "Katsu Curry",
                    translatedSummary = "Breaded pork cutlet over rice",
                    cookingMethod = "Deep-fried panko cutlet",
                    flavorProfile = "Savory Japanese curry",
                    detectedAllergens = listOf("WHEAT_GLUTEN"),
                    hiddenBases = listOf("panko wheat crust"),
                ),
            ),
        )

        val mapped = decoder.mapDtoToAnalysis(
            dto = dto,
            restaurantName = "Curry House",
            activeAllergens = setOf(AllergenType.WHEAT_GLUTEN),
            customTriggers = emptySet(),
        )

        assertTrue(mapped.usedAiDecoder)
        assertEquals(DishRiskLevel.DANGER, mapped.highestRisk)
        assertTrue(AllergenType.WHEAT_GLUTEN in mapped.dishes[0].matchedAllergens)
    }
}
