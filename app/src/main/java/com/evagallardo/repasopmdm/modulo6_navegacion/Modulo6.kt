package com.evagallardo.repasopmdm.modulo6_navegacion

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.evagallardo.repasopmdm.comun.Codigo
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion
import kotlinx.serialization.Serializable

/* ===================== MÓDULO 6. NAVEGACIÓN CON NAVIGATION 3 ===================== */

// Rutas de la mini demo
@Serializable data object DemoHome : NavKey
@Serializable data class DemoDetalle(val color: String) : NavKey

/** Mini app de 2 pantallas con paso de datos, dibujada dentro de un marco. */
@Composable
fun MiniNavegacion() {
    val backStack = rememberNavBackStack(DemoHome)
    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<DemoHome> {
                Column(
                    Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Pantalla HOME · pila: ${backStack.size}", fontWeight = FontWeight.Bold)
                    Button(onClick = { backStack.add(DemoDetalle("Rojo")) }) { Text("Ir a detalle (Rojo)") }
                    Button(onClick = { backStack.add(DemoDetalle("Azul")) }) { Text("Ir a detalle (Azul)") }
                }
            }
            entry<DemoDetalle> { clave ->
                Column(
                    Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("DETALLE · color recibido: ${clave.color}", fontWeight = FontWeight.Bold,
                        color = if (clave.color == "Rojo") Color.Red else Color.Blue)
                    Text("pila: ${backStack.size}")
                    OutlinedButton(onClick = { backStack.removeLastOrNull() }) { Text("Volver") }
                }
            }
        }
    )
}

@Composable
fun Modulo6Screen(onVolver: () -> Unit = {}) {
    PantallaApunte("Módulo 6 · Navigation 3", onVolver) {
        Nota("Navegar = ir de una pantalla a otra (p. ej. al pulsar un botón). Navigation 3 separa la GESTIÓN de la pila (backStack) " +
                "de la REPRESENTACIÓN (NavDisplay). ¡Toda esta app está navegada así!")

        Seccion("Prueba la navegación aquí")
        Box(Modifier.fillMaxWidth().height(220.dp).border(2.dp, Color.Gray)) { MiniNavegacion() }

        Seccion("Paso 1 · libs.versions.toml")
        Codigo("""
            [versions]
            navigation3 = "1.1.5"
            kotlinxSerialization = "1.9.0"
            [libraries]
            androidx-navigation3-runtime = { module = "androidx.navigation3:navigation3-runtime", version.ref = "navigation3" }
            androidx-navigation3-ui = { module = "androidx.navigation3:navigation3-ui", version.ref = "navigation3" }
            kotlinx-serialization-core = { module = "org.jetbrains.kotlinx:kotlinx-serialization-core-jvm" }
            [plugins]
            kotlin-serialization = { id = "org.jetbrains.kotlin.plugin.serialization", version.ref = "kotlin" }
        """)
        Nota("Librerías = nuevas funcionalidades para la app (navigation3). Plugins = nuevas capacidades para Gradle (serialización). " +
                "Tras editar → Sync Now. Rayas amarillas = hay actualizaciones; mejor no actualizar todo de golpe.")

        Seccion("Paso 2 · build.gradle.kts (módulo app)")
        Codigo("""
            plugins {
                alias(libs.plugins.kotlin.serialization)
            }
            dependencies {
                implementation(libs.androidx.navigation3.runtime)
                implementation(libs.androidx.navigation3.ui)
                implementation(libs.kotlinx.serialization.core)
            }
        """)

        Seccion("Paso 3 · core/Routes.kt")
        Codigo("""
            @Serializable data object Menu : NavKey               // sin parámetros
            @Serializable data object IMC : NavKey
            @Serializable data class IMCResult(val result: Float) : NavKey  // con parámetros
        """)

        Seccion("Paso 4 · core/AppNavigation.kt")
        Codigo("""
            @Composable
            fun AppNavigation() {
                val backStack = rememberNavBackStack(Menu)    // Menu = primera pantalla
                NavDisplay(backStack, entryProvider = entryProvider {
                    entry<Menu> {
                        MenuScreen(onIMCSelected = { backStack.add(IMC) })
                    }
                    entry<IMC> {
                        IMCScreen(onResultSelected = { r -> backStack.add(IMCResult(r)) })
                    }
                    entry<IMCResult> { data ->
                        IMCResultScreen(data.result,
                            onBackSelected = { backStack.removeLastOrNull() })
                    }
                })
            }
        """)
        Nota("Error si pones NavDisplay(backStack) solo: falta entryProvider, que dice qué pantalla corresponde a cada clave de la pila.")

        Seccion("Paso 5 · Botones que navegan (callbacks)")
        Nota("1º la pantalla RECIBE la lambda: fun MenuScreen(onIMCSelected: () -> Unit)\n" +
                "2º la LLAMA en el onClick: Button(onClick = { onIMCSelected() })\n" +
                "3º AppNavigation se la PASA: MenuScreen(onIMCSelected = { backStack.add(IMC) })\n" +
                "El botón atrás del sistema funciona solo (quita la última clave de la pila).")

        Seccion("Navigation 2 vs Navigation 3", )
        Text("NavHost + NavHostController (navigate / popBackStack) vs NavDisplay + backStack (add / removeLastOrNull). " +
                "Lo tienes con código en el menú → Codelabs → NavHostController vs NavDisplay.", fontSize = 14.sp)
    }
}
