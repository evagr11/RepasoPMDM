package com.evagallardo.repasopmdm.inscripcioncurso.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Colores = lightColorScheme(
    primary = AzulPrincipal,
    onPrimary = Color.White,
    background = Color.White,
    surface = Color.White
)

@Composable
fun InscripcionTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Colores, typography = Typography(), content = content)
}
