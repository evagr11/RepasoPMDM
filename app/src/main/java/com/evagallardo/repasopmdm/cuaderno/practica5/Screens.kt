package com.evagallardo.repasopmdm.cuaderno.practica5

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey

@Composable
private fun BarraInferior(actual: NavKey, onSeccion: (NavKey) -> Unit) {
    NavigationBar {
        NavigationBarItem(selected = actual == InicioP5, onClick = { onSeccion(InicioP5) },
            icon = { Text("🏠") }, label = { Text("Inicio") })
        NavigationBarItem(selected = actual == ListadoLibros, onClick = { onSeccion(ListadoLibros) },
            icon = { Text("📚") }, label = { Text("Libros") })
        NavigationBarItem(selected = actual == AcercaDe, onClick = { onSeccion(AcercaDe) },
            icon = { Text("ℹ️") }, label = { Text("Acerca de") })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInicio(onLibros: () -> Unit, onAcercaDe: () -> Unit, onSalir: () -> Unit, onSeccion: (NavKey) -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Mi biblioteca") }, actions = { TextButton(onClick = onSalir) { Text("✕") } }) },
        bottomBar = { BarraInferior(InicioP5, onSeccion) }
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("📖 Mi biblioteca", fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Button(onClick = onLibros, modifier = Modifier.fillMaxWidth()) { Text("Ver listado de libros") }
            OutlinedButton(onClick = onAcercaDe, modifier = Modifier.fillMaxWidth()) { Text("Acerca de") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListado(libros: List<Libro>, onLibro: (Libro) -> Unit, onVolver: () -> Unit, onSeccion: (NavKey) -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Libros") }, navigationIcon = { TextButton(onClick = onVolver) { Text("←") } }) },
        bottomBar = { BarraInferior(ListadoLibros, onSeccion) }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            libros.forEach { libro ->
                Card(Modifier.fillMaxWidth()) {
                    Row(
                        Modifier.fillMaxWidth().padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(libro.titulo, fontWeight = FontWeight.Bold)
                            Text("${libro.autor} · ${libro.anio}", fontSize = 13.sp, color = Color.Gray)
                        }
                        Button(onClick = { onLibro(libro) }) { Text("Ver") }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalle(libro: Libro, onVolver: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Detalle") }, navigationIcon = { TextButton(onClick = onVolver) { Text("←") } }) }
    ) { padding ->
        Column(Modifier.padding(padding).padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(libro.titulo, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Row { Text("Autor: ", fontWeight = FontWeight.Bold); Text(libro.autor) }
            Row { Text("Año: ", fontWeight = FontWeight.Bold); Text(libro.anio.toString()) }
            Text(libro.resumen)
            Button(onClick = onVolver) { Text("Volver") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAcercaDe(onVolver: () -> Unit, onSeccion: (NavKey) -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Acerca de") }, navigationIcon = { TextButton(onClick = onVolver) { Text("←") } }) },
        bottomBar = { BarraInferior(AcercaDe, onSeccion) }
    ) { padding ->
        Column(Modifier.padding(padding).padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Mi biblioteca v1.0", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Práctica 5 del cuaderno de PMDM (2º DAM).")
            Text("Autora: Eva Gallardo")
        }
    }
}
