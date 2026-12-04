package com.evagallardo.repasopmdm.modulo4_estado

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.comun.Codigo
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion

/* ===================== MÓDULO 4. TEXTFIELD, ESTADO Y LISTAS ===================== */

// 6. TextField SIN estado → no se escribe nada (cada recomposición vuelve a "")
@Composable
fun TextFieldSinEstado() {
    TextField(value = "", onValueChange = {}, label = { Text("Sin estado: no escribe") })
}

// TextField CON estado mutable recordable
@Preview(showBackground = true)
@Composable
fun TextFieldEjemplo1() {
    var texto by remember { mutableStateOf("") }
    Column {
        TextField(
            value = texto,
            onValueChange = { texto = it },          // it = lo que ha escrito el usuario
            label = { Text("Escribe tu nombre") }    // etiqueta descriptiva
        )
        Text("Has escrito: $texto")
    }
}

// 8. Estado: remember vs rememberSaveable (sobrevive a girar la pantalla)
@Preview(showBackground = true)
@Composable
fun EstadoEjemplo3() {
    var conRemember by remember { mutableIntStateOf(0) }
    var conSaveable by rememberSaveable { mutableIntStateOf(0) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { conRemember++ }) { Text("remember: $conRemember") }
        Button(onClick = { conSaveable++ }) { Text("rememberSaveable: $conSaveable") }
        Text("Gira el móvil: el primero vuelve a 0, el segundo no.", fontSize = 12.sp)
    }
}

// 9. STATE HOISTING: el estado se "eleva" al padre.
// El hijo NO guarda estado: recibe el valor y una lambda para avisar.
@Composable
fun CounterReusable(counter: Int, onIncrement: () -> Unit) {
    Box(Modifier.padding(8.dp).background(Color.LightGray).padding(12.dp)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Pulsaciones: $counter", color = Color.Black)
            Button(onClick = { onIncrement() }) { Text("Sumar") }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StateHoistingEjemplo4() {
    var counter1 by rememberSaveable { mutableIntStateOf(0) }
    var counter2 by rememberSaveable { mutableIntStateOf(0) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        CounterReusable(counter = counter1, onIncrement = { counter1++ })
        CounterReusable(counter = counter2, onIncrement = { counter2++ })
        Text("Total: ${counter1 + counter2}")   // el padre conoce ambos valores
    }
}

// 10. Ejercicio 2: TextField con state hoisting
@Composable
fun CampoNombre(nombre: String, onNombreChange: (String) -> Unit) {
    OutlinedTextField(value = nombre, onValueChange = onNombreChange, label = { Text("Nombre") })
}

@Preview(showBackground = true)
@Composable
fun Ejercicio2TextFieldStateHoisting() {
    var nombre by rememberSaveable { mutableStateOf("") }
    Column {
        CampoNombre(nombre = nombre, onNombreChange = { nombre = it })
        Text(if (nombre.isBlank()) "Escribe algo…" else "¡Hola, $nombre!")
        Button(onClick = { Log.i("Ejercicio2", nombre); nombre = "" }, enabled = nombre.isNotBlank()) {
            Text("Borrar")
        }
    }
}

// 7. LazyColumn: lista optimizada (solo compone los elementos visibles)
@Preview(showBackground = true)
@Composable
fun ListaLazyColumn() {
    val frutas = listOf("Manzana", "Pera", "Plátano", "Naranja", "Kiwi", "Fresa", "Melón", "Sandía", "Uva", "Mango")
    LazyColumn(Modifier.fillMaxWidth().height(220.dp).background(Color(0xFF263238))) {
        item {                                  // un elemento suelto (cabecera)
            Box(
                Modifier.fillMaxWidth().height(40.dp).background(Color.Cyan),
                contentAlignment = Alignment.Center
            ) { Text("Frutas") }
        }
        items(frutas) { fruta ->                // un elemento por cada dato de la lista
            Text(fruta, color = Color.Yellow, fontSize = 20.sp, modifier = Modifier.padding(8.dp))
        }
    }
}

@Composable
fun Modulo4Screen(onVolver: () -> Unit = {}) {
    PantallaApunte("Módulo 4 · TextField y estado", onVolver) {
        Seccion("6. TextField sin estado"); TextFieldSinEstado()
        Nota("Cada vez que cambia un estado, Compose RECOMPONE (vuelve a ejecutar) la función. " +
                "Si la variable no está en remember, se reinicia a \"\" en cada recomposición.")
        Seccion("TextField con estado"); TextFieldEjemplo1()
        Codigo("""var texto by remember { mutableStateOf("") }""")
        Seccion("8. remember vs rememberSaveable"); EstadoEjemplo3()
        Seccion("9. State hoisting"); StateHoistingEjemplo4()
        Nota("State hoisting = subir el estado al composable padre. El hijo recibe (valor, onCambio). " +
                "Ventajas: hijo reutilizable, una sola fuente de verdad, más fácil de probar.")
        Seccion("10. Ejercicio 2 · TextField + hoisting"); Ejercicio2TextFieldStateHoisting()
        Seccion("7. LazyColumn"); ListaLazyColumn()
        Nota("Column pinta TODO aunque no se vea; LazyColumn solo lo visible → para listas largas. " +
                "item { } = un elemento · items(lista) { } = uno por cada dato. (LazyRow igual en horizontal.)")
    }
}
