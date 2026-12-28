package com.northfield.menuatlas.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudSync
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.unit.dp
import com.northfield.menuatlas.R
import com.northfield.menuatlas.data.billing.BillingEntitlementState
import com.northfield.menuatlas.data.local.ThemePreference
import com.northfield.menuatlas.domain.model.DishAllergenFinding
import com.northfield.menuatlas.ui.MenuAtlasUiState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalComposeUiApi::class)
@Composable
fun DishInspectorBottomSheet(
    dish: DishAllergenFinding,
    onDismiss: () -> Unit,
    onSaveToJournal: (DishAllergenFinding) -> Unit,
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .semantics { testTagsAsResourceId = true }
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .testTag("sheet_dish_inspector"),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = dish.dishName, style = MaterialTheme.typography.headlineMedium)
            Text(
                text = dish.rawLine,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (dish.cookingMethod.isNotBlank()) {
                Text(
                    text = "${dish.cookingMethod} · ${dish.flavorProfile}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            if (dish.matchedAllergens.isNotEmpty()) {
                Text(
                    text = dish.matchedAllergens.joinToString(" · ") {
                        "[${it.code}] ${it.defaultEnglishName}"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.error,
                )
            }
            if (dish.hiddenBases.isNotEmpty()) {
                Text(
                    text = stringResource(R.string.scanner_hidden_bases_label),
                    style = MaterialTheme.typography.titleMedium,
                )
                dish.hiddenBases.forEach { base ->
                    Text(text = "• $base", style = MaterialTheme.typography.bodyMedium)
                }
            }
            if (dish.negatedTerms.isNotEmpty()) {
                Text(
                    text = "${stringResource(R.string.scanner_negation_label)}: " +
                        dish.negatedTerms.joinToString(", "),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary,
                )
            }
            Button(
                onClick = {
                    onSaveToJournal(dish)
                    onDismiss()
                },
                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("btn_save_dish_journal"),
            ) {
                Icon(Icons.Rounded.BookmarkAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.scanner_save_to_journal))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalComposeUiApi::class)
@Composable
fun ProPaywallBottomSheet(
    billingState: BillingEntitlementState,
    onDismiss: () -> Unit,
    onSubscribe: (String) -> Unit,
    onRestore: () -> Unit,
) {
    var selectedProductId by rememberSaveable { mutableStateOf(BillingEntitlementState.PRODUCT_YEARLY) }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .semantics { testTagsAsResourceId = true }
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .testTag("sheet_paywall"),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            PaywallBenefitsHeader()
            PaywallPlanSelector(
                billingState = billingState,
                selectedProductId = selectedProductId,
                onSelectProduct = { selectedProductId = it },
            )
            if (billingState.hasPendingPurchase) {
                Text(
                    text = stringResource(R.string.paywall_pending_notice),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.tertiary,
                )
            }
            Button(
                onClick = { onSubscribe(selectedProductId) },
                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("btn_subscribe_pro"),
            ) {
                Text(stringResource(R.string.paywall_subscribe_cta))
            }
            TextButton(
                onClick = onRestore,
                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("btn_restore_purchases"),
            ) {
                Text(stringResource(R.string.paywall_restore_cta))
            }
        }
    }
}

@Composable
private fun PaywallBenefitsHeader() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(
            imageVector = Icons.Rounded.WorkspacePremium,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
        )
        Text(text = stringResource(R.string.paywall_title), style = MaterialTheme.typography.headlineMedium)
    }
    Text(
        text = stringResource(R.string.paywall_subtitle),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    listOf(
        R.string.paywall_feature_ai,
        R.string.paywall_feature_family,
        R.string.paywall_feature_pdf,
        R.string.paywall_feature_sync,
    ).forEach { featureRes ->
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(18.dp),
            )
            Text(stringResource(featureRes), style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun PaywallPlanSelector(
    billingState: BillingEntitlementState,
    selectedProductId: String,
    onSelectProduct: (String) -> Unit,
) {
    val plans = listOf(
        Triple(
            BillingEntitlementState.PRODUCT_YEARLY,
            stringResource(R.string.paywall_plan_yearly),
            billingState.offers[BillingEntitlementState.PRODUCT_YEARLY]?.formattedPrice
                ?: stringResource(R.string.paywall_price_yearly),
        ),
        Triple(
            BillingEntitlementState.PRODUCT_MONTHLY,
            stringResource(R.string.paywall_plan_monthly),
            billingState.offers[BillingEntitlementState.PRODUCT_MONTHLY]?.formattedPrice
                ?: stringResource(R.string.paywall_price_monthly),
        ),
        Triple(
            BillingEntitlementState.PRODUCT_LIFETIME,
            stringResource(R.string.paywall_plan_lifetime),
            billingState.offers[BillingEntitlementState.PRODUCT_LIFETIME]?.formattedPrice
                ?: stringResource(R.string.paywall_price_lifetime),
        ),
    )

    plans.forEach { (productId, title, price) ->
        val selected = selectedProductId == productId
        Surface(
            color = if (selected) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surfaceVariant
            },
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onSelectProduct(productId) }
                .testTag("plan_$productId"),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = selected, onClick = { onSelectProduct(productId) })
                    Text(title, style = MaterialTheme.typography.titleMedium)
                }
                Text(price, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalComposeUiApi::class)
@Composable
fun SettingsSyncBottomSheet(
    uiState: MenuAtlasUiState,
    onDismiss: () -> Unit,
    onSelectTheme: (ThemePreference) -> Unit,
    onToggleDynamicColor: (Boolean) -> Unit,
    onToggleDebugProPreview: (Boolean) -> Unit,
    onGoogleSignIn: () -> Unit,
    onSignOut: () -> Unit,
    onSyncNow: () -> Unit,
    onOpenPaywall: () -> Unit,
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .semantics { testTagsAsResourceId = true }
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .testTag("sheet_settings"),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            SettingsAppearanceSection(
                themePreference = uiState.preferences.themePreference,
                useDynamicColor = uiState.preferences.useDynamicColor,
                onSelectTheme = onSelectTheme,
                onToggleDynamicColor = onToggleDynamicColor,
            )
            HorizontalDivider()
            SettingsCloudSyncSection(
                uiState = uiState,
                onGoogleSignIn = onGoogleSignIn,
                onSignOut = onSignOut,
                onSyncNow = onSyncNow,
            )
            HorizontalDivider()
            SettingsPreviewAndPlanSection(
                debugProPreview = uiState.preferences.debugProPreview,
                onToggleDebugProPreview = onToggleDebugProPreview,
                onDismiss = onDismiss,
                onOpenPaywall = onOpenPaywall,
            )
        }
    }
}

