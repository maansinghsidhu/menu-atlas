package com.northfield.menuatlas.ui

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.northfield.menuatlas.R
import com.northfield.menuatlas.domain.engine.TravelCardPhrasebook
import com.northfield.menuatlas.ui.components.DishInspectorBottomSheet
import com.northfield.menuatlas.ui.components.FullScreenChefCardOverlay
import com.northfield.menuatlas.ui.components.ProPaywallBottomSheet
import com.northfield.menuatlas.ui.components.SettingsSyncBottomSheet
import com.northfield.menuatlas.ui.screens.ChefCardDeckScreen
import com.northfield.menuatlas.ui.screens.ScannerDeckScreen
import com.northfield.menuatlas.ui.screens.TravelerAtlasScreen
import java.io.File

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun MenuAtlasAppRoot(
    uiState: MenuAtlasUiState,
    viewModel: MenuAtlasViewModel,
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    val csvImportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
            }.getOrNull()?.let { bytes ->
                viewModel.session.importProfilesCsv(context.applicationContext, bytes)
            }
        }
    }

    LaunchedEffect(uiState.transientBanner) {
        val msg = uiState.transientBanner
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearTransientBanner()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .semantics { testTagsAsResourceId = true },
    ) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                MenuAtlasTopBar(
                    isPro = uiState.billingState.effectiveIsPro,
                    onOpenPaywall = { viewModel.openPaywall(true) },
                    onOpenSettings = { viewModel.openSettings(true) },
                )
            },
        ) { innerPadding ->
            AtlasDeckContent(
                uiState = uiState,
                viewModel = viewModel,
                context = context,
                onLaunchCsvImport = {
                    csvImportLauncher.launch(arrayOf("text/csv", "text/comma-separated-values", "*/*"))
                },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .navigationBarsPadding()
                    .imePadding(),
            )
        }

        AtlasOverlaysAndSheets(uiState = uiState, viewModel = viewModel, context = context)
    }
}

@Composable
private fun AtlasDeckContent(
    uiState: MenuAtlasUiState,
    viewModel: MenuAtlasViewModel,
    context: Context,
    onLaunchCsvImport: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        AtlasDeckRail(activeTab = uiState.activeTab, onSelectTab = viewModel::selectTab)

        when (uiState.activeTab) {
            AtlasDeckTab.CHEF_CARD -> ChefCardDeckScreen(
                uiState = uiState,
                onFlipCard = viewModel::flipChefCard,
                onSelectLanguage = viewModel.repo::selectTargetLanguage,
                onOpenFullScreen = { viewModel.openFullScreenChefCard(true) },
                onShareCard = {
                    sharePlainText(
                        context = context,
                        text = TravelCardPhrasebook.formatShareableCardText(uiState.chefCardPayload),
                    )
                },
                onToggleHighContrast = viewModel.session::setHighContrastCard,
            )
            AtlasDeckTab.SCANNER -> ScannerDeckScreen(
                uiState = uiState,
                onMenuDraftChange = viewModel::updateMenuDraft,
                onRestaurantDraftChange = viewModel::updateRestaurantDraft,
                onLoadSample = viewModel::loadSampleMenu,
                onAnalyzeOffline = viewModel::analyzeOfflineMenu,
                onAnalyzeWithGemini = { viewModel.analyzeWithGeminiPro(null) },
                onOpenCamera = viewModel::setCameraOpen,
                onCameraBitmapCaptured = viewModel::processCameraBitmapOcr,
                onInspectDish = viewModel::inspectDish,
            )
            AtlasDeckTab.ATLAS -> TravelerAtlasScreen(
                uiState = uiState,
                onSelectProfile = viewModel.repo::selectActiveProfile,
                onAddProfile = { name ->
                    viewModel.repo.addCompanionProfile(name, uiState.preferences.targetLanguageCode)
                },
                onToggleAllergen = viewModel::toggleAllergen,
                onUpdateCustomTriggers = viewModel::updateCustomTriggers,
                onToggleGroupMatrix = viewModel::toggleCombinedGroupMatrix,
                onToggleMatrixMember = viewModel::toggleMatrixProfileMembership,
                onDeleteJournalEntry = viewModel.repo::deleteJournalEntry,
                onExportPdf = {
                    viewModel.session.exportWalletPdf(context, uiState)?.let { pdfFile ->
                        shareExportedFile(context, pdfFile, "application/pdf")
                    }
                },
                onExportCsv = {
                    sharePlainText(context, viewModel.session.exportProfilesCsv(uiState.profiles))
                },
                onImportCsv = onLaunchCsvImport,
            )
        }
    }
}

