package com.evagallardo.repasopmdm.modulo1_componentes

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.R
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion

/* ===================== MÓDULO 1. COMPONENTES BÁSICOS ===================== */

// Ejemplo 1. Text — color personalizado 0xAARRGGBB (FF = opacidad)
@Preview(showBackground = true)
@Composable
fun TextEjemplo1() {
    Text(
        text = "Hola, soy un Text",
        color = Color(0xFFE91E63),
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        fontStyle = FontStyle.Italic
    )
}

// @Preview NO funciona si el composable recibe parámetros SIN valor por defecto.
// Soluciones: a) otra función @Preview que lo llame  b) dar valor inicial al parámetro
@Composable
fun Saludo(nombre: String) {
    Text("Hola $nombre")
}

@Preview(showBackground = true)
@Composable
fun SaludoPreview() {        // solución a)
    Saludo("Eva")
}

// Ejemplo 2. Button: necesita onClick y content (dos lambdas).
// Como content es el ÚLTIMO parámetro, se puede escribir fuera de los paréntesis.
@Preview(showBackground = true)
@Composable
fun ButtonEjemplo2() {
    Button(onClick = { Log.i("Ejemplo2", "Has pulsado el botón") }) {
        Text("Púlsame")
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonDeshabilitado() {
    Button(onClick = {}, enabled = false) { Text("Deshabilitado") }
}

// Ejemplo 3. Image: painterResource(R.drawable.id) + contentDescription (accesibilidad)
@Preview(showBackground = true)
@Composable
fun ImageEjemplo3() {
    Image(
        painter = painterResource(R.drawable.gomu),
        contentDescription = "Imagen de Gomu",   // mejor un texto que null (usuarios con discapacidad)
        modifier = Modifier.size(120.dp)
    )
}

@Composable
fun Modulo1Screen(onVolver: () -> Unit = {}) {
    PantallaApunte("Módulo 1 · Componentes básicos", onVolver) {
        Seccion("Ejemplo 1 · Text")
        TextEjemplo1()
        Nota("Color(0xFFE91E63): FF = opacidad, E91E63 = RGB. fontSize en sp, tamaños en dp.")

        Seccion("@Preview con parámetros")
        SaludoPreview()

        Seccion("Ejemplo 2 · Button")
        ButtonEjemplo2()
        ButtonDeshabilitado()
        Nota("onClick ejecuta su lambda al pulsar. enabled = false lo deshabilita. " +
                "Mira el mensaje en Logcat filtrando por 'Ejemplo2'.")

        Seccion("Ejemplo 3 · Image")
        ImageEjemplo3()
        Nota("R es la clase que registra todos los recursos: R.drawable.gomu. " +
                "Si llamas a Text, Button e Image seguidos en setContent sin organizador, se SOLAPAN en la esquina (0,0). " +
                "Solución: Column, Row o Box (módulo 2).")
    }
}
