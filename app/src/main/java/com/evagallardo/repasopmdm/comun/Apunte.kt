package com.evagallardo.repasopmdm.comun

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.ui.theme.BordeNota
import com.evagallardo.repasopmdm.ui.theme.FondoNota

/**
 * Plantilla de "página de apuntes": Scaffold + TopAppBar con botón volver
 * y un Column con scroll vertical donde van los ejemplos.
 *
 * OJO: dentro de un Column con verticalScroll NO se puede usar fillMaxHeight()
 * ni weight() en vertical (la altura sería infinita). Por eso los ejemplos
 * de Box/weight usan alturas fijas con height().
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaApunte(
    titulo: String,
    onVolver: () -> Unit,
    contenido: @Composable ColumnScope.() -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(titulo, maxLines = 1) },
                navigationIcon = {
                    TextButton(onClick = onVolver) { Text("←", fontSize = 24.sp) }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)          // padding que nos da el Scaffold (barras)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            content = contenido
        )
    }
}

/** Título de un ejemplo dentro de la página. */
@Composable
fun Seccion(texto: String) {
    Column {
        Text(texto, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        HorizontalDivider(modifier = Modifier.padding(top = 4.dp))
    }
}

/** Nota de teoría (fondo amarillo) para leer como apuntes. */
@Composable
fun Nota(texto: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, BordeNota, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = FondoNota)
    ) {
        Text(texto, modifier = Modifier.padding(12.dp), fontSize = 14.sp)
    }
}

/** Fragmento de código para memorizar (texto monoespaciado). */
@Composable
fun Codigo(texto: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Text(
            texto.trimIndent(),
            modifier = Modifier.padding(12.dp),
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp
        )
    }
}
