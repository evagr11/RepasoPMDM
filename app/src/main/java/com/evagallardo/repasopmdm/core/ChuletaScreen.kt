package com.evagallardo.repasopmdm.core

import androidx.compose.runtime.Composable
import com.evagallardo.repasopmdm.comun.Codigo
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion

@Composable
fun ChuletaScreen(onVolver: () -> Unit = {}) {
    PantallaApunte("Chuleta rápida", onVolver) {
        Nota("En el examen (55') se evalúa la CONSTRUCCIÓN de la interfaz, no el diseño gráfico. " +
                "Se puede consultar apuntes, NO Internet. Entrega: el .kt con el composable principal + captura de la Preview.")

        Seccion("1. ¿Qué organizador uso?")
        Nota("Column → uno DEBAJO de otro\nRow → uno AL LADO de otro\nBox → uno ENCIMA de otro (superponer: etiqueta sobre imagen)\n" +
                "Column: verticalArrangement + horizontalAlignment\nRow: horizontalArrangement + verticalAlignment\nBox: contentAlignment (9 posiciones) o Modifier.align() en el hijo")

        Seccion("2. Etiqueta sobre imagen (Box)")
        Codigo("""
            Box {
                Image(
                    painter = painterResource(R.drawable.lago),
                    contentDescription = "Lago",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(250.dp, 180.dp)
                )
                Text(
                    "DESTINO DESTACADO",
                    color = Color.White,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                        .background(Color(0xCC000000))
                        .padding(6.dp)
                )
            }
        """)

        Seccion("3. Modifier (el ORDEN importa)")
        Codigo("""
            Modifier
                .fillMaxWidth()      // todo el ancho
                .height(80.dp)       // alto fijo
                .size(120.dp)        // ancho y alto
                .size(120.dp,170.dp) // ancho, alto
                .padding(16.dp)      // margen
                .background(Color.Blue)
                .clip(RoundedCornerShape(12.dp))
                .clickable { }
                .weight(1f)          // solo dentro de Row/Column
        """)
        Nota("background y luego padding → el color ocupa todo y el padding queda DENTRO.\n" +
                "padding y luego background → el padding queda FUERA (sin color).")

        Seccion("4. Texto y botón")
        Codigo("""
            Text("Hola", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Red)
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A1B9A))
            ) { Text("Comprar juego") }
            Spacer(Modifier.height(8.dp))
        """)

        Seccion("5. Estado")
        Codigo("""
            var texto by remember { mutableStateOf("") }          // sobrevive a recomposición
            var n by rememberSaveable { mutableStateOf(0) }       // + sobrevive a girar pantalla
            TextField(value = texto, onValueChange = { texto = it }, label = { Text("Nombre") })
        """)
        Nota("State hoisting: el estado SUBE al padre; el hijo recibe el valor y una lambda (onXxx) para avisar del cambio.")

        Seccion("6. Navigation 3 (receta)")
        Codigo("""
            // Routes.kt
            @Serializable data object Home : NavKey
            @Serializable data class Detalle(val id: Int) : NavKey

            // AppNavigation.kt
            val backStack = rememberNavBackStack(Home)
            NavDisplay(
                backStack = backStack,
                onBack = { backStack.removeLastOrNull() },
                entryProvider = entryProvider {
                    entry<Home> { HomeScreen(onIr = { backStack.add(Detalle(3)) }) }
                    entry<Detalle> { clave -> DetalleScreen(clave.id, onVolver = { backStack.removeLastOrNull() }) }
                }
            )
        """)
        Nota("Dependencias: navigation3-runtime, navigation3-ui, kotlinx-serialization-core + plugin kotlin-serialization. " +
                "Error típico de clase: escribir 'kotlinx-serialization-code' en vez de '-core'.")

        Seccion("7. Imagen en res/drawable")
        Nota("Nombre en minúsculas, sin espacios ni guiones (lago.jpg, videojuego.png). Se usa con painterResource(R.drawable.lago). " +
                "@Preview no funciona si el composable recibe parámetros sin valor por defecto.")
    }
}
