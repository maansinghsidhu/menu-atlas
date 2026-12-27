package com.northfield.menuatlas.data.billing

import android.app.Activity
import android.content.Context
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.PendingPurchasesParams
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.PurchasesUpdatedListener
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ProOfferInfo(
    val productId: String,
    val formattedPrice: String,
    val productDetails: ProductDetails? = null,
)

data class BillingEntitlementState(
    val isBillingPro: Boolean = false,
    val isDebugPreviewPro: Boolean = false,
    val activePlanId: String? = null,
    val hasPendingPurchase: Boolean = false,
    val isStoreConnected: Boolean = false,
    val statusMessage: String? = null,
    val offers: Map<String, ProOfferInfo> = defaultFallbackOffers(),
) {
    val effectiveIsPro: Boolean
        get() = isBillingPro || isDebugPreviewPro

    companion object {
        const val PRODUCT_MONTHLY = "menuatlas_pro_monthly"
        const val PRODUCT_YEARLY = "menuatlas_pro_yearly"
        const val PRODUCT_LIFETIME = "menuatlas_pro_lifetime"

        fun defaultFallbackOffers(): Map<String, ProOfferInfo> = mapOf(
            PRODUCT_MONTHLY to ProOfferInfo(PRODUCT_MONTHLY, "$4.99 / mo"),
            PRODUCT_YEARLY to ProOfferInfo(PRODUCT_YEARLY, "$29.99 / yr"),
            PRODUCT_LIFETIME to ProOfferInfo(PRODUCT_LIFETIME, "$49.99 once"),
        )
    }
}

