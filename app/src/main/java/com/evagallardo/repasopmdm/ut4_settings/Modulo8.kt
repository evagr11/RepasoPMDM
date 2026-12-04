package com.evagallardo.repasopmdm.ut4_settings

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.evagallardo.repasopmdm.comun.Codigo
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion

/* ============ UT4 · MÓDULO 8 (8.1 - 8.6). SETTINGSAPP: PERSISTENCIA CON DATASTORE ============ */

@Composable
fun Modulo8Screen(onVolver: () -> Unit = {}, onAbrirSettings: () -> Unit = {}) {
    PantallaApunte("Módulo 8 · SettingsApp (DataStore)", onVolver) {
        Nota("remember y rememberSaveable guardan el estado mientras la app está abierta. " +
                "Si la cierras, se pierde. Para que los ajustes del usuario SIGAN AHÍ al volver a abrir la app " +
                "hay que guardarlos en una base de datos local: DataStore Preferences (pares clave → valor).")

        Button(onClick = onAbrirSettings, modifier = Modifier.fillMaxWidth()) {
            Text("Abrir la SettingsApp hecha")
        }

        Seccion("8.1 · Estructura y navegación")
        Nota("1) Nueva clave en Routes.kt  2) entry<Settings> en AppNavigation  3) botón en el menú que hace backStack.add(Settings)  " +
                "4) SettingsScreen(onBackSelected) con Scaffold + TopAppBar con flecha (icono SVG importado como Vector Asset en res/drawable).")

        Seccion("8.2 · Añadir la librería")
        Codigo("""
            # libs.versions.toml
            [versions]
            datastore = "1.2.1"
            [libraries]
            androidx-datastore-preferences = { module = "androidx.datastore:datastore-preferences", version.ref = "datastore" }

            // app/build.gradle.kts
            implementation(libs.androidx.datastore.preferences)
        """)

        Seccion("8.2 · SettingsDataStore.kt: 3 pasos")
        Codigo("""
            // 1º La base de datos
            val Context.datastore by preferencesDataStore(name = "settings")

            // 2º Las claves
            private object PreferencesKey {
                val NOTIFICATIONS = booleanPreferencesKey("notifications")
                val USERNAME = stringPreferencesKey("username")
            }

            // 3º Clase que LEE (Flow) y GUARDA (suspend + edit)
            class SettingsDataStore(private val context: Context) {
                val notificationsEnabled: Flow<Boolean> =
                    context.datastore.data.map { it[PreferencesKey.NOTIFICATIONS] ?: true }

                suspend fun setNotificationsEnabled(enabled: Boolean) {
                    context.datastore.edit { it[PreferencesKey.NOTIFICATIONS] = enabled }
                }
            }
        """)
        Nota("?: true → si la clave todavía no existe (app recién instalada) se usa el valor por defecto.\n" +
                "edit es una función SUSPENDIDA: por eso set... lleva suspend y se llama dentro de una corrutina.")

        Seccion("8.2 · Enlazar la pantalla con la BD")
        Codigo("""
            val context = LocalContext.current
            val settingsDataStore = remember { SettingsDataStore(context) } // no recrearla en cada recomposición
            val coroutineScope = rememberCoroutineScope()

            val notificationsEnabled by settingsDataStore
                .notificationsEnabled.collectAsState(initial = true)   // Flow → estado

            Switch(
                checked = notificationsEnabled,
                onCheckedChange = { isChecked ->
                    coroutineScope.launch {                            // corrutina
                        settingsDataStore.setNotificationsEnabled(isChecked)
                    }
                }
            )
        """)

        Seccion("8.3 · Vibración y sonidos")
        Nota("Lo mismo 2 veces más: clave VIBRATION y SOUNDS en PreferencesKey, su Flow y su set... en la clase, " +
                "y su collectAsState + Switch en la pantalla.")

        Seccion("8.4 · Persistir un String (username)")
        Codigo("""
            val username by settingsDataStore.username.collectAsState(initial = "")
            var usernameText by rememberSaveable { mutableStateOf("") }
            LaunchedEffect(username) { usernameText = username }

            UsernameSetting(
                username = usernameText,                          // lo que se escribe
                onUsernameChanged = { usernameText = it },
                onSave = { coroutineScope.launch { settingsDataStore.setUsername(usernameText) } }
            )
        """)
        Nota("usernameText = lo que el usuario está escribiendo.  username = el último valor guardado en DataStore. " +
                "Solo se escribe en la BD al pulsar Guardar.")

        Seccion("8.5 · Reutilizar componentes: SettingsSwitch")
        Codigo("""
            @Composable
            fun SettingsSwitch(title: String, description: String,
                               checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) { Text(title); Text(description) }
                    Switch(checked = checked, onCheckedChange = onCheckedChange)
                }
            }
            // y en SettingsScreen se llama 3 veces cambiando solo los argumentos
        """)

        Seccion("8.6 · Restablecer ajustes")
        Codigo("""
            suspend fun resetSetting() {
                context.datastore.edit { it.clear() }   // todas las claves vuelven al valor por defecto
            }

            OutlinedButton(onClick = { coroutineScope.launch { settingsDataStore.resetSetting() } }) {
                Text("RESTABLECER AJUSTES")
            }
        """)
    }
}