@Composable
private fun AtlasOverlaysAndSheets(
    uiState: MenuAtlasUiState,
    viewModel: MenuAtlasViewModel,
    context: Context,
) {
    val activity = context as? Activity
    if (uiState.isFullScreenChefCard) {
        FullScreenChefCardOverlay(
            payload = uiState.chefCardPayload,
            highContrastMode = uiState.preferences.highContrastChefCard,
            onExit = { viewModel.openFullScreenChefCard(false) },
            onShare = {
                sharePlainText(
                    context = context,
                    text = TravelCardPhrasebook.formatShareableCardText(uiState.chefCardPayload),
                )
            },
        )
    }

    uiState.inspectedDish?.let { dish ->
        DishInspectorBottomSheet(
            dish = dish,
            onDismiss = { viewModel.inspectDish(null) },
            onSaveToJournal = { selected ->
                viewModel.repo.saveDishToJournal(selected, uiState.restaurantDraftName)
            },
        )
    }

    if (uiState.isPaywallOpen) {
        ProPaywallBottomSheet(
            billingState = uiState.billingState,
            onDismiss = { viewModel.openPaywall(false) },
            onSubscribe = { productId -> viewModel.session.launchPurchase(activity, productId) },
            onRestore = viewModel.session::restorePurchases,
        )
    }

    if (uiState.isSettingsOpen) {
        SettingsSyncBottomSheet(
            uiState = uiState,
            onDismiss = { viewModel.openSettings(false) },
            onSelectTheme = viewModel.session::setTheme,
            onToggleDynamicColor = viewModel.session::setDynamicColor,
            onToggleDebugProPreview = viewModel.session::setDebugProPreview,
            onGoogleSignIn = { viewModel.session.signInWithGoogle(activity ?: context) },
            onSignOut = viewModel.session::signOut,
            onSyncNow = { viewModel.session.syncNow(uiState.preferences.targetLanguageCode) },
            onOpenPaywall = { viewModel.openPaywall(true) },
        )
    }
}

@Composable
private fun MenuAtlasTopBar(
    isPro: Boolean,
    onOpenPaywall: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineMedium,
                )
                Text(
                    text = stringResource(R.string.app_tagline),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Surface(
                    onClick = onOpenPaywall,
                    color = if (isPro) {
                        MaterialTheme.colorScheme.secondaryContainer
                    } else {
                        MaterialTheme.colorScheme.primaryContainer
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .testTag("btn_tier_badge"),
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    ) {
                        Text(
                            text = if (isPro) {
                                stringResource(R.string.pro_badge_active)
                            } else {
                                stringResource(R.string.pro_badge_free)
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isPro) {
                                MaterialTheme.colorScheme.onSecondaryContainer
                            } else {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            },
                        )
                    }
                }

                IconButton(
                    onClick = onOpenSettings,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("btn_open_settings"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Settings,
                        contentDescription = stringResource(R.string.cd_settings),
                    )
                }
            }
        }
    }
}

@Composable
private fun AtlasDeckRail(
    activeTab: AtlasDeckTab,
    onSelectTab: (AtlasDeckTab) -> Unit,
) {
    val tabs = listOf(
        Triple(AtlasDeckTab.CHEF_CARD, R.string.tab_chef_card, Icons.Rounded.CreditCard),
        Triple(AtlasDeckTab.SCANNER, R.string.tab_scanner, Icons.Rounded.DocumentScanner),
        Triple(AtlasDeckTab.ATLAS, R.string.tab_atlas, Icons.Rounded.Explore),
    )

    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        tabs.forEachIndexed { idx, (tab, labelRes, icon) ->
            SegmentedButton(
                selected = activeTab == tab,
                onClick = { onSelectTab(tab) },
                shape = SegmentedButtonDefaults.itemShape(index = idx, count = tabs.size),
                modifier = Modifier.testTag("tab_${tab.name.lowercase()}"),
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                    )
                },
            ) {
                Spacer(modifier = Modifier.width(2.dp))
                Text(text = stringResource(labelRes), maxLines = 2)
            }
        }
    }
}

private fun sharePlainText(
    context: Context,
    text: String,
) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    runCatching {
        context.startActivity(Intent.createChooser(intent, context.getString(R.string.chef_card_share_cta)))
    }
}

private fun shareExportedFile(
    context: Context,
    file: File,
    mimeType: String,
) {
    val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = mimeType
        putExtra(Intent.EXTRA_STREAM, uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    runCatching {
        context.startActivity(Intent.createChooser(intent, context.getString(R.string.atlas_export_pdf_cta)))
    }
}
