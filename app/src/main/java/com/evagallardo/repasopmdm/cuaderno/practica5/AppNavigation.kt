package com.evagallardo.repasopmdm.cuaderno.practica5

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable data object InicioP5 : NavKey
@Serializable data object ListadoLibros : NavKey
@Serializable data class DetalleLibro(val libro: Libro) : NavKey   // envía el objeto completo (Libro es @Serializable)
@Serializable data object AcercaDe : NavKey

@Composable
fun AppNavigation(onSalir: () -> Unit = {}) {
    val backStack = rememberNavBackStack(InicioP5)

    // Barra inferior (actividad adicional): deja la pila con Inicio y, si hace falta, la sección elegida
    val irASeccion: (NavKey) -> Unit = { destino ->
        while (backStack.size > 1) backStack.removeLastOrNull()
        if (destino != InicioP5) backStack.add(destino)
    }
    val volver: () -> Unit = { backStack.removeLastOrNull() }

    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() else onSalir() },
        entryProvider = entryProvider {
            entry<InicioP5> {
                PantallaInicio(
                    onLibros = { backStack.add(ListadoLibros) },
                    onAcercaDe = { backStack.add(AcercaDe) },
                    onSalir = onSalir,
                    onSeccion = irASeccion
                )
            }
            entry<ListadoLibros> {
                PantallaListado(
                    libros = librosDeEjemplo,
                    onLibro = { libro -> backStack.add(DetalleLibro(libro)) },
                    onVolver = volver,
                    onSeccion = irASeccion
                )
            }
            entry<DetalleLibro> { clave -> PantallaDetalle(clave.libro, onVolver = volver) }
            entry<AcercaDe> { PantallaAcercaDe(onVolver = volver, onSeccion = irASeccion) }
        }
    )
}
