package com.evagallardo.repasopmdm.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ColoresClaros = lightColorScheme(
    primary = Morado,
    secondary = Gris,
    tertiary = Rosa
)

@Composable
fun RepasoTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColoresClaros,
        typography = Typography,
        content = content
    )
}
