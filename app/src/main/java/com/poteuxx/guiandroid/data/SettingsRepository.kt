package com.poteuxx.guiandroid.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

data class UserPreferences(
    val iconSize: Int = 56,
    val gridColumns: Int = 4,
    val showLabels: Boolean = true,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val useDynamicColor: Boolean = true,
    val accentColor: Long = 0xFF6750A4, // Default Material 3 Purple
    val backgroundOpacity: Float = 1.0f
)

enum class ThemeMode { LIGHT, DARK, SYSTEM }

class SettingsRepository(private val context: Context) {
    
    private object Keys {
        val ICON_SIZE = intPreferencesKey("icon_size")
        val GRID_COLUMNS = intPreferencesKey("grid_columns")
        val SHOW_LABELS = booleanPreferencesKey("show_labels")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val USE_DYNAMIC_COLOR = booleanPreferencesKey("use_dynamic_color")
        val ACCENT_COLOR = longPreferencesKey("accent_color")
        val BACKGROUND_OPACITY = floatPreferencesKey("background_opacity")
    }

    val userPreferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { preferences ->
        UserPreferences(
            iconSize = preferences[Keys.ICON_SIZE] ?: 56,
            gridColumns = preferences[Keys.GRID_COLUMNS] ?: 4,
            showLabels = preferences[Keys.SHOW_LABELS] ?: true,
            themeMode = ThemeMode.valueOf(preferences[Keys.THEME_MODE] ?: ThemeMode.SYSTEM.name),
            useDynamicColor = preferences[Keys.USE_DYNAMIC_COLOR] ?: true,
            accentColor = preferences[Keys.ACCENT_COLOR] ?: 0xFF6750A4,
            backgroundOpacity = preferences[Keys.BACKGROUND_OPACITY] ?: 1.0f
        )
    }

    suspend fun updateIconSize(size: Int) {
        context.dataStore.edit { it[Keys.ICON_SIZE] = size }
    }

    suspend fun updateGridColumns(columns: Int) {
        context.dataStore.edit { it[Keys.GRID_COLUMNS] = columns }
    }

    suspend fun updateShowLabels(show: Boolean) {
        context.dataStore.edit { it[Keys.SHOW_LABELS] = show }
    }

    suspend fun updateAccentColor(color: Long) {
        context.dataStore.edit { it[Keys.ACCENT_COLOR] = color }
    }
}
