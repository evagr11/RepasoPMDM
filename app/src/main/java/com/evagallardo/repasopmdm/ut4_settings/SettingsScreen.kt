package com.evagallardo.repasopmdm.ut4_settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.R
import com.evagallardo.repasopmdm.ui.theme.colorAppBackground
import com.evagallardo.repasopmdm.ui.theme.colorBackgroundComponentSelected
import com.evagallardo.repasopmdm.ui.theme.colorPrimaryButton
import com.evagallardo.repasopmdm.ui.theme.colorSettingsCard
import com.evagallardo.repasopmdm.ui.theme.colorSettingsText
import kotlinx.coroutines.launch

/**
 * Pantalla de ajustes de la SettingApp (UT4, módulos 8.1 a 8.6).
 *
 * Muestra y guarda en la base de datos local ([SettingsDataStore]) las preferencias
 * del usuario: nickname, recibir notificaciones, vibración y sonidos.
 *
 * Flujo de datos:
 * - **Leer**: cada `Flow` de [SettingsDataStore] se convierte en estado de Compose con
 *   `collectAsState`; cuando cambia la base de datos, la pantalla se recompone sola.
 * - **Guardar**: los `set...` son funciones suspendidas, así que se lanzan dentro de
 *   una corrutina con `coroutineScope.launch { }` (no en el hilo de la IU).
 *
 * @param onBackSelected se llama al pulsar la flecha de volver de la TopAppBar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onBackSelected: () -> Unit = {}) {
    // 1º Contexto actual de la app (lo necesita DataStore)
    val context = LocalContext.current

    // 2º Base de datos de preferencias. Con remember NO se vuelve a crear en cada recomposición
    val settingsDataStore = remember { SettingsDataStore(context) }

    // 3º Corrutina ligada a esta pantalla para llamar a las funciones suspendidas
    val coroutineScope = rememberCoroutineScope()

    // 4º Escuchar los cambios de cada preferencia (valor inicial mientras se lee la BD)
    val notificationsEnabled by settingsDataStore.notificationsEnabled.collectAsState(initial = true)
    val vibrationEnabled by settingsDataStore.vibrationEnabled.collectAsState(initial = true)
    val soundsEnabled by settingsDataStore.soundsEnabled.collectAsState(initial = true)
    val username by settingsDataStore.username.collectAsState(initial = "")

    // Variable temporal (módulo 8.4):
    //  - usernameText: lo que el usuario está escribiendo en el campo.
    //  - username: el último valor guardado en DataStore.
    // Solo se guarda en la BD al pulsar «Guardar».
    var usernameText by rememberSaveable { mutableStateOf("") }
    // Cuando llega (o cambia) el username guardado, se copia en el campo
    LaunchedEffect(username) { usernameText = username }

    Scaffold(
        containerColor = colorAppBackground,
        topBar = {
            TopAppBar(
                title = { Text("Ajustes", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { onBackSelected() }) {
                        // Icono SVG importado como Vector Asset en res/drawable (módulo 8.1, paso 3.3)
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = "Volver"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorAppBackground,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // --- Card NickName ---
            SectionTitle("PERFIL")
            SettingsCard {
                UsernameSetting(
                    username = usernameText,
                    savedUsername = username,
                    onUsernameChanged = { usernameText = it },
                    onSave = {
                        coroutineScope.launch { settingsDataStore.setUsername(usernameText) }
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- Card Preferencias: 3 llamadas al composable reutilizable SettingsSwitch ---
            SectionTitle("PREFERENCIAS")
            SettingsCard {
                SettingsSwitch(
                    title = "Notificaciones",
                    description = "Recibir avisos de la app",
                    checked = notificationsEnabled,
                    onCheckedChange = { isChecked ->
                        coroutineScope.launch { settingsDataStore.setNotificationsEnabled(isChecked) }
                    }
                )
                HorizontalDivider(color = colorAppBackground)
                SettingsSwitch(
                    title = "Vibración",
                    description = "Vibrar al recibir una notificación",
                    checked = vibrationEnabled,
                    // Sin notificaciones no tiene sentido vibrar: se desactiva el switch
                    enabled = notificationsEnabled,
                    onCheckedChange = { isChecked ->
                        coroutineScope.launch { settingsDataStore.setVibrationEnabled(isChecked) }
                    }
                )
                HorizontalDivider(color = colorAppBackground)
                SettingsSwitch(
                    title = "Sonidos",
                    description = "Reproducir un sonido al recibir una notificación",
                    checked = soundsEnabled,
                    enabled = notificationsEnabled,
                    onCheckedChange = { isChecked ->
                        coroutineScope.launch { settingsDataStore.setSoundsEnabled(isChecked) }
                    }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // --- Módulo 8.6: OutlinedButton que restablece los ajustes ---
            OutlinedButton(
                onClick = {
                    coroutineScope.launch { settingsDataStore.resetSetting() }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.5.dp, colorPrimaryButton),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = colorPrimaryButton)
            ) {
                Text("RESTABLECER AJUSTES", fontWeight = FontWeight.Bold)
            }
        }
    }
}

/** Título pequeño de cada bloque de ajustes. */
@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        color = colorSettingsText,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
    )
}

