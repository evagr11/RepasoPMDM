package com.evagallardo.repasopmdm.core

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey

/** Elemento del menú: título, subtítulo y a qué clave navega. */
data class OpcionMenu(val titulo: String, val subtitulo: String, val clave: NavKey)

/** Separador de bloque (cabecera) dentro de la lista. */
private sealed interface FilaMenu
private data class Cabecera(val texto: String) : FilaMenu
private data class Fila(val opcion: OpcionMenu) : FilaMenu

private val filas: List<FilaMenu> = listOf(
    Cabecera("Examen día 02/12/2026"),
    Fila(OpcionMenu("Examen A · Inscripción a un curso", "2 pantallas + estado + Navigation 3 (carpeta inscripcioncurso)", ExamenInscripcion)),

    Cabecera("⭐ Antes del examen"),
    Fila(OpcionMenu("Chuleta rápida", "Lo imprescindible en una pantalla", Chuleta)),
    Fila(OpcionMenu("Examen A · Destino turístico", "Solución completa (Box+Image, Column, Row, Button, Modifier)", ExamenA)),
    Fila(OpcionMenu("Examen B · Ficha de videojuego", "Solución completa PantallaJuegoB()", ExamenB)),

    Cabecera("📘 UT3 · Apuntes (módulos de clase)"),
    Fila(OpcionMenu("Módulo 1 · Componentes básicos", "Text, Button, Image, @Preview", M1Componentes)),
    Fila(OpcionMenu("Módulo 2 · Organización", "Column, Row, Box, alineaciones, weight", M2Organizacion)),
    Fila(OpcionMenu("Módulo 3 · Modifier", "ProfileScreen paso a paso y el ORDEN del Modifier", M3Modifier)),
    Fila(OpcionMenu("Módulo 4 · TextField y estado", "remember, rememberSaveable, state hoisting, LazyColumn", M4Estado)),
    Fila(OpcionMenu("Módulo 5 · Menú principal", "Scaffold, TopAppBar, botones de menú", M5Scaffold)),
    Fila(OpcionMenu("Módulo 6 · Navigation 3", "NavKey, backStack, NavDisplay, paso de datos", M6Navegacion)),
    Fila(OpcionMenu("Módulo 7 · IMC App", "GenderSelector, HeightSelector, CounterSelector + resultado", IMC)),

    Cabecera("📗 UT4 · Capa de IU y persistencia de datos"),
    Fila(OpcionMenu("SettingsApp · Ajustes guardados", "Tarea1 UT4 · nickname, notificaciones, vibración y sonidos con DataStore", SettingsApp)),
    Fila(OpcionMenu("Módulo 8 · Apuntes SettingsApp", "8.1-8.6: DataStore, Flow, corrutinas, SettingsSwitch, restablecer", M8DataStore)),

    Cabecera("✍️ Entrenamiento"),
    Fila(OpcionMenu("Guía 1 · Nivel inicial", "7 ejercicios + reto final 'Mi perfil'", Guia1)),
    Fila(OpcionMenu("Guía 2 · Tarjetas", "Presentación, producto, noticia, oferta con Box, bienvenida", Guia2)),
    Fila(OpcionMenu("Cuaderno de prácticas 1", "5 prácticas con Navigation 3", Cuaderno)),

    Cabecera("🧪 Codelabs Google (Curso básico Android + Compose)"),
    Fila(OpcionMenu("Estado: calculadora de propinas", "Tarea2 · TextField, Switch, estado y recomposición", CodelabPropina)),
    Fila(OpcionMenu("NavHostController vs NavDisplay", "Tarea3 · la misma navegación con Navigation 2", NavHostDemo)),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(onOpcion: (NavKey) -> Unit = {}) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Repaso PMDM · UT3 y UT4") }) }
    ) { paddingValues ->
        // LazyColumn: lista optimizada (solo compone lo que se ve en pantalla)
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filas) { fila ->
                when (fila) {
                    is Cabecera -> Text(
                        fila.texto,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    is Fila -> TarjetaMenu(fila.opcion) { onOpcion(fila.opcion.clave) }
                }
            }
        }
    }
}

@Composable
private fun TarjetaMenu(opcion: OpcionMenu, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable { onClick() }) {
        Column(Modifier.padding(14.dp)) {
            Text(opcion.titulo, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(opcion.subtitulo, fontSize = 13.sp, color = Color.Gray)
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun MenuPreview() {
    MenuScreen()
}
