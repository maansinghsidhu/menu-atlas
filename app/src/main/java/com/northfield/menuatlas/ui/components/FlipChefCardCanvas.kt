package com.northfield.menuatlas.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.FlipCameraAndroid
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.northfield.menuatlas.R
import com.northfield.menuatlas.domain.model.ChefCardPayload
import com.northfield.menuatlas.domain.model.CrossContamIconType
import com.northfield.menuatlas.domain.model.CrossContaminationRule
import com.northfield.menuatlas.ui.theme.BrandSaffronAccent
import com.northfield.menuatlas.ui.theme.DangerCrimson

@Composable
fun FlipChefCardDeck(
    payload: ChefCardPayload,
    isFlipped: Boolean,
    highContrastMode: Boolean,
    onFlip: () -> Unit,
    onOpenFullScreen: () -> Unit,
    onShareCard: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val haptics = LocalHapticFeedback.current
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 240),
        label = "chefCardFlip",
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        ChefCardActionRow(
            onFlip = {
                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                onFlip()
            },
            onOpenFullScreen = onOpenFullScreen,
            onShareCard = onShareCard,
        )

        val faceRotation = if (rotation <= 90f) rotation else rotation - 180f
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    rotationY = faceRotation
                    cameraDistance = 12f * density
                }
                .clip(RoundedCornerShape(24.dp))
                .testTag("canvas_flip_chef_card"),
        ) {
            if (rotation <= 90f) {
                TravelerFrontCard(
                    payload = payload,
                    highContrastMode = highContrastMode,
                    onCardTap = {
                        haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        onFlip()
                    },
                )
            } else {
                KitchenBackCard(
                    payload = payload,
                    highContrastMode = highContrastMode,
                    onCardTap = {
                        haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        onFlip()
                    },
                )
            }
        }
    }
}

