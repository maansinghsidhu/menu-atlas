package com.northfield.menuatlas.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.northfield.menuatlas.R
import com.northfield.menuatlas.domain.engine.TravelCardPhrasebook
import com.northfield.menuatlas.ui.MenuAtlasUiState
import com.northfield.menuatlas.ui.components.FlipChefCardDeck

@Composable
fun ChefCardDeckScreen(
    uiState: MenuAtlasUiState,
    onFlipCard: () -> Unit,
    onSelectLanguage: (String) -> Unit,
    onOpenFullScreen: () -> Unit,
    onShareCard: () -> Unit,
    onToggleHighContrast: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val payload = uiState.chefCardPayload

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(
            text = stringResource(R.string.chef_card_header),
            style = MaterialTheme.typography.headlineMedium,
        )

        Text(
            text = stringResource(R.string.chef_card_select_language),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            TravelCardPhrasebook.supportedLanguages.forEach { lang ->
                FilterChip(
                    selected = uiState.preferences.targetLanguageCode == lang.code,
                    onClick = { onSelectLanguage(lang.code) },
                    label = { Text("${lang.nativeName} (${lang.code.uppercase()})") },
                    modifier = Modifier.testTag("chip_lang_${lang.code}"),
                )
            }
        }

        FlipChefCardDeck(
            payload = payload,
            isFlipped = uiState.isChefCardFlipped,
            highContrastMode = uiState.preferences.highContrastChefCard,
            onFlip = onFlipCard,
            onOpenFullScreen = onOpenFullScreen,
            onShareCard = onShareCard,
        )

        Surface(
            color = MaterialTheme.colorScheme.surfaceVariant,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(R.string.chef_card_high_contrast_label),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f),
                )
                Spacer(modifier = Modifier.width(12.dp))
                Switch(
                    checked = uiState.preferences.highContrastChefCard,
                    onCheckedChange = onToggleHighContrast,
                    modifier = Modifier.testTag("switch_high_contrast"),
                )
            }
        }
    }
}
