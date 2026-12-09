package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.orvaleDataStore: DataStore<Preferences> by preferencesDataStore(name = "orvale_prefs")

class ThemePreferences(private val context: Context) {

    private val darkThemeKey = booleanPreferencesKey("orvale_dark_theme")

    val isDarkTheme: Flow<Boolean?> = context.orvaleDataStore.data.map { prefs ->
        prefs[darkThemeKey]
    }

    suspend fun setDarkTheme(isDark: Boolean) {
        context.orvaleDataStore.edit { prefs ->
            prefs[darkThemeKey] = isDark
        }
    }
}
