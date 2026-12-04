package com.evagallardo.repasopmdm.core

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.evagallardo.repasopmdm.codelabs.NavHostControllerDemo
import com.evagallardo.repasopmdm.codelabs.PropinaScreen
import com.evagallardo.repasopmdm.cuaderno.CuadernoScreen
import com.evagallardo.repasopmdm.examenes.ExamenAScreen
import com.evagallardo.repasopmdm.examenes.ExamenBScreen
import com.evagallardo.repasopmdm.guias.Guia1Screen
import com.evagallardo.repasopmdm.guias.Guia2Screen
import com.evagallardo.repasopmdm.imc.IMCResultScreen
import com.evagallardo.repasopmdm.imc.IMCScreen
import com.evagallardo.repasopmdm.modulo1_componentes.Modulo1Screen
import com.evagallardo.repasopmdm.modulo2_organizacion.Modulo2Screen
import com.evagallardo.repasopmdm.modulo3_modifier.Modulo3Screen
import com.evagallardo.repasopmdm.modulo4_estado.Modulo4Screen
import com.evagallardo.repasopmdm.modulo5_scaffold.Modulo5Screen
import com.evagallardo.repasopmdm.modulo6_navegacion.Modulo6Screen
import com.evagallardo.repasopmdm.ut4_settings.Modulo8Screen
import com.evagallardo.repasopmdm.ut4_settings.SettingsScreen

/*
 * NAVIGATION 3 – los 3 conceptos clave:
 *  1) NavKey        → la clave/ruta de cada pantalla (Routes.kt)
 *  2) NavBackStack  → la pila de pantallas visitadas: rememberNavBackStack(Menu)
 *                     (Menu es la primera pantalla que se ve)
 *  3) NavDisplay    → muestra la pantalla que está ARRIBA de la pila.
 *                     entryProvider dice qué composable pinta cada clave.
 *
 *  Navegar  → backStack.add(Clave)
 *  Volver   → backStack.removeLastOrNull()
 *  Datos    → backStack.add(IMCResult(23.5f)) y en entry<IMCResult> { clave -> clave.result }
 */
@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(Menu)
    val volver: () -> Unit = { backStack.removeLastOrNull() }

    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Menu> {
                MenuScreen(onOpcion = { clave -> backStack.add(clave) })
            }
            entry<Chuleta> { ChuletaScreen(onVolver = volver) }
            entry<M1Componentes> { Modulo1Screen(onVolver = volver) }
            entry<M2Organizacion> { Modulo2Screen(onVolver = volver) }
            entry<M3Modifier> { Modulo3Screen(onVolver = volver) }
            entry<M4Estado> { Modulo4Screen(onVolver = volver) }
            entry<M5Scaffold> { Modulo5Screen(onVolver = volver) }
            entry<M6Navegacion> { Modulo6Screen(onVolver = volver) }

            // IMC App: IMCScreen envía el resultado a IMCResultScreen
            entry<IMC> {
                IMCScreen(
                    onResultSelected = { resultado -> backStack.add(IMCResult(resultado)) },
                    onBackSelected = volver
                )
            }
            entry<IMCResult> { clave ->
                IMCResultScreen(result = clave.result, onBackSelected = volver)
            }

            entry<ExamenA> { ExamenAScreen(onVolver = volver) }
            entry<ExamenB> { ExamenBScreen(onVolver = volver) }
            entry<Guia1> { Guia1Screen(onVolver = volver) }
            entry<Guia2> { Guia2Screen(onVolver = volver) }

            entry<Cuaderno> {
                CuadernoScreen(
                    onPractica = { n -> backStack.add(Practica(n)) },
                    onVolver = volver
                )
            }
            entry<Practica> { clave ->
                when (clave.numero) {
                    1 -> com.evagallardo.repasopmdm.cuaderno.practica1.AppNavigation(onSalir = volver)
                    2 -> com.evagallardo.repasopmdm.cuaderno.practica2.AppNavigation(onSalir = volver)
                    3 -> com.evagallardo.repasopmdm.cuaderno.practica3.AppNavigation(onSalir = volver)
                    4 -> com.evagallardo.repasopmdm.cuaderno.practica4.AppNavigation(onSalir = volver)
                    else -> com.evagallardo.repasopmdm.cuaderno.practica5.AppNavigation(onSalir = volver)
                }
            }

            // UT4 · SettingsApp: apuntes del módulo 8 y la app con DataStore
            entry<M8DataStore> {
                Modulo8Screen(onVolver = volver, onAbrirSettings = { backStack.add(SettingsApp) })
            }
            entry<SettingsApp> { SettingsScreen(onBackSelected = volver) }

            entry<CodelabPropina> { PropinaScreen(onVolver = volver) }
            entry<NavHostDemo> { NavHostControllerDemo(onSalir = volver) }

            // Examen tipo de la profesora: app completa en la carpeta inscripcioncurso/
            entry<ExamenInscripcion> {
                com.evagallardo.repasopmdm.inscripcioncurso.navigation.AppNavigation(onSalir = volver)
            }
        }
    )
}
