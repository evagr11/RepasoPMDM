package com.evagallardo.repasopmdm.cuaderno.practica1

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable data object Inicio : NavKey
@Serializable data object Segunda : NavKey

@Composable
fun AppNavigation(onSalir: () -> Unit = {}) {
    val backStack = rememberNavBackStack(Inicio)
    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() else onSalir() },
        entryProvider = entryProvider {
            entry<Inicio> {
                PantallaInicio(onContinuar = { backStack.add(Segunda) }, onSalir = onSalir)
            }
            entry<Segunda> {
                PantallaSegunda(onVolver = { backStack.removeLastOrNull() })
            }
        }
    )
}