@Composable
private fun ChefCardActionRow(
    onFlip: () -> Unit,
    onOpenFullScreen: () -> Unit,
    onShareCard: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        OutlinedButton(
            onClick = onFlip,
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
                .testTag("btn_flip_chef_card"),
        ) {
            Icon(
                imageVector = Icons.Rounded.FlipCameraAndroid,
                contentDescription = stringResource(R.string.cd_flip_card),
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = stringResource(R.string.cd_flip_card), maxLines = 2)
        }

        Button(
            onClick = onOpenFullScreen,
            modifier = Modifier
                .weight(1.2f)
                .heightIn(min = 48.dp)
                .testTag("btn_fullscreen_chef_card"),
        ) {
            Icon(
                imageVector = Icons.Rounded.Fullscreen,
                contentDescription = stringResource(R.string.cd_fullscreen_card),
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = stringResource(R.string.chef_card_fullscreen_cta), maxLines = 2)
        }

        IconButton(
            onClick = onShareCard,
            modifier = Modifier
                .size(48.dp)
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(14.dp),
                )
                .testTag("btn_share_chef_card"),
        ) {
            Icon(
                imageVector = Icons.Rounded.Share,
                contentDescription = stringResource(R.string.cd_share_card),
                tint = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
private fun TravelerFrontCard(
    payload: ChefCardPayload,
    highContrastMode: Boolean,
    onCardTap: () -> Unit = {},
) {
    val bgColor = if (highContrastMode) Color(0xFFFFFFFF) else MaterialTheme.colorScheme.surfaceVariant
    val inkColor = if (highContrastMode) Color(0xFF111111) else MaterialTheme.colorScheme.onSurface
    val accentColor = if (highContrastMode) DangerCrimson else MaterialTheme.colorScheme.primary
    val hazardColor = if (highContrastMode) DangerCrimson else MaterialTheme.colorScheme.error

    Box(modifier = Modifier.fillMaxWidth().background(bgColor)) {
        ChefPassportFrameCanvas(
            accentColor = accentColor,
            hazardColor = hazardColor,
            contentDesc = payload.emergencyHeadline,
            modifier = Modifier.matchParentSize().clickable(onClick = onCardTap),
        )
        Column(
            modifier = Modifier.fillMaxWidth().padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(R.string.chef_card_traveler_side).uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = accentColor,
                )
                Text(
                    text = payload.language.nativeName,
                    style = MaterialTheme.typography.labelMedium,
                    color = inkColor,
                )
            }
            Text(
                text = payload.travelerName,
                style = MaterialTheme.typography.headlineMedium,
                color = inkColor,
                modifier = Modifier.testTag("txt_chef_card_traveler"),
            )
            Text(
                text = stringResource(R.string.chef_card_active_allergens_count, payload.translatedAllergens.size),
                style = MaterialTheme.typography.labelLarge,
                color = hazardColor,
            )
            TravelerFrontAllergenPills(payload = payload, inkColor = inkColor)
            Text(
                text = stringResource(R.string.chef_card_tap_hint),
                style = MaterialTheme.typography.bodyMedium,
                color = if (highContrastMode) Color(0xFF333333) else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TravelerFrontAllergenPills(
    payload: ChefCardPayload,
    inkColor: Color,
) {
    if (payload.translatedAllergens.isEmpty()) {
        Text(
            text = stringResource(R.string.chef_card_empty_body),
            style = MaterialTheme.typography.bodyMedium,
            color = inkColor,
        )
        return
    }
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        payload.translatedAllergens.forEach { (allergen, localName) ->
            Surface(color = MaterialTheme.colorScheme.errorContainer, shape = RoundedCornerShape(12.dp)) {
                Text(
                    text = "[${allergen.code}] ${allergen.defaultEnglishName} · $localName",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                )
            }
        }
    }
}

@Composable
fun KitchenBackCard(
    payload: ChefCardPayload,
    highContrastMode: Boolean,
    modifier: Modifier = Modifier,
    onCardTap: (() -> Unit)? = null,
) {
    val bgColor = if (highContrastMode) Color(0xFFFFFFFF) else MaterialTheme.colorScheme.surfaceContainerHigh
    val inkColor = if (highContrastMode) Color(0xFF000000) else MaterialTheme.colorScheme.onSurface
    val hazardColor = if (highContrastMode) DangerCrimson else MaterialTheme.colorScheme.error
    val layoutDir = if (payload.language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDir) {
        Box(modifier = modifier.fillMaxWidth().background(bgColor)) {
            val canvasMod = if (onCardTap != null) {
                Modifier.matchParentSize().clickable(onClick = onCardTap)
            } else {
                Modifier.matchParentSize()
            }
            ChefPassportFrameCanvas(
                accentColor = BrandSaffronAccent,
                hazardColor = hazardColor,
                contentDesc = payload.emergencyHeadline,
                modifier = canvasMod,
            )
            KitchenBackCardBody(
                payload = payload,
                inkColor = inkColor,
                hazardColor = hazardColor,
            )
        }
    }
}

@Composable
private fun KitchenBackCardBody(
    payload: ChefCardPayload,
    inkColor: Color,
    hazardColor: Color,
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(imageVector = Icons.Rounded.Warning, contentDescription = null, tint = hazardColor)
            Text(
                text = payload.emergencyHeadline,
                style = MaterialTheme.typography.titleLarge,
                color = hazardColor,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.testTag("txt_kitchen_headline"),
            )
        }
        Text(text = payload.severeWarningLine, style = MaterialTheme.typography.bodyLarge, color = inkColor)
        payload.translatedAllergens.forEach { (allergen, localized) ->
            Surface(
                color = MaterialTheme.colorScheme.errorContainer,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = localized,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                    )
                    Text(
                        text = allergen.code,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                    )
                }
            }
        }
        if (payload.customTriggers.isNotEmpty()) {
            Text(
                text = payload.customTriggers.joinToString(" · "),
                style = MaterialTheme.typography.labelLarge,
                color = hazardColor,
            )
        }
        Text(
            text = stringResource(R.string.chef_card_cross_contam_title),
            style = MaterialTheme.typography.labelLarge,
            color = inkColor,
        )
        payload.crossContamRules.forEach { rule ->
            CrossContamRuleRow(rule = rule, inkColor = inkColor, hazardColor = hazardColor)
        }
    }
}

@Composable
private fun CrossContamRuleRow(
    rule: CrossContaminationRule,
    inkColor: Color,
    hazardColor: Color,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        CrossContamWarningCanvasIcon(
            iconType = rule.iconType,
            tintColor = hazardColor,
            modifier = Modifier.size(28.dp),
        )
        Text(
            text = rule.localizedRule,
            style = MaterialTheme.typography.bodyMedium,
            color = inkColor,
        )
    }
}

