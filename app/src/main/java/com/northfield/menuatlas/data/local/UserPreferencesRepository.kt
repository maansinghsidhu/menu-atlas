package com.northfield.menuatlas.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

val Context.menuAtlasDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "menuatlas_prefs",
)

enum class ThemePreference {
    SYSTEM,
    LIGHT,
    DARK,
}

data class UserPreferencesSnapshot(
    val themePreference: ThemePreference = ThemePreference.SYSTEM,
    val useDynamicColor: Boolean = false,
    val activeProfileId: String = DEFAULT_PROFILE_ID,
    val targetLanguageCode: String = "ja",
    val highContrastChefCard: Boolean = false,
    val debugProPreview: Boolean = false,
    val lastSyncedEpochMs: Long = 0L,
) {
    companion object {
        const val DEFAULT_PROFILE_ID = "default_traveler"
    }
}

class UserPreferencesRepository(
    private val dataStore: DataStore<Preferences>,
) {
    private val keyTheme = stringPreferencesKey("theme_pref")
    private val keyDynamicColor = booleanPreferencesKey("dynamic_color")
    private val keyActiveProfileId = stringPreferencesKey("active_profile_id")
    private val keyTargetLang = stringPreferencesKey("target_lang_code")
    private val keyHighContrast = booleanPreferencesKey("high_contrast_card")
    private val keyDebugPro = booleanPreferencesKey("debug_pro_preview")
    private val keyLastSynced = longPreferencesKey("last_synced_epoch_ms")

    val preferencesFlow: Flow<UserPreferencesSnapshot> = dataStore.data.map { prefs ->
        UserPreferencesSnapshot(
            themePreference = prefs[keyTheme]?.let {
                runCatching { ThemePreference.valueOf(it) }.getOrNull()
            } ?: ThemePreference.SYSTEM,
            useDynamicColor = prefs[keyDynamicColor] ?: false,
            activeProfileId = prefs[keyActiveProfileId]
                ?: UserPreferencesSnapshot.DEFAULT_PROFILE_ID,
            targetLanguageCode = prefs[keyTargetLang] ?: "ja",
            highContrastChefCard = prefs[keyHighContrast] ?: false,
            debugProPreview = prefs[keyDebugPro] ?: false,
            lastSyncedEpochMs = prefs[keyLastSynced] ?: 0L,
        )
    }

    suspend fun getSnapshot(): UserPreferencesSnapshot = withContext(Dispatchers.IO) {
        preferencesFlow.first()
    }

    suspend fun setThemePreference(theme: ThemePreference) {
        withContext(Dispatchers.IO) {
            dataStore.edit { it[keyTheme] = theme.name }
        }
    }

    suspend fun setUseDynamicColor(enabled: Boolean) {
        withContext(Dispatchers.IO) {
            dataStore.edit { it[keyDynamicColor] = enabled }
        }
    }

    suspend fun setActiveProfileId(profileId: String) {
        withContext(Dispatchers.IO) {
            dataStore.edit { it[keyActiveProfileId] = profileId }
        }
    }

    suspend fun setTargetLanguageCode(code: String) {
        withContext(Dispatchers.IO) {
            dataStore.edit { it[keyTargetLang] = code }
        }
    }

    suspend fun setHighContrastChefCard(enabled: Boolean) {
        withContext(Dispatchers.IO) {
            dataStore.edit { it[keyHighContrast] = enabled }
        }
    }

    suspend fun setDebugProPreview(enabled: Boolean) {
        withContext(Dispatchers.IO) {
            dataStore.edit { it[keyDebugPro] = enabled }
        }
    }

    suspend fun setLastSyncedEpochMs(epochMs: Long) {
        withContext(Dispatchers.IO) {
            dataStore.edit { it[keyLastSynced] = epochMs }
        }
    }
}
