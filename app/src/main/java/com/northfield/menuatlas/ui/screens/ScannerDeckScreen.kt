package com.northfield.menuatlas.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Dangerous
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.northfield.menuatlas.R
import com.northfield.menuatlas.domain.model.DishAllergenFinding
import com.northfield.menuatlas.domain.model.DishRiskLevel
import com.northfield.menuatlas.domain.model.MenuAnalysisResult
import com.northfield.menuatlas.ui.MenuAtlasUiState

@Composable
fun ScannerDeckScreen(
    uiState: MenuAtlasUiState,
    onMenuDraftChange: (String) -> Unit,
    onRestaurantDraftChange: (String) -> Unit,
    onLoadSample: (String, String) -> Unit,
    onAnalyzeOffline: () -> Unit,
    onAnalyzeWithGemini: () -> Unit,
    onOpenCamera: (Boolean) -> Unit,
    onCameraBitmapCaptured: (Bitmap) -> Unit,
    onInspectDish: (DishAllergenFinding) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(text = stringResource(R.string.scanner_title), style = MaterialTheme.typography.headlineMedium)
        Text(
            text = stringResource(R.string.scanner_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        ScannerCameraTrigger(
            isCameraOpen = uiState.isCameraOpen,
            onOpenCamera = onOpenCamera,
            onCameraBitmapCaptured = onCameraBitmapCaptured,
        )

        ScannerInputControls(
            uiState = uiState,
            onMenuDraftChange = onMenuDraftChange,
            onRestaurantDraftChange = onRestaurantDraftChange,
            onLoadSample = onLoadSample,
            onAnalyzeOffline = onAnalyzeOffline,
            onAnalyzeWithGemini = onAnalyzeWithGemini,
        )

        if (uiState.isAnalyzing) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp))
                Text(stringResource(R.string.scanner_ocr_processing))
            }
        }

        ScannerResultsSection(result = uiState.analysisResult, onInspectDish = onInspectDish)
    }
}

