package com.evagallardo.repasopmdm.guias

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.R
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion

/* GUÍA 1 · Entrenamiento nivel inicial (gato/paisaje → aquí gomu/lago) */

// Ej 1. Dos textos centrados con 8 dp de separación
@Preview(showBackground = true)
@Composable
fun MiSaludo() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("¡Hola, mundo!", fontSize = 24.sp)
        Text("Estoy aprendiendo Compose")
    }
}

// Ej 2. Imagen 120x120 con texto debajo, centrados
@Preview(showBackground = true)
@Composable
fun MiAnimal() {
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Image(painter = painterResource(R.drawable.gomu), contentDescription = "Mi mascota", modifier = Modifier.size(120.dp))
        Text("Mi gato")
    }
}

// Ej 3. Texto + botón que escribe en consola (Logcat)
@Preview(showBackground = true)
@Composable
fun BotonSaludar() {
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Pulsa el botón")
        Button(onClick = { println("¡Hola!"); Log.i("Guia1", "¡Hola!") }) { Text("Saludar") }
    }
}

// Ej 4. Dos elementos en una fila, centrados
@Preview(showBackground = true)
@Composable
fun DosElementos() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
    ) {
        Text("Me gusta")
        Text("Favoritos")
    }
}

// Ej 5. Etiqueta «Nuevo» arriba a la izquierda sobre imagen 250x180
@Preview(showBackground = true)
@Composable
fun EtiquetaSobreImagen() {
    Box {
        Image(
            painter = painterResource(R.drawable.lago),
            contentDescription = "Paisaje",
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(250.dp, 180.dp)
        )
        Text(
            "Nuevo",
            color = Color.White,
            modifier = Modifier.align(Alignment.TopStart).padding(8.dp).background(Color.Red).padding(4.dp)
        )
    }
}

// Ej 6. Tarjeta de color: fondo azul claro, 16 dp relleno, esquinas 12 dp
@Preview(showBackground = true)
@Composable
fun TarjetaColor() {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))      // primero recortar…
            .background(Color(0xFFBBDEFB))        // …luego pintar
            .padding(16.dp)                       // y el relleno queda dentro
    ) {
        Text("Azul", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text("Mi color favorito")
    }
}

// Ej 7. Reto final: mi perfil (imagen 80 dp, nombre, texto, botón)
@Preview(showBackground = true)
@Composable
fun MiPerfil() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.gomu),
            contentDescription = "Foto de perfil",
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(80.dp).clip(CircleShape)
        )
        Text("Carlos", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("Alumno de programación", color = Color.Gray)
        Button(onClick = {}) { Text("Ver perfil") }
    }
}

@Composable
fun Guia1Screen(onVolver: () -> Unit = {}) {
    PantallaApunte("Guía 1 · Nivel inicial", onVolver) {
        Nota("Autoevaluación: ¿sé usar Text, Image y Button? ¿Column y Row? ¿superponer con Box? ¿cambiar tamaños, colores y espacios? " +
                "Intenta cada ejercicio antes de mirar el código.")
        Seccion("Ej. 1 · Mi primer saludo"); MiSaludo()
        Seccion("Ej. 2 · Mi animal favorito"); MiAnimal()
        Seccion("Ej. 3 · Un botón para saludar"); BotonSaludar()
        Seccion("Ej. 4 · Dos elementos en una fila"); DosElementos()
        Seccion("Ej. 5 · Etiqueta sobre una imagen"); EtiquetaSobreImagen()
        Seccion("Ej. 6 · Mi tarjeta de color"); TarjetaColor()
        Seccion("Ej. 7 · Reto final: mi perfil"); MiPerfil()
    }
}