@Composable
fun ChefPassportFrameCanvas(
    accentColor: Color,
    hazardColor: Color,
    contentDesc: String,
    modifier: Modifier = Modifier,
) {
    Canvas(
        modifier = modifier.semantics {
            contentDescription = contentDesc
        },
    ) {
        val stroke = 2.dp.toPx()
        drawRoundRect(
            color = accentColor.copy(alpha = 0.45f),
            topLeft = Offset(stroke, stroke),
            size = Size(size.width - stroke * 2, size.height - stroke * 2),
            cornerRadius = CornerRadius(22.dp.toPx(), 22.dp.toPx()),
            style = Stroke(width = stroke),
        )

        // Top hazard bar
        drawRoundRect(
            color = hazardColor,
            topLeft = Offset(20.dp.toPx(), 8.dp.toPx()),
            size = Size(size.width - 40.dp.toPx(), 4.dp.toPx()),
            cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()),
        )

        // Corner passport registration ticks
        val tick = 14.dp.toPx()
        val inset = 10.dp.toPx()
        drawLine(accentColor, Offset(inset, inset + tick), Offset(inset, inset), strokeWidth = stroke)
        drawLine(accentColor, Offset(inset, inset), Offset(inset + tick, inset), strokeWidth = stroke)
        drawLine(
            accentColor,
            Offset(size.width - inset - tick, size.height - inset),
            Offset(size.width - inset, size.height - inset),
            strokeWidth = stroke,
        )
        drawLine(
            accentColor,
            Offset(size.width - inset, size.height - inset - tick),
            Offset(size.width - inset, size.height - inset),
            strokeWidth = stroke,
        )
    }
}

@Composable
fun CrossContamWarningCanvasIcon(
    iconType: CrossContamIconType,
    tintColor: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val stroke = 2.dp.toPx()
        drawCircle(
            color = tintColor.copy(alpha = 0.14f),
            radius = size.minDimension / 2f,
        )
        drawCircle(
            color = tintColor,
            radius = size.minDimension / 2f - stroke,
            style = Stroke(width = stroke * 0.75f),
        )
        when (iconType) {
            CrossContamIconType.SHARED_FRYER -> drawFryerGlyph(tintColor, stroke)
            CrossContamIconType.SHARED_GRILL_WOK -> drawGrillGlyph(tintColor, stroke)
            CrossContamIconType.HIDDEN_BROTH_SAUCE -> drawBrothGlyph(tintColor, stroke)
            CrossContamIconType.CLEAN_UTENSILS -> drawShieldCheckGlyph(tintColor, stroke)
        }
    }
}

private fun DrawScope.drawFryerGlyph(
    color: Color,
    stroke: Float,
) {
    val w = size.width
    val h = size.height
    drawRect(
        color = color,
        topLeft = Offset(w * 0.28f, h * 0.42f),
        size = Size(w * 0.44f, h * 0.30f),
        style = Stroke(width = stroke),
    )
    drawLine(color, Offset(w * 0.20f, h * 0.26f), Offset(w * 0.80f, h * 0.74f), strokeWidth = stroke)
}

private fun DrawScope.drawGrillGlyph(
    color: Color,
    stroke: Float,
) {
    val w = size.width
    val h = size.height
    listOf(0.34f, 0.50f, 0.66f).forEach { yFrac ->
        drawLine(
            color = color,
            start = Offset(w * 0.26f, h * yFrac),
            end = Offset(w * 0.74f, h * yFrac),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
    }
}

private fun DrawScope.drawBrothGlyph(
    color: Color,
    stroke: Float,
) {
    val w = size.width
    val h = size.height
    val path = Path().apply {
        moveTo(w * 0.25f, h * 0.48f)
        lineTo(w * 0.75f, h * 0.48f)
        lineTo(w * 0.65f, h * 0.72f)
        lineTo(w * 0.35f, h * 0.72f)
        close()
    }
    drawPath(path, color = color, style = Stroke(width = stroke))
    drawLine(color, Offset(w * 0.50f, h * 0.25f), Offset(w * 0.50f, h * 0.40f), strokeWidth = stroke)
}

private fun DrawScope.drawShieldCheckGlyph(
    color: Color,
    stroke: Float,
) {
    val w = size.width
    val h = size.height
    drawLine(color, Offset(w * 0.30f, h * 0.52f), Offset(w * 0.45f, h * 0.66f), strokeWidth = stroke)
    drawLine(color, Offset(w * 0.45f, h * 0.66f), Offset(w * 0.72f, h * 0.36f), strokeWidth = stroke)
}

@Composable
fun FullScreenChefCardOverlay(
    payload: ChefCardPayload,
    highContrastMode: Boolean,
    onExit: () -> Unit,
    onShare: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .testTag("fullscreen_chef_overlay"),
        color = if (highContrastMode) Color(0xFFFFFFFF) else MaterialTheme.colorScheme.background,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AssistChip(
                    onClick = onExit,
                    label = { Text(stringResource(R.string.chef_card_exit_fullscreen)) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.cd_close),
                        )
                    },
                    modifier = Modifier.testTag("btn_exit_fullscreen_chef"),
                )
                Button(
                    onClick = onShare,
                    colors = ButtonDefaults.buttonColors(containerColor = DangerCrimson),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = stringResource(R.string.cd_share_card),
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.chef_card_share_cta))
                }
            }

            KitchenBackCard(
                payload = payload,
                highContrastMode = true,
            )
        }
    }
}