@Composable
private fun ScannerCameraTrigger(
    isCameraOpen: Boolean,
    onOpenCamera: (Boolean) -> Unit,
    onCameraBitmapCaptured: (Bitmap) -> Unit,
) {
    val context = LocalContext.current
    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED,
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        hasCameraPermission = granted
        if (granted) onOpenCamera(true)
    }

    if (isCameraOpen && hasCameraPermission) {
        CameraCapturePanel(
            onCaptureBitmap = onCameraBitmapCaptured,
            onClose = { onOpenCamera(false) },
        )
    } else {
        OutlinedButton(
            onClick = {
                if (hasCameraPermission) {
                    onOpenCamera(true)
                } else {
                    permissionLauncher.launch(Manifest.permission.CAMERA)
                }
            },
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("btn_open_camera_scan"),
        ) {
            Icon(Icons.Rounded.CameraAlt, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(stringResource(R.string.scanner_camera_cta))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ScannerInputControls(
    uiState: MenuAtlasUiState,
    onMenuDraftChange: (String) -> Unit,
    onRestaurantDraftChange: (String) -> Unit,
    onLoadSample: (String, String) -> Unit,
    onAnalyzeOffline: () -> Unit,
    onAnalyzeWithGemini: () -> Unit,
) {
    OutlinedTextField(
        value = uiState.restaurantDraftName,
        onValueChange = onRestaurantDraftChange,
        label = { Text(stringResource(R.string.scanner_restaurant_label)) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("input_restaurant_name"),
    )

    OutlinedTextField(
        value = uiState.menuDraftText,
        onValueChange = onMenuDraftChange,
        label = { Text(stringResource(R.string.scanner_paste_label)) },
        placeholder = { Text(stringResource(R.string.scanner_paste_hint)) },
        minLines = 3,
        maxLines = 6,
        modifier = Modifier.fillMaxWidth().testTag("input_menu_text"),
    )

    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        AssistChip(
            onClick = {
                onLoadSample(
                    "Izakaya Kura",
                    "Tonkotsu Ramen — rich pork broth with dashi and shoyu\n" +
                        "Crispy Ebi Tempura — shrimp in wheat batter\n" +
                        "Grilled Edamame — sea salt, without sesame",
                )
            },
            label = { Text(stringResource(R.string.scanner_sample_izakaya)) },
            modifier = Modifier.testTag("chip_sample_izakaya"),
        )
        AssistChip(
            onClick = {
                onLoadSample(
                    "Trattoria Verde",
                    "Pasta al Pesto — basil, pine nuts and parmesan\n" +
                        "Grilled Sea Bass — lemon olive oil, nut-free\n" +
                        "Tiramisu — mascarpone, egg yolk, ladyfingers",
                )
            },
            label = { Text(stringResource(R.string.scanner_sample_trattoria)) },
            modifier = Modifier.testTag("chip_sample_trattoria"),
        )
        AssistChip(
            onClick = {
                onLoadSample(
                    "Bistro Lumière",
                    "Chicken Satay — peanut sauce glaze\n" +
                        "Steamed Rice — jasmine rice, allergen-free\n" +
                        "French Onion Soup — beef stock with roux crouton",
                )
            },
            label = { Text(stringResource(R.string.scanner_sample_bistro)) },
            modifier = Modifier.testTag("chip_sample_bistro"),
        )
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Button(
            onClick = onAnalyzeOffline,
            enabled = !uiState.isAnalyzing && uiState.menuDraftText.isNotBlank(),
            modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("btn_analyze_offline"),
        ) {
            Icon(Icons.Rounded.Search, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(stringResource(R.string.scanner_analyze_offline_cta), maxLines = 2)
        }

        OutlinedButton(
            onClick = onAnalyzeWithGemini,
            enabled = !uiState.isAnalyzing,
            modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("btn_analyze_gemini"),
        ) {
            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(stringResource(R.string.scanner_analyze_ai_cta), maxLines = 2)
        }
    }
}

@Composable
private fun ScannerResultsSection(
    result: MenuAnalysisResult?,
    onInspectDish: (DishAllergenFinding) -> Unit,
) {
    if (result == null) {
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = stringResource(R.string.scanner_results_empty),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(16.dp),
            )
        }
        return
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = stringResource(R.string.scanner_results_title), style = MaterialTheme.typography.titleLarge)
        Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(10.dp)) {
            Text(
                text = if (result.usedAiDecoder) {
                    stringResource(R.string.scanner_engine_ai_live)
                } else {
                    stringResource(R.string.scanner_engine_offline)
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
        }
    }

    result.dishes.forEachIndexed { idx, dish ->
        DishFindingCard(dish = dish, index = idx, onClick = { onInspectDish(dish) })
    }
}

@Composable
private fun DishFindingCard(
    dish: DishAllergenFinding,
    index: Int,
    onClick: () -> Unit,
) {
    val (badgeText, badgeColor, badgeTextColor) = when (dish.riskLevel) {
        DishRiskLevel.SAFE -> Triple(
            stringResource(R.string.scanner_verdict_safe),
            MaterialTheme.colorScheme.secondaryContainer,
            MaterialTheme.colorScheme.onSecondaryContainer,
        )
        DishRiskLevel.CAUTION -> Triple(
            stringResource(R.string.scanner_verdict_caution),
            MaterialTheme.colorScheme.primaryContainer,
            MaterialTheme.colorScheme.onPrimaryContainer,
        )
        DishRiskLevel.DANGER -> Triple(
            stringResource(R.string.scanner_verdict_danger),
            MaterialTheme.colorScheme.errorContainer,
            MaterialTheme.colorScheme.onErrorContainer,
        )
    }

    val icon = when (dish.riskLevel) {
        DishRiskLevel.SAFE -> Icons.Rounded.CheckCircle
        DishRiskLevel.CAUTION -> Icons.Rounded.WarningAmber
        DishRiskLevel.DANGER -> Icons.Rounded.Dangerous
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("card_dish_finding_$index"),
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = dish.dishName,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                Surface(color = badgeColor, shape = RoundedCornerShape(8.dp)) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = badgeText,
                            tint = badgeTextColor,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(text = badgeText, style = MaterialTheme.typography.labelSmall, color = badgeTextColor)
                    }
                }
            }

            if (dish.matchedAllergens.isNotEmpty()) {
                Text(
                    text = dish.matchedAllergens.joinToString(" · ") {
                        "[${it.code}] ${it.defaultEnglishName}"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.error,
                )
            }
            if (dish.hiddenBases.isNotEmpty()) {
                Text(
                    text = dish.hiddenBases.first(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (dish.negatedTerms.isNotEmpty()) {
                Text(
                    text = "${stringResource(R.string.scanner_negation_label)}: " +
                        dish.negatedTerms.joinToString(", "),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary,
                )
            }
        }
    }
}

@Composable
private fun CameraCapturePanel(
    onCaptureBitmap: (Bitmap) -> Unit,
    onClose: () -> Unit,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val previewView = remember { PreviewView(context) }
    val imageCapture = remember { ImageCapture.Builder().build() }
    var activeCameraProvider by remember { mutableStateOf<ProcessCameraProvider?>(null) }

    DisposableEffect(lifecycleOwner) {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(context)
        val executor = ContextCompat.getMainExecutor(context)
        cameraProviderFuture.addListener(
            {
                runCatching {
                    val provider = (cameraProviderFuture as java.util.concurrent.Future<ProcessCameraProvider>).get()
                    activeCameraProvider = provider
                    val preview = Preview.Builder().build().apply {
                        surfaceProvider = previewView.surfaceProvider
                    }
                    provider.unbindAll()
                    provider.bindToLifecycle(
                        lifecycleOwner,
                        CameraSelector.DEFAULT_BACK_CAMERA,
                        preview,
                        imageCapture,
                    )
                }
            },
            executor,
        )
        onDispose { runCatching { activeCameraProvider?.unbindAll() } }
    }

    Card(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(220.dp)) {
                AndroidView(factory = { previewView }, modifier = Modifier.fillMaxSize())
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                OutlinedButton(onClick = onClose, modifier = Modifier.weight(1f).height(48.dp)) {
                    Icon(Icons.Rounded.Close, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(stringResource(R.string.scanner_ocr_close))
                }
                Button(
                    onClick = {
                        imageCapture.takePicture(
                            ContextCompat.getMainExecutor(context),
                            object : ImageCapture.OnImageCapturedCallback() {
                                override fun onCaptureSuccess(image: ImageProxy) {
                                    val bmp = imageProxyToBitmap(image)
                                    image.close()
                                    if (bmp != null) onCaptureBitmap(bmp)
                                }

                                override fun onError(exception: ImageCaptureException) {
                                    onClose()
                                }
                            },
                        )
                    },
                    modifier = Modifier.weight(1.3f).height(48.dp),
                ) {
                    Text(stringResource(R.string.scanner_ocr_capture))
                }
            }
        }
    }
}

private fun imageProxyToBitmap(image: ImageProxy): Bitmap? {
    val buffer = image.planes.firstOrNull()?.buffer ?: return null
    val bytes = ByteArray(buffer.remaining())
    buffer.get(bytes)
    val decoded = BitmapFactory.decodeByteArray(bytes, 0, bytes.size) ?: return null
    val rotation = image.imageInfo.rotationDegrees
    if (rotation == 0) return decoded
    val matrix = Matrix().apply { postRotate(rotation.toFloat()) }
    return Bitmap.createBitmap(decoded, 0, 0, decoded.width, decoded.height, matrix, true)
}
