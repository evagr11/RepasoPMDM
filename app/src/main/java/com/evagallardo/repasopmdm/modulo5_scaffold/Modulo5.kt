package com.evagallardo.repasopmdm.modulo5_scaffold

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.evagallardo.repasopmdm.comun.Codigo
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion

/*
 * MÓDULO 5. MENÚ PRINCIPAL DE NUESTRAS APPS
 * Scaffold = "andamio" de Material 3: coloca topBar, bottomBar, floatingActionButton
 * y el contenido. Al contenido le pasa paddingValues para que no quede debajo de las barras.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreenClase(
    modifier: Modifier = Modifier,
    onIMCSelected: () -> Unit = {},          // callbacks: el menú NO navega, AVISA a quien lo llama
    onSettingSelected: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("AristiDev Apps") }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = { onIMCSelected() }) { Text("IMC Calculator") }
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { onSettingSelected() }) { Text("Settings") }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MenuScreenClasePreview() {
    MenuScreenClase()
}

@Composable
fun Modulo5Screen(onVolver: () -> Unit = {}) {
    var ultimo by remember { mutableStateOf("ninguno") }
    PantallaApunte("Módulo 5 · Menú principal", onVolver) {
        Seccion("MenuScreen de clase (dentro de un marco)")
        Box(Modifier.fillMaxWidth().height(260.dp).border(2.dp, Color.Gray)) {
            MenuScreenClase(
                onIMCSelected = { ultimo = "IMC" },
                onSettingSelected = { ultimo = "Settings" }
            )
        }
        Text("Último botón pulsado: $ultimo")
        Nota("Los botones reciben funciones lambda (callbacks) como parámetros: onIMCSelected: () -> Unit. " +
                "Así MenuScreen no sabe nada de la navegación; es AppNavigation quien decide qué hacer (backStack.add(IMC)).")
        Seccion("Partes del Scaffold")
        Codigo("""
            Scaffold(
                topBar = { TopAppBar(title = { Text("Título") }) },
                bottomBar = { NavigationBar { ... } },
                floatingActionButton = { FloatingActionButton(onClick = {}) { Text("+") } },
                containerColor = Color.White
            ) { paddingValues ->
                Column(Modifier.padding(paddingValues)) { ... }
            }
        """)
        Nota("TopAppBar es experimental → @OptIn(ExperimentalMaterial3Api::class) encima de la función.")
        Seccion("Scaffold con FAB")
        var n by remember { mutableStateOf(0) }
        Box(Modifier.fillMaxWidth().height(200.dp).border(2.dp, Color.Gray)) {
            Scaffold(
                floatingActionButton = { FloatingActionButton(onClick = { n++ }) { Text("+") } }
            ) { p ->
                Column(Modifier.padding(p).padding(16.dp), verticalArrangement = Arrangement.Center) {
                    Text("Pulsa el FAB: $n")
                }
            }
        }
    }
}
