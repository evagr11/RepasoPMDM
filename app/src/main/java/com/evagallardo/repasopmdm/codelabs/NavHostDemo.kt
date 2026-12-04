package com.evagallardo.repasopmdm.codelabs

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.evagallardo.repasopmdm.comun.Codigo
import com.evagallardo.repasopmdm.comun.Nota

/*
 * TAREA 3 (codelab "Cómo navegar entre pantallas"): misma navegación con
 * NAVIGATION 2 → NavHost + NavHostController
 *   navegar:  navController.navigate("detalle/Rojo")
 *   volver:   navController.popBackStack()
 * Compárala con Navigation 3 (módulo 6): backStack.add(...) / backStack.removeLastOrNull()
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavHostControllerDemo(onSalir: () -> Unit = {}) {
    val navController = rememberNavController()   // el CONTROLADOR guarda la pila internamente

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("NavHostController (Navigation 2)") },
                navigationIcon = { TextButton(onClick = onSalir) { Text("←", fontSize = 24.sp) } }
            )
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "inicio",                 // las rutas son Strings
            modifier = Modifier.padding(padding)
        ) {
            composable("inicio") {
                BackHandler { onSalir() }                // atrás en la primera pantalla → salir de la demo
                Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Pantalla INICIO", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Button(onClick = { navController.navigate("detalle/Rojo") }) { Text("navigate(\"detalle/Rojo\")") }
                    Button(onClick = { navController.navigate("detalle/Azul") }) { Text("navigate(\"detalle/Azul\")") }
                    Codigo("""
                        // Navigation 2
                        val navController = rememberNavController()
                        NavHost(navController, startDestination = "inicio") {
                            composable("inicio") { ... }
                            composable("detalle/{color}") { entry ->
                                val color = entry.arguments?.getString("color")
                            }
                        }
                        navController.navigate("detalle/Rojo")
                        navController.popBackStack()

                        // Navigation 3 (lo que usamos en clase)
                        val backStack = rememberNavBackStack(Inicio)
                        NavDisplay(backStack, entryProvider = entryProvider {
                            entry<Inicio> { ... }
                            entry<Detalle> { clave -> clave.color }
                        })
                        backStack.add(Detalle("Rojo"))
                        backStack.removeLastOrNull()
                    """)
                    Nota("Diferencia clave: en Navigation 3 la pila es una lista que gestionas TÚ y NavDisplay solo la muestra " +
                            "(separa estado de navegación y representación). En Navigation 2 el NavHostController la administra internamente.")
                }
            }
            composable("detalle/{color}") { entrada ->
                val color = entrada.arguments?.getString("color") ?: "?"
                Column(
                    Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("DETALLE · argumento recibido: $color", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    OutlinedButton(onClick = { navController.popBackStack() }) { Text("popBackStack()") }
                }
            }
        }
    }
}
