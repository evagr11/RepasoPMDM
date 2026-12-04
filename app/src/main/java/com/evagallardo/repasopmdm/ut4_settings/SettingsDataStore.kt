package com.evagallardo.repasopmdm.ut4_settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/*
 * UT4 · SettingApp (módulos 8.2 a 8.6): persistencia de datos real con DataStore Preferences.
 *
 * DataStore guarda pares clave-valor en un fichero del móvil, así que los ajustes
 * NO se pierden al cerrar la app (a diferencia de remember/rememberSaveable).
 */

/**
 * 1º Base de datos local de preferencias, llamada «settings».
 *
 * Es una propiedad de extensión de [Context]: `preferencesDataStore` crea una única
 * instancia para toda la app (la forma más sencilla de usar la librería).
 */
val Context.datastore: DataStore<Preferences> by preferencesDataStore(name = "settings")

/**
 * 2º Claves de las preferencias guardadas en la base de datos.
 */
private object PreferencesKey {
    val NOTIFICATIONS = booleanPreferencesKey(name = "notifications")
    val VIBRATION = booleanPreferencesKey(name = "vibration")
    val SOUNDS = booleanPreferencesKey(name = "sounds")
    val USERNAME = stringPreferencesKey(name = "username")
}

/** Valores por defecto: los que tiene la app recién instalada o tras «Restablecer ajustes». */
private const val DEFAULT_NOTIFICATIONS = true
private const val DEFAULT_VIBRATION = true
private const val DEFAULT_SOUNDS = true
private const val DEFAULT_USERNAME = ""

/**
 * 3º Clase que escucha los cambios de las preferencias y los guarda en la base de datos.
 *
 * - Leer: cada preferencia es un [Flow] (flujo de datos) que emite un valor nuevo
 *   cada vez que cambia en la base de datos.
 * - Guardar: las funciones `set...` usan `edit`, que es una función **suspendida**,
 *   por eso también son `suspend` y hay que llamarlas desde una corrutina
 *   (en la pantalla, con `coroutineScope.launch { ... }`), nunca desde el hilo de la IU.
 *
 * @param context contexto de la app, necesario para acceder a [datastore].
 */
class SettingsDataStore(private val context: Context) {

    // --- a) Escuchar cambios (si la clave todavía no existe → valor por defecto) ---

    /** ¿Recibir notificaciones? */
    val notificationsEnabled: Flow<Boolean> = context.datastore.data.map { preferences ->
        preferences[PreferencesKey.NOTIFICATIONS] ?: DEFAULT_NOTIFICATIONS
    }

    /** ¿Vibrar al recibir notificaciones? */
    val vibrationEnabled: Flow<Boolean> = context.datastore.data.map { preferences ->
        preferences[PreferencesKey.VIBRATION] ?: DEFAULT_VIBRATION
    }

    /** ¿Sonar al recibir notificaciones? */
    val soundsEnabled: Flow<Boolean> = context.datastore.data.map { preferences ->
        preferences[PreferencesKey.SOUNDS] ?: DEFAULT_SOUNDS
    }

    /** Nombre de usuario (nickname). */
    val username: Flow<String> = context.datastore.data.map { preferences ->
        preferences[PreferencesKey.USERNAME] ?: DEFAULT_USERNAME
    }

    // --- b) Actualizar los valores en la base de datos ---

    /** Guarda si se reciben notificaciones. */
    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.datastore.edit { preferences ->
            preferences[PreferencesKey.NOTIFICATIONS] = enabled
        }
    }

    /** Guarda si vibra el móvil. */
    suspend fun setVibrationEnabled(enabled: Boolean) {
        context.datastore.edit { preferences ->
            preferences[PreferencesKey.VIBRATION] = enabled
        }
    }

    /** Guarda si suena el móvil. */
    suspend fun setSoundsEnabled(enabled: Boolean) {
        context.datastore.edit { preferences ->
            preferences[PreferencesKey.SOUNDS] = enabled
        }
    }

    /** Guarda el nombre de usuario (sin espacios al principio ni al final). */
    suspend fun setUsername(username: String) {
        context.datastore.edit { preferences ->
            preferences[PreferencesKey.USERNAME] = username.trim()
        }
    }

    /** Módulo 8.6: borra todas las preferencias, así vuelven a sus valores por defecto. */
    suspend fun resetSetting() {
        context.datastore.edit { preferences ->
            preferences.clear()
        }
    }
}
