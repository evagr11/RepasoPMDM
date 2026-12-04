package com.evagallardo.repasopmdm.examenes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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

/*
 * RA3 EXAMEN-A · Pantalla de detalle de un destino turístico (55')
 * Requisitos → dónde se cumplen:
 *  1. Box + Image 250x180 dp con etiqueta «DESTINO DESTACADO» superpuesta  → [R1]
 *  2. Column + Text: nombre, descripción y localización                     → [R2]
 *  3. Row con dos elementos informativos (Ubicación / Favorito) con símbolo → [R3]
 *  4. Button «Más información» (sin navegación)                             → [R4]
 *  5. ≥4 Modifier distintos: fillMaxWidth, padding, size, background, height, clip, weight → [R5]
 */
@Composable
fun PantallaDestino() {
    Column(
        modifier = Modifier
            .fillMaxWidth()                                      // [R5]
            .background(Color(0xFFF5F7FA))                       // [R5]
            .padding(16.dp),                                     // [R5]
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // [R1] Box: la imagen abajo y la etiqueta ENCIMA
        Box {
            Image(
                painter = painterResource(R.drawable.lago),
                contentDescription = "Lagos de Covadonga",
                contentScale = ContentScale.Crop,                // recorta para rellenar 250x180 sin deformar
                modifier = Modifier
                    .size(width = 250.dp, height = 180.dp)       // [R5]
                    .clip(RoundedCornerShape(12.dp))
            )
            Text(
                text = "DESTINO DESTACADO",
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.BottomEnd)                  // posición dentro del Box
                    .padding(8.dp)
                    .background(Color(0xFFD32F2F), RoundedCornerShape(4.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }

        // [R2] Column con textos de distinto tamaño/color/grosor
        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Lagos de Covadonga", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("Asturias · Naturaleza y montaña", fontSize = 13.sp, color = Color.Gray)
            Spacer(Modifier.height(6.dp))
            Text(
                "Descubre un paisaje único de lagos, montañas y senderos en pleno Parque Nacional de los Picos de Europa.",
                fontSize = 15.sp
            )
        }

        // [R3] Row con dos elementos informativos que se reparten el ancho (weight)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ElementoInfo("📍", "Ubicación", Modifier.weight(1f))
            ElementoInfo("♡", "Favorito", Modifier.weight(1f))
        }

        // [R4] Button
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0))
        ) {
            Text("MÁS INFORMACIÓN", fontWeight = FontWeight.Bold)
        }
    }
}

/** Elemento reutilizable de la fila: símbolo arriba, texto abajo, fondo gris. */
@Composable
fun ElementoInfo(simbolo: String, texto: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(Color(0xFFE0E0E0), RoundedCornerShape(8.dp))
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(simbolo, fontSize = 18.sp)
        Text(texto, fontSize = 13.sp)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaDestinoPreview() {
    PantallaDestino()
}

@Composable
fun ExamenAScreen(onVolver: () -> Unit = {}) {
    PantallaApunte("Examen A · Destino turístico", onVolver) {
        PantallaDestino()
        Seccion("Criterios (10 puntos)")
        Nota("Box + etiqueta superpuesta 1,5 · Image y dimensiones 1,5 · Column y Row 2 · Text y Button 1,5 · " +
                "Modifier (tamaños, márgenes, colores) 2 · Compila, orden y presentación 1,5")
        Nota("Claves: la etiqueta va DESPUÉS de la Image dentro del Box (lo último se dibuja encima) y se coloca con Modifier.align(). " +
                "ContentScale.Crop evita que la foto se deforme al forzar 250×180.")
    }
}
