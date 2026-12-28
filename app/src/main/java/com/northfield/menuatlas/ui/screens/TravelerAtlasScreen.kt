package com.northfield.menuatlas.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.PersonAdd
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.northfield.menuatlas.R
import com.northfield.menuatlas.domain.model.AllergenType
import com.northfield.menuatlas.ui.MenuAtlasUiState

@Composable
fun TravelerAtlasScreen(
    uiState: MenuAtlasUiState,
    onSelectProfile: (String) -> Unit,
    onAddProfile: (String) -> Unit,
    onToggleAllergen: (AllergenType) -> Unit,
    onUpdateCustomTriggers: (String) -> Unit,
    onToggleGroupMatrix: (Boolean) -> Unit,
    onToggleMatrixMember: (String) -> Unit,
    onDeleteJournalEntry: (String) -> Unit,
    onExportPdf: () -> Unit,
    onExportCsv: () -> Unit,
    onImportCsv: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var newProfileName by rememberSaveable { mutableStateOf("") }
    var customTriggersDraft by rememberSaveable(uiState.activeProfile.id) {
        mutableStateOf(uiState.activeProfile.customTriggers.joinToString(", "))
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        ProfileSelectorSection(
            uiState = uiState,
            newProfileName = newProfileName,
            onNewProfileNameChange = { newProfileName = it },
            onSelectProfile = onSelectProfile,
            onCreateProfile = {
                onAddProfile(newProfileName)
                newProfileName = ""
            },
        )
        GroupMatrixSection(
            uiState = uiState,
            onToggleGroupMatrix = onToggleGroupMatrix,
            onToggleMatrixMember = onToggleMatrixMember,
        )
        AllergenAndTriggerSection(
            uiState = uiState,
            customTriggersDraft = customTriggersDraft,
            onCustomTriggersChange = { customTriggersDraft = it },
            onToggleAllergen = onToggleAllergen,
            onSaveCustomTriggers = { onUpdateCustomTriggers(customTriggersDraft) },
        )
        PhrasebookPreviewCard(uiState = uiState)
        ExportBackupSection(onExportPdf = onExportPdf, onExportCsv = onExportCsv, onImportCsv = onImportCsv)
        JournalSection(uiState = uiState, onDeleteEntry = onDeleteJournalEntry)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AllergenAndTriggerSection(
    uiState: MenuAtlasUiState,
    customTriggersDraft: String,
    onCustomTriggersChange: (String) -> Unit,
    onToggleAllergen: (AllergenType) -> Unit,
    onSaveCustomTriggers: () -> Unit,
) {
    Text(text = stringResource(R.string.atlas_allergens_title), style = MaterialTheme.typography.titleLarge)

    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        AllergenType.entries.forEach { allergen ->
            val active = allergen in uiState.activeProfile.allergens
            FilterChip(
                selected = active,
                onClick = { onToggleAllergen(allergen) },
                label = { Text("[${allergen.code}] ${stringResource(allergenLabelRes(allergen))}") },
                modifier = Modifier.testTag("chip_allergen_${allergen.name}"),
            )
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        OutlinedTextField(
            value = customTriggersDraft,
            onValueChange = onCustomTriggersChange,
            label = { Text(stringResource(R.string.atlas_custom_triggers_label)) },
            singleLine = true,
            modifier = Modifier.weight(1f).testTag("input_custom_triggers"),
        )
        Button(
            onClick = onSaveCustomTriggers,
            modifier = Modifier.heightIn(min = 48.dp).testTag("btn_save_triggers"),
        ) {
            Text(stringResource(R.string.atlas_save_triggers), maxLines = 2)
        }
    }
}

@Composable
private fun ProfileSelectorSection(
    uiState: MenuAtlasUiState,
    newProfileName: String,
    onNewProfileNameChange: (String) -> Unit,
    onSelectProfile: (String) -> Unit,
    onCreateProfile: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = stringResource(R.string.atlas_profiles_title),
            style = MaterialTheme.typography.headlineMedium,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            uiState.profiles.forEach { profile ->
                FilterChip(
                    selected = profile.id == uiState.activeProfile.id,
                    onClick = { onSelectProfile(profile.id) },
                    label = { Text("${profile.name} (${profile.allergens.size})") },
                    modifier = Modifier.testTag("chip_profile_${profile.id}"),
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            OutlinedTextField(
                value = newProfileName,
                onValueChange = onNewProfileNameChange,
                label = { Text(stringResource(R.string.atlas_add_profile)) },
                placeholder = { Text(stringResource(R.string.atlas_new_profile_hint)) },
                singleLine = true,
                modifier = Modifier
                    .weight(1f)
                    .testTag("input_new_profile"),
            )
            Button(
                onClick = onCreateProfile,
                enabled = newProfileName.isNotBlank(),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("btn_create_profile"),
            ) {
                Icon(Icons.Rounded.PersonAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(stringResource(R.string.atlas_create_profile_cta), maxLines = 2)
            }
        }
    }
}

@Composable
private fun GroupMatrixSection(
    uiState: MenuAtlasUiState,
    onToggleGroupMatrix: (Boolean) -> Unit,
    onToggleMatrixMember: (String) -> Unit,
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.atlas_group_matrix_title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        text = stringResource(R.string.atlas_group_matrix_pro),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(
                    checked = uiState.combinedGroupMatrixEnabled,
                    onCheckedChange = onToggleGroupMatrix,
                    modifier = Modifier.testTag("switch_group_matrix"),
                )
            }

            if (uiState.combinedGroupMatrixEnabled && uiState.billingState.effectiveIsPro) {
                uiState.profiles.forEach { profile ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Checkbox(
                            checked = profile.id in uiState.selectedMatrixProfileIds,
                            onCheckedChange = { onToggleMatrixMember(profile.id) },
                        )
                        Text(
                            text = "${profile.name} (${profile.allergens.size})",
                            style = MaterialTheme.typography.bodyLarge,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PhrasebookPreviewCard(uiState: MenuAtlasUiState) {
    val payload = uiState.chefCardPayload
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text(
                text = "${stringResource(R.string.atlas_phrasebook_title)} · ${payload.language.nativeName}",
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = payload.emergencyHeadline,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.error,
            )
            payload.crossContamRules.take(2).forEach { rule ->
                Text(
                    text = "• ${rule.localizedRule}",
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}

@Composable
private fun ExportBackupSection(
    onExportPdf: () -> Unit,
    onExportCsv: () -> Unit,
    onImportCsv: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(
            onClick = onExportPdf,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("btn_export_pdf"),
        ) {
            Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(stringResource(R.string.atlas_export_pdf_cta))
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedButton(
                onClick = onExportCsv,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("btn_export_csv"),
            ) {
                Icon(Icons.Rounded.Upload, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(stringResource(R.string.atlas_export_csv_cta), maxLines = 2)
            }
            OutlinedButton(
                onClick = onImportCsv,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("btn_import_csv"),
            ) {
                Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(stringResource(R.string.atlas_import_csv_cta), maxLines = 2)
            }
        }
    }
}

@Composable
private fun JournalSection(
    uiState: MenuAtlasUiState,
    onDeleteEntry: (String) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = stringResource(R.string.atlas_journal_title),
            style = MaterialTheme.typography.titleLarge,
        )
        if (uiState.journalEntries.isEmpty()) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                ),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(R.string.atlas_journal_empty),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(14.dp),
                )
            }
        } else {
            uiState.journalEntries.forEach { entry ->
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${entry.dishName} · ${entry.safetyVerdict}",
                                style = MaterialTheme.typography.titleMedium,
                            )
                            Text(
                                text = "${entry.restaurantName} — ${entry.notes}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        IconButton(
                            onClick = { onDeleteEntry(entry.id) },
                            modifier = Modifier.size(48.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Delete,
                                contentDescription = stringResource(R.string.cd_close),
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun allergenLabelRes(allergen: AllergenType): Int = when (allergen) {
    AllergenType.PEANUTS -> R.string.allergen_peanuts
    AllergenType.TREE_NUTS -> R.string.allergen_tree_nuts
    AllergenType.MILK -> R.string.allergen_milk
    AllergenType.EGGS -> R.string.allergen_eggs
    AllergenType.WHEAT_GLUTEN -> R.string.allergen_wheat
    AllergenType.SOY -> R.string.allergen_soy
    AllergenType.FISH -> R.string.allergen_fish
    AllergenType.CRUSTACEANS -> R.string.allergen_crustaceans
    AllergenType.MOLLUSCS -> R.string.allergen_molluscs
    AllergenType.SESAME -> R.string.allergen_sesame
    AllergenType.MUSTARD -> R.string.allergen_mustard
    AllergenType.CELERY -> R.string.allergen_celery
    AllergenType.LUPIN -> R.string.allergen_lupin
    AllergenType.SULPHITES -> R.string.allergen_sulphites
}
