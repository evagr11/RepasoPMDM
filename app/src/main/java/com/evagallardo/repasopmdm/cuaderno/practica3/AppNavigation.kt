package com.evagallardo.repasopmdm.cuaderno.practica3

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable data object ListadoP3 : NavKey

// El destino de detalle LLEVA los datos de la asignatura elegida
@Serializable data class DetalleP3(val nombre: String, val horas: Int, val profesor: String) : NavKey

@Composable
fun AppNavigation(onSalir: () -> Unit = {}) {
    val backStack = rememberNavBackStack(ListadoP3)
    val asignaturas = listOf(
        Asignatura("Programación", 8, "Ana", "Lógica y Kotlin desde cero"),
        Asignatura("Bases de datos", 6, "Luis", "Modelo E/R y SQL"),
        Asignatura("Sistemas informáticos", 5, "Marta", "Hardware, SO y redes")
    )
    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() else onSalir() },
        entryProvider = entryProvider {
            entry<ListadoP3> {
                PantallaListado(asignaturas, onSalir = onSalir) { asignatura ->
                    backStack.add(DetalleP3(asignatura.nombre, asignatura.horas, asignatura.profesor))
                }
            }
            entry<DetalleP3> { clave ->       // clave = el DetalleP3 con los datos
                PantallaDetalle(clave.nombre, clave.horas, clave.profesor) { backStack.removeLastOrNull() }
            }
        }
    )
}
