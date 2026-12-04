package com.evagallardo.repasopmdm.cuaderno.practica2

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable data object MenuP2 : NavKey
@Serializable data object ListadoP2 : NavKey
@Serializable data object DetalleP2 : NavKey   // detalle genérico (en la P3 recibe datos)

@Composable
fun AppNavigation(onSalir: () -> Unit = {}) {
    val backStack = rememberNavBackStack(MenuP2)
    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() else onSalir() },
        entryProvider = entryProvider {
            entry<MenuP2> { PantallaMenu(onListado = { backStack.add(ListadoP2) }, onSalir = onSalir) }
            entry<ListadoP2> {
                PantallaListado(
                    onDetalle = { backStack.add(DetalleP2) },
                    onVolver = { backStack.removeLastOrNull() }
                )
            }
            entry<DetalleP2> { PantallaDetalle(onVolver = { backStack.removeLastOrNull() }) }
        }
    )
}
