package com.example.techeventapp.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

// Creamos la instancia de DataStore
val Context.dataStore by preferencesDataStore(name = "user_settings")

class UserPreferences(private val context: Context) {

    // Definimos las llaves (los nombres de lo que vamos a guardar)
    private val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")
    private val IS_OFFLINE_MODE = booleanPreferencesKey("is_offline_mode")

    // Flujos para leer los datos (asíncronos)
    val isDarkModeFlow = context.dataStore.data.map { it[IS_DARK_MODE] ?: false }
    val isOfflineModeFlow = context.dataStore.data.map { it[IS_OFFLINE_MODE] ?: true }

    // Funciones para guardar los datos
    suspend fun saveDarkMode(enabled: Boolean) {
        context.dataStore.edit { it[IS_DARK_MODE] = enabled }
    }

    suspend fun saveOfflineMode(enabled: Boolean) {
        context.dataStore.edit { it[IS_OFFLINE_MODE] = enabled }
    }
}