/** Tarjeta con el fondo de las tarjetas de la app. */
@Composable
private fun SettingsCard(content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = colorSettingsCard)
    ) {
        Column { content() }
    }
}

/**
 * Campo para escribir el nickname y botón para guardarlo (módulo 8.4).
 *
 * No guarda nada por sí mismo (*state hoisting*): recibe el texto y avisa con eventos.
 *
 * @param username texto que se muestra en el campo.
 * @param savedUsername último nombre guardado en la base de datos (para el saludo).
 * @param onUsernameChanged se llama cada vez que el usuario escribe.
 * @param onSave se llama al pulsar «Guardar» o el botón Hecho del teclado.
 */
@Composable
fun UsernameSetting(
    username: String = "AristiDev",
    savedUsername: String = "",
    onUsernameChanged: (String) -> Unit = {},
    onSave: () -> Unit = {}
) {
    val focusManager = LocalFocusManager.current
    val save = {
        onSave()
        focusManager.clearFocus() // cierra el teclado
    }

    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text(
            text = if (savedUsername.isBlank()) "Todavía no has guardado tu nombre"
            else "Hola, $savedUsername",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = username,
            onValueChange = { onUsernameChanged(it) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Nickname") },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { save() }),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = colorBackgroundComponentSelected,
                focusedBorderColor = colorBackgroundComponentSelected,
                unfocusedBorderColor = colorSettingsText,
                focusedLabelColor = colorBackgroundComponentSelected,
                unfocusedLabelColor = colorSettingsText
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { save() },
            // Solo se puede guardar si hay texto y es distinto del guardado
            enabled = username.isNotBlank() && username.trim() != savedUsername,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorPrimaryButton,
                contentColor = Color.White
            )
        ) {
            Text("Guardar", fontWeight = FontWeight.Bold)
        }
    }
}

/**
 * Composable reutilizable para cada preferencia con interruptor (módulo 8.5).
 *
 * Antes había 3 bloques con el mismo código; ahora SettingsScreen lo llama 3 veces
 * cambiando solo sus argumentos.
 *
 * @param title nombre de la preferencia.
 * @param description explicación debajo del título.
 * @param checked valor actual (viene de la base de datos).
 * @param enabled si es `false`, el switch se ve atenuado y no se puede pulsar.
 * @param onCheckedChange se llama con el nuevo valor al pulsar el switch.
 */
@Composable
fun SettingsSwitch(
    title: String,
    description: String,
    checked: Boolean,
    enabled: Boolean = true,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = if (enabled) Color.White else colorSettingsText
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = description,
                fontSize = 14.sp,
                color = colorSettingsText
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = { onCheckedChange(it) },
            enabled = enabled,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = colorBackgroundComponentSelected,
                uncheckedThumbColor = colorSettingsText,
                uncheckedTrackColor = colorAppBackground,
                uncheckedBorderColor = colorSettingsText
            )
        )
    }
}

/** Vista previa del campo de nickname. */
@Preview
@Composable
private fun UsernameSettingPreview() {
    SettingsCard { UsernameSetting(username = "AristiDev", savedUsername = "Eva") }
}

/** Vista previa de un switch de preferencia. */
@Preview
@Composable
private fun SettingsSwitchPreview() {
    SettingsCard {
        SettingsSwitch(
            title = "Notificaciones",
            description = "Recibir avisos de la app",
            checked = true,
            onCheckedChange = {}
        )
    }
}
