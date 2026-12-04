package com.evagallardo.repasopmdm.cuaderno.practica1

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun PantallaInicio(onContinuar: () -> Unit = {}, onSalir: () -> Unit = {}) {
    Scaffold(
        topBar = {   // actividad adicional: TopAppBar
            TopAppBar(
                title = { Text("Inicio") },
                actions = { TextButton(onClick = onSalir) { Text("✕") } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Bienvenido a mi aplicación", fontSize = 22.sp)
            Button(onClick = onContinuar, modifier = Modifier.padding(top = 16.dp)) { Text("Ir a la segunda pantalla") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun PantallaSegunda(onVolver: () -> Unit = {}) {
    Scaffold(topBar = { TopAppBar(title = { Text("Segunda pantalla") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Esta es la segunda pantalla", fontSize = 22.sp)
            Button(onClick = onVolver, modifier = Modifier.padding(top = 16.dp)) { Text("Volver") }
        }
    }
}
