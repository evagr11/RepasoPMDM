package com.evagallardo.repasopmdm.cuaderno.practica4

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/*
 * PRÁCTICA 4 · Navegación inferior
 * Se usa ESTADO (seleccion) para cambiar la sección; la barra inferior está siempre visible
 * porque forma parte del Scaffold (bottomBar). Iconos: emojis para no añadir la librería de iconos
 * (en el cuaderno: Icon(Icons.Default.Home, …) necesita material-icons).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(onSalir: () -> Unit = {}) {
    var seleccion by rememberSaveable { mutableIntStateOf(0) }
    val titulos = listOf("Inicio", "Favoritos", "Perfil")
    val iconos = listOf("🏠", "❤️", "👤")
    val descripciones = listOf(
        "Pantalla de inicio de la aplicación.",
        "Aquí aparecen tus elementos favoritos.",
        "Datos de tu perfil de usuario."
    )

    BackHandler { onSalir() }    // atrás del sistema → salir de la práctica

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(titulos[seleccion]) },
                actions = { TextButton(onClick = onSalir) { Text("✕") } }
            )
        },
        bottomBar = {
            NavigationBar {
                titulos.forEachIndexed { indice, titulo ->
                    NavigationBarItem(
                        selected = seleccion == indice,
                        onClick = { seleccion = indice },
                        icon = { Text(iconos[indice], fontSize = 20.sp) },
                        label = { Text(titulo) }
                    )
                }
            }
        }
    ) { padding ->
        ContenidoSeccion(titulos[seleccion], descripciones[seleccion], Modifier.padding(padding))
    }
}

@Composable
fun ContenidoSeccion(titulo: String, descripcion: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(24.dp)) {
        Text(titulo, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text(descripcion)
    }
}