@Composable
private fun SettingsAppearanceSection(
    themePreference: ThemePreference,
    useDynamicColor: Boolean,
    onSelectTheme: (ThemePreference) -> Unit,
    onToggleDynamicColor: (Boolean) -> Unit,
) {
    Text(text = stringResource(R.string.settings_title), style = MaterialTheme.typography.headlineMedium)
    Text(text = stringResource(R.string.settings_appearance_section), style = MaterialTheme.typography.titleMedium)

    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        val options = listOf(
            ThemePreference.SYSTEM to R.string.settings_theme_system,
            ThemePreference.LIGHT to R.string.settings_theme_light,
            ThemePreference.DARK to R.string.settings_theme_dark,
        )
        options.forEach { (theme, labelRes) ->
            FilterChip(
                selected = themePreference == theme,
                onClick = { onSelectTheme(theme) },
                label = { Text(stringResource(labelRes)) },
            )
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = stringResource(R.string.settings_dynamic_color), style = MaterialTheme.typography.bodyLarge)
        Switch(
            checked = useDynamicColor,
            onCheckedChange = onToggleDynamicColor,
            modifier = Modifier.testTag("switch_dynamic_color"),
        )
    }
}

@Composable
private fun SettingsCloudSyncSection(
    uiState: MenuAtlasUiState,
    onGoogleSignIn: () -> Unit,
    onSignOut: () -> Unit,
    onSyncNow: () -> Unit,
) {
    Text(text = stringResource(R.string.settings_sync_section), style = MaterialTheme.typography.titleMedium)
    Text(
        text = stringResource(R.string.settings_sync_subtitle),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )

    if (uiState.syncState.signedInEmail != null) {
        Text(
            text = stringResource(R.string.settings_signed_in_as, uiState.syncState.signedInEmail),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.secondary,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = onSyncNow,
                enabled = !uiState.syncState.isSyncing,
                modifier = Modifier.weight(1f).height(48.dp).testTag("btn_sync_now"),
            ) {
                Icon(Icons.Rounded.CloudSync, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text(stringResource(R.string.settings_sync_now))
            }
            OutlinedButton(
                onClick = onSignOut,
                modifier = Modifier.height(48.dp).testTag("btn_signout"),
            ) {
                Text(stringResource(R.string.settings_signout))
            }
        }
    } else {
        Button(
            onClick = onGoogleSignIn,
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("btn_google_signin"),
        ) {
            Text(stringResource(R.string.settings_google_signin))
        }
    }

    uiState.syncState.syncStatusMessage?.let { msg ->
        Text(
            text = msg,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.tertiary,
        )
    }
}

@Composable
private fun SettingsPreviewAndPlanSection(
    debugProPreview: Boolean,
    onToggleDebugProPreview: (Boolean) -> Unit,
    onDismiss: () -> Unit,
    onOpenPaywall: () -> Unit,
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.settings_pro_preview_title),
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    text = stringResource(R.string.settings_pro_preview_body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Switch(
                checked = debugProPreview,
                onCheckedChange = onToggleDebugProPreview,
                modifier = Modifier.testTag("switch_debug_pro_preview"),
            )
        }
    }

    OutlinedButton(
        onClick = {
            onDismiss()
            onOpenPaywall()
        },
        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("btn_open_paywall_from_settings"),
    ) {
        Text(stringResource(R.string.settings_upgrade_cta))
    }

    Text(
        text = stringResource(R.string.settings_privacy_note),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}
