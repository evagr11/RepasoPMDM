package com.evagallardo.repasopmdm.guias

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.R
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion

/* GUÍA 2 · Tarjetas (las imágenes avatar/auriculares/reloj… se sustituyen por gomu/lago/videojuego) */

// Ej 1. Tarjeta de presentación
@Preview(showBackground = true)
@Composable
fun TarjetaPresentacion() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.gomu),
            contentDescription = "Foto de Ana",
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(100.dp).clip(CircleShape)
        )
        Text("Ana López", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Estudiante de Android", fontSize = 16.sp)
        Button(onClick = {}) { Text("Ver perfil") }
    }
}

// Ej 2. Ficha de producto: precio y botón en un Row con SpaceBetween
@Preview(showBackground = true)
@Composable
fun FichaProducto() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF2F2F2))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.videojuego),
            contentDescription = "Auriculares Pro",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().height(160.dp).clip(RoundedCornerShape(12.dp))
        )
        Text("Auriculares Pro", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text("Sonido de alta calidad", color = Color.DarkGray)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("49,99 €", color = Color(0xFF2E7D32), fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Button(onClick = {}) { Text("Comprar") }
        }
    }
}

// Ej 3. Tarjeta de noticia con borde gris de 1 dp
@Preview(showBackground = true)
@Composable
fun TarjetaNoticia() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color.Gray),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Image(
            painter = painterResource(R.drawable.lago),
            contentDescription = "Naturaleza",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().height(150.dp)
        )
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Column {
                Text("Descubre la naturaleza", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("Cinco lugares que merece la pena visitar este verano", color = Color.DarkGray)
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Button(onClick = {}) { Text("Leer más") }
            }
        }
    }
}

// Ej 4. Oferta especial con Box: etiqueta -25 %, precio tachado
@Preview(showBackground = true)
@Composable
fun OfertaEspecial() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
    ) {
        Box {
            Image(
                painter = painterResource(R.drawable.gomu),
                contentDescription = "Smartwatch",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(200.dp)
            )
            Text(
                "-25 %",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(8.dp)
                    .background(Color.Red, RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
        Column(Modifier.padding(12.dp)) {
            Text("Smartwatch Active", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("80 €", color = Color.Gray, textDecoration = TextDecoration.LineThrough)
                Text("60 €", color = Color.Red, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// Ej 5. Pantalla de bienvenida
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaBienvenida() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box {
            Image(
                painter = painterResource(R.drawable.gomu),
                contentDescription = "Estudiante aprendiendo",
                modifier = Modifier.size(180.dp)
            )
            Text(
                "¡Nuevo!",
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .background(Color(0xFFFF6F00), RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
        Text("¡Hola, estudiante!", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text("Aprende algo nuevo cada día", color = Color.Gray)
        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
        ) { Text("Comenzar") }
        TextButton(onClick = {}) { Text("Ver mis cursos") }
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Mi progreso", fontWeight = FontWeight.Bold)
                Text("Continúa aprendiendo y completa tus cursos")
                // Reto adicional: Row con icono y texto
                Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("📚 ", fontSize = 20.sp)
                    Text("3 cursos en marcha")
                }
            }
        }
    }
}

@Composable
fun Guia2Screen(onVolver: () -> Unit = {}) {
    PantallaApunte("Guía 2 · Tarjetas", onVolver) {
        Nota("En la tarea evaluable te pedirán algo parecido con otros textos/imágenes. Lo importante: saber JUSTIFICAR por qué usas cada organizador y cada Modifier.")
        Seccion("Ej. 1 · Tarjeta de presentación"); TarjetaPresentacion()
        Seccion("Ej. 2 · Ficha de producto"); FichaProducto()
        Seccion("Ej. 3 · Tarjeta de noticia"); TarjetaNoticia()
        Seccion("Ej. 4 · Oferta especial con Box"); OfertaEspecial()
        Seccion("Ej. 5 · Pantalla de bienvenida"); PantallaBienvenida()
        Nota("Imágenes en app/src/main/res/drawable con nombre en minúsculas y sin espacios. Recursos gratis: Unsplash, Pexels, OpenMoji.")
    }
}
