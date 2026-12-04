package com.evagallardo.repasopmdm.cuaderno

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion

/*
 * CUADERNO DE PRÁCTICAS 1 · Jetpack Compose y Navigation 3
 * En el cuaderno se elige la práctica cambiando "val practicaActual = N" en MainActivity.
 * Aquí se abre desde este menú: cada práctica tiene su propio paquete con
 * AppNavigation.kt + Screens.kt (+ Asignatura.kt / Libro.kt).
 */
@Composable
fun CuadernoScreen(onPractica: (Int) -> Unit = {}, onVolver: () -> Unit = {}) {
    PantallaApunte("Cuaderno de prácticas 1", onVolver) {
        Nota("Intenta resolver cada práctica sin mirar el código. Para salir de una práctica: botón atrás desde su primera pantalla o la ✕ de arriba.")
        Seccion("Prácticas")
        val practicas = listOf(
            "1 · Navegación entre dos pantallas",
            "2 · Menú, listado y detalle",
            "3 · Envío de información entre pantallas",
            "4 · Navegación inferior (NavigationBar)",
            "5 · Miniaplicación: Mi biblioteca"
        )
        practicas.forEachIndexed { i, titulo ->
            Button(onClick = { onPractica(i + 1) }, modifier = Modifier.fillMaxWidth()) { Text(titulo) }
        }
        Seccion("Qué demuestra cada una")
        Nota("P1 y P2: destinos sencillos (data object).\nP3 y P5: destinos con datos serializables (data class con parámetros).\n" +
                "P4: la barra inferior cambia de sección con ESTADO de Compose (rememberSaveable + when), no con NavDisplay.")
        Nota("Entrega del cuaderno: código Kotlin, captura de cada pantalla y breve explicación de la navegación.")
    }
}
