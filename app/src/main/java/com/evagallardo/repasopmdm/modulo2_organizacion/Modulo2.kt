package com.evagallardo.repasopmdm.modulo2_organizacion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion

/* ===================== MÓDULO 2. ORGANIZACIÓN: Column, Row, Box ===================== */

// Ejemplo 4. Column: elementos uno debajo de otro
@Preview(showBackground = true)
@Composable
fun ColumnEjemplo4() {
    Column(
        modifier = Modifier.fillMaxWidth().background(Color(0xFFE3F2FD)),
        verticalArrangement = Arrangement.spacedBy(8.dp),          // eje principal (vertical)
        horizontalAlignment = Alignment.CenterHorizontally          // eje cruzado (horizontal)
    ) {
        Text("Uno")
        Text("Dos")
        Button(onClick = {}) { Text("Tres") }
    }
}

// Ejemplo 5. Row: elementos uno al lado de otro
@Preview(showBackground = true)
@Composable
fun RowEjemplo5() {
    Row(
        modifier = Modifier.fillMaxWidth().background(Color(0xFFFCE4EC)),
        horizontalArrangement = Arrangement.SpaceBetween,           // eje principal (horizontal)
        verticalAlignment = Alignment.CenterVertically              // eje cruzado (vertical)
    ) {
        Text("Izquierda")
        Text("Centro")
        Button(onClick = {}) { Text("Derecha") }
    }
}

// Ejemplo 6. Composición de Row y Column
@Preview(showBackground = true)
@Composable
fun RowColumnEjemplo6() {
    Column {
        Row { Text("Fila 1 - A  "); Text("Fila 1 - B") }
        Row { Text("Fila 2 - A  "); Text("Fila 2 - B") }
        Row {
            Column { Text("Col A1"); Text("Col A2") }
            Column(Modifier.padding(start = 16.dp)) { Text("Col B1"); Text("Col B2") }
        }
    }
}

// Ejemplo 7.1 Box sin tamaño: se ajusta a sus hijos y los SUPERPONE
@Preview(showBackground = true)
@Composable
fun BoxEjemplo7_1() {
    Box(Modifier.background(Color.Yellow)) {
        Text("Texto largo de debajo")
        Text("ENCIMA")
    }
}

// Ejemplo 7.2 Box con tamaño (Modifier.size) y contentAlignment (9 posiciones)
@Composable
fun BoxEjemplo7_2(alineacion: Alignment, nombre: String) {
    Box(
        modifier = Modifier.size(100.dp).background(Color(0xFF80CBC4)),
        contentAlignment = alineacion
    ) {
        Text(nombre)
    }
}

// Las 9 posiciones con Modifier.align() dentro de un solo Box
@Preview(showBackground = true)
@Composable
fun BoxNuevePosiciones() {
    Box(Modifier.fillMaxWidth().height(200.dp).background(Color(0xFFB2DFDB))) {
        Text("TopStart", Modifier.align(Alignment.TopStart))
        Text("TopCenter", Modifier.align(Alignment.TopCenter))
        Text("TopEnd", Modifier.align(Alignment.TopEnd))
        Text("CenterStart", Modifier.align(Alignment.CenterStart))
        Text("Center", Modifier.align(Alignment.Center))
        Text("CenterEnd", Modifier.align(Alignment.CenterEnd))
        Text("BottomStart", Modifier.align(Alignment.BottomStart))
        Text("BottomCenter", Modifier.align(Alignment.BottomCenter))
        Text("BottomEnd", Modifier.align(Alignment.BottomEnd))
    }
}

// Ejemplo 7.4 Box con Column y alinear su contenido
@Preview(showBackground = true)
@Composable
fun BoxColumnEjemplo7_4() {
    Box(
        modifier = Modifier.fillMaxWidth().height(160.dp).background(Color(0xFFFFF59D)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Columna")
            Text("centrada en el Box")
        }
    }
}

// Ejemplo 7.5 Box con Row
@Preview(showBackground = true)
@Composable
fun BoxRowEjemplo7_5() {
    Box(
        modifier = Modifier.fillMaxWidth().height(80.dp).background(Color(0xFFFFCCBC)),
        contentAlignment = Alignment.BottomEnd
    ) {
        Row { Text("Fila "); Text("abajo a la derecha") }
    }
}

