package com.evagallardo.repasopmdm.cuaderno.practica2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaMenu(onListado: () -> Unit, onSalir: () -> Unit) {
    Scaffold(topBar = {
        TopAppBar(title = { Text("Práctica 2") }, actions = { TextButton(onClick = onSalir) { Text("✕") } })
    }) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Mis asignaturas", fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Button(onClick = onListado, modifier = Modifier.padding(top = 16.dp)) { Text("Consultar listado") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListado(onDetalle: () -> Unit, onVolver: () -> Unit) {
    // actividad adicional: un icono (emoji) distinto para cada asignatura
    val asignaturas = listOf("💻" to "Programación", "🗄️" to "Bases de datos", "🖥️" to "Sistemas informáticos")
    Scaffold(topBar = {
        TopAppBar(title = { Text("Listado") }, navigationIcon = { TextButton(onClick = onVolver) { Text("←") } })
    }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            asignaturas.forEach { (icono, nombre) ->
                Card(Modifier.fillMaxWidth()) {
                    Row(
                        Modifier.fillMaxWidth().padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("$icono  $nombre", fontSize = 18.sp)
                        Button(onClick = onDetalle) { Text("Detalles") }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalle(onVolver: () -> Unit) {
    Scaffold(topBar = {
        TopAppBar(title = { Text("Detalle") }, navigationIcon = { TextButton(onClick = onVolver) { Text("←") } })
    }) { padding ->
        Column(Modifier.padding(padding).padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Nombre de la asignatura", fontWeight = FontWeight.Bold)
            Text("Descripción: contenido genérico (en la práctica 3 se envían los datos reales).")
            Text("Número de horas: —")
            Button(onClick = onVolver) { Text("Volver") }
        }
    }
}
