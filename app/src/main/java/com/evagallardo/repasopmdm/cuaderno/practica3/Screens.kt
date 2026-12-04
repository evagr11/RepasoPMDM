package com.evagallardo.repasopmdm.cuaderno.practica3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListado(asignaturas: List<Asignatura>, onSalir: () -> Unit, onSeleccionar: (Asignatura) -> Unit) {
    Scaffold(topBar = {
        TopAppBar(title = { Text("Asignaturas") }, actions = { TextButton(onClick = onSalir) { Text("✕") } })
    }) { padding ->
        Column(Modifier.padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            asignaturas.forEach { asignatura ->
                Column {
                    Button(onClick = { onSeleccionar(asignatura) }, modifier = Modifier.fillMaxWidth()) {
                        Text(asignatura.nombre)
                    }
                    Text(asignatura.descripcion, fontSize = 13.sp, color = Color.Gray)   // actividad adicional
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalle(nombre: String, horas: Int, profesor: String, onVolver: () -> Unit) {
    Scaffold(topBar = {
        TopAppBar(title = { Text("Detalle") }, navigationIcon = { TextButton(onClick = onVolver) { Text("←") } })
    }) { padding ->
        Column(Modifier.padding(padding).padding(20.dp)) {
            Text("Asignatura: $nombre", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Horas: $horas")
            Text("Profesor/a: $profesor")
            Spacer(Modifier.height(20.dp))
            Button(onClick = onVolver) { Text("Volver al listado") }
        }
    }
}