// 4. EJEMPLO BÁSICO con weight: reparte el espacio en partes
@Preview(showBackground = true)
@Composable
fun WeightEjemplo() {
    Column(Modifier.fillMaxWidth().height(300.dp)) {
        Box(Modifier.fillMaxWidth().weight(2f).background(Color.Red), contentAlignment = Alignment.Center) { Text("weight 2f (2/4)") }
        Box(Modifier.fillMaxWidth().weight(1f).background(Color.Green), contentAlignment = Alignment.Center) { Text("weight 1f (1/4)") }
        Box(Modifier.fillMaxWidth().weight(1f).background(Color.Cyan), contentAlignment = Alignment.Center) { Text("weight 1f (1/4)") }
    }
}

// 5. EJERCICIO 1 de clase: 3 franjas; la del medio dividida en 2 con un Row
@Preview(showBackground = true)
@Composable
fun Ejercicio1() {
    Column(Modifier.fillMaxWidth().height(400.dp)) {
        Box(
            Modifier.fillMaxWidth().weight(1f).background(Color.Cyan),
            contentAlignment = Alignment.Center              // Paso 2: texto centrado
        ) { Text("Ejemplo 1") }

        Row(Modifier.fillMaxWidth().weight(1f)) {           // Paso 4: Row con dos Box
            Box(
                Modifier.weight(1f).fillMaxHeight().background(Color.Red),   // fillMaxHeight: todo el alto que deja el padre
                contentAlignment = Alignment.Center
            ) { Text("Ejemplo 2") }
            Box(
                Modifier.weight(1f).fillMaxHeight().background(Color.Green),
                contentAlignment = Alignment.Center
            ) { Text("Ejemplo 3") }
        }

        Box(
            Modifier.fillMaxWidth().weight(1f).background(Color.Magenta),
            contentAlignment = Alignment.BottomCenter        // Paso 3: texto abajo
        ) { Text("Ejemplo 4") }
    }
}

@Composable
fun Modulo2Screen(onVolver: () -> Unit = {}) {
    PantallaApunte("Módulo 2 · Organización", onVolver) {
        Nota("Problema: sin organizador los composables se solapan arriba a la izquierda. " +
                "Column = vertical · Row = horizontal · Box = capas (superponer).")
        Seccion("Ejemplo 4 · Column"); ColumnEjemplo4()
        Seccion("Ejemplo 5 · Row"); RowEjemplo5()
        Nota("Arrangement (eje principal): Start, End, Center, SpaceBetween, SpaceAround, SpaceEvenly, spacedBy(8.dp)\n" +
                "Alignment (eje cruzado): Column → Start/CenterHorizontally/End · Row → Top/CenterVertically/Bottom")
        Seccion("Ejemplo 6 · Row + Column"); RowColumnEjemplo6()
        Seccion("Ejemplo 7.1 · Box sin tamaño"); BoxEjemplo7_1()
        Seccion("Ejemplo 7.2 · Box con size y contentAlignment")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            BoxEjemplo7_2(Alignment.TopStart, "TopStart")
            BoxEjemplo7_2(Alignment.Center, "Center")
            BoxEjemplo7_2(Alignment.BottomEnd, "BottomEnd")
        }
        Seccion("Las 9 posiciones del Box"); BoxNuevePosiciones()
        Seccion("Ejemplo 7.4 · Box + Column"); BoxColumnEjemplo7_4()
        Seccion("Ejemplo 7.5 · Box + Row"); BoxRowEjemplo7_5()
        Seccion("Ejemplo básico · weight"); WeightEjemplo()
        Nota("weight reparte el espacio SOBRANTE en proporción: 2f+1f+1f = 4 partes. " +
                "Un Box vacío sin tamaño mide 0 y no se ve. weight solo existe dentro de Row/Column.")
        Seccion("Ejercicio 1 de clase"); Ejercicio1()
        Nota("En un Row los hijos necesitan fillMaxHeight() para ocupar todo el alto que les deja el padre; " +
                "por eso el Row lleva su propio Modifier con weight(1f).")
    }
}