class PlayBillingRepository(
    context: Context,
) : PurchasesUpdatedListener {

    private val stateFlow = MutableStateFlow(BillingEntitlementState())
    val entitlementState: StateFlow<BillingEntitlementState> = stateFlow.asStateFlow()

    private val subsOwnedProducts = linkedSetOf<String>()
    private val inAppOwnedProducts = linkedSetOf<String>()

    private val billingClient: BillingClient = BillingClient.newBuilder(context.applicationContext)
        .setListener(this)
        .enablePendingPurchases(
            PendingPurchasesParams.newBuilder()
                .enableOneTimeProducts()
                .enablePrepaidPlans()
                .build(),
        )
        .build()

    fun setDebugPreviewPro(enabled: Boolean) {
        stateFlow.update { it.copy(isDebugPreviewPro = enabled) }
    }

    fun startConnectionAndRefresh() {
        if (billingClient.isReady) {
            queryAllProducts()
            reconcileActivePurchases()
            return
        }
        runCatching {
            billingClient.startConnection(
                object : BillingClientStateListener {
                    override fun onBillingSetupFinished(result: BillingResult) {
                        if (result.responseCode == BillingClient.BillingResponseCode.OK) {
                            stateFlow.update {
                                it.copy(isStoreConnected = true, statusMessage = null)
                            }
                            queryAllProducts()
                            reconcileActivePurchases()
                        } else {
                            stateFlow.update {
                                it.copy(
                                    isStoreConnected = false,
                                    statusMessage = result.debugMessage.ifBlank { null },
                                )
                            }
                        }
                    }

                    override fun onBillingServiceDisconnected() {
                        stateFlow.update { it.copy(isStoreConnected = false) }
                    }
                },
            )
        }
    }

    fun onResumeReconcile() {
        if (billingClient.isReady) {
            reconcileActivePurchases()
        } else {
            startConnectionAndRefresh()
        }
    }

    fun restorePurchases() {
        if (!billingClient.isReady) {
            startConnectionAndRefresh()
            return
        }
        reconcileActivePurchases()
    }

    fun launchPurchaseFlow(
        activity: Activity,
        productId: String,
    ): Boolean {
        val offer = stateFlow.value.offers[productId]
        val details = offer?.productDetails ?: return false
        if (!billingClient.isReady) return false

        val productParamsBuilder = BillingFlowParams.ProductDetailsParams.newBuilder()
            .setProductDetails(details)

        if (details.productType == BillingClient.ProductType.SUBS) {
            val offerToken = details.subscriptionOfferDetails
                ?.firstOrNull()
                ?.offerToken
                ?: return false
            productParamsBuilder.setOfferToken(offerToken)
        }

        val flowParams = BillingFlowParams.newBuilder()
            .setProductDetailsParamsList(listOf(productParamsBuilder.build()))
            .build()

        val result = billingClient.launchBillingFlow(activity, flowParams)
        return result.responseCode == BillingClient.BillingResponseCode.OK
    }

    override fun onPurchasesUpdated(
        billingResult: BillingResult,
        purchases: MutableList<Purchase>?,
    ) {
        when (billingResult.responseCode) {
            BillingClient.BillingResponseCode.OK -> {
                if (purchases != null) {
                    applyPurchases(purchases, sourceType = null)
                } else {
                    reconcileActivePurchases()
                }
            }
            BillingClient.BillingResponseCode.USER_CANCELED -> {
                stateFlow.update { it.copy(statusMessage = null) }
            }
            BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED -> {
                reconcileActivePurchases()
            }
            else -> {
                stateFlow.update {
                    it.copy(statusMessage = billingResult.debugMessage.ifBlank { null })
                }
            }
        }
    }

    private fun queryAllProducts() {
        queryProductBatch(
            productIds = listOf(
                BillingEntitlementState.PRODUCT_MONTHLY,
                BillingEntitlementState.PRODUCT_YEARLY,
            ),
            productType = BillingClient.ProductType.SUBS,
        )
        queryProductBatch(
            productIds = listOf(BillingEntitlementState.PRODUCT_LIFETIME),
            productType = BillingClient.ProductType.INAPP,
        )
    }

    private fun queryProductBatch(
        productIds: List<String>,
        productType: String,
    ) {
        val products = productIds.map { id ->
            QueryProductDetailsParams.Product.newBuilder()
                .setProductId(id)
                .setProductType(productType)
                .build()
        }
        val params = QueryProductDetailsParams.newBuilder()
            .setProductList(products)
            .build()

        billingClient.queryProductDetailsAsync(params) { result, detailsResult ->
            if (result.responseCode == BillingClient.BillingResponseCode.OK) {
                val fetched = detailsResult.productDetailsList
                if (fetched.isNotEmpty()) {
                    stateFlow.update { current ->
                        val updated = current.offers.toMutableMap()
                        fetched.forEach { pd ->
                            val price = extractFormattedPrice(pd)
                            if (price != null) {
                                updated[pd.productId] = ProOfferInfo(
                                    productId = pd.productId,
                                    formattedPrice = price,
                                    productDetails = pd,
                                )
                            }
                        }
                        current.copy(offers = updated)
                    }
                }
            }
        }
    }

    private fun extractFormattedPrice(pd: ProductDetails): String? {
        return if (pd.productType == BillingClient.ProductType.SUBS) {
            pd.subscriptionOfferDetails
                ?.firstOrNull()
                ?.pricingPhases
                ?.pricingPhaseList
                ?.firstOrNull()
                ?.formattedPrice
        } else {
            pd.oneTimePurchaseOfferDetails?.formattedPrice
        }
    }

    private fun reconcileActivePurchases() {
        queryPurchasesForType(BillingClient.ProductType.SUBS)
        queryPurchasesForType(BillingClient.ProductType.INAPP)
    }

    private fun queryPurchasesForType(productType: String) {
        val params = QueryPurchasesParams.newBuilder()
            .setProductType(productType)
            .build()
        billingClient.queryPurchasesAsync(params) { result, purchases ->
            if (result.responseCode == BillingClient.BillingResponseCode.OK) {
                applyPurchases(purchases, sourceType = productType)
            }
        }
    }

    internal fun applyPurchases(
        purchases: List<Purchase>,
        sourceType: String?,
    ) {
        var hasPending = false
        val purchasedIds = linkedSetOf<String>()

        for (purchase in purchases) {
            when (purchase.purchaseState) {
                Purchase.PurchaseState.PURCHASED -> {
                    purchasedIds.addAll(purchase.products)
                    acknowledgeIfNeeded(purchase)
                }
                Purchase.PurchaseState.PENDING -> {
                    hasPending = true
                }
            }
        }

        when (sourceType) {
            BillingClient.ProductType.SUBS -> {
                subsOwnedProducts.clear()
                subsOwnedProducts.addAll(purchasedIds)
            }
            BillingClient.ProductType.INAPP -> {
                inAppOwnedProducts.clear()
                inAppOwnedProducts.addAll(purchasedIds)
            }
            null -> {
                purchasedIds.forEach { pid ->
                    if (pid == BillingEntitlementState.PRODUCT_LIFETIME) {
                        inAppOwnedProducts.add(pid)
                    } else {
                        subsOwnedProducts.add(pid)
                    }
                }
            }
        }

        val combined = subsOwnedProducts + inAppOwnedProducts
        stateFlow.update { current ->
            current.copy(
                isBillingPro = combined.isNotEmpty(),
                activePlanId = combined.firstOrNull(),
                hasPendingPurchase = hasPending,
            )
        }
    }

    private fun acknowledgeIfNeeded(purchase: Purchase) {
        if (!purchase.isAcknowledged && billingClient.isReady) {
            val params = AcknowledgePurchaseParams.newBuilder()
                .setPurchaseToken(purchase.purchaseToken)
                .build()
            billingClient.acknowledgePurchase(params) { _ -> }
        }
    }
}
