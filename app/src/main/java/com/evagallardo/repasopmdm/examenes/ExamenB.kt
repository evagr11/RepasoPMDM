package com.evagallardo.repasopmdm.examenes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.R
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion

/*
 * RA3 EXAMEN-B · Ficha de videojuego «Reino de Sombras» (55')
 *  1. Row principal que ocupa todo el ancho                    → [R1]
 *  2. Imagen a la izquierda de 120 × 170 dp                    → [R2]
 *  3. Box que superpone la etiqueta «NUEVO»                    → [R3]
 *  4. Column a la derecha: título, descripción, valoración, precio → [R4]
 *  5. Botón «Comprar juego» morado                             → [R5]
 *  6. Distintos tamaños, colores y grosores de texto           → [R6]
 *  7. ≥4 Modifier distintos                                    → [R7]
 */
@Composable
fun PantallaJuegoB() {
    Row(
        modifier = Modifier
            .fillMaxWidth()                                         // [R1][R7]
            .padding(16.dp)                                         // [R7]
            .background(Color(0xFF1E1B2E), RoundedCornerShape(16.dp))  // [R7]
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // [R2][R3] Box con la imagen y la etiqueta encima
        Box {
            Image(
                painter = painterResource(R.drawable.videojuego),
                contentDescription = "Portada de Reino de Sombras",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(width = 120.dp, height = 170.dp)          // [R2][R7]
                    .clip(RoundedCornerShape(10.dp))               // [R7]
            )
            Text(
                "NUEVO",
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(6.dp)
                    .background(Color(0xFFE53935), RoundedCornerShape(4.dp))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            )
        }

        // [R4] Column a la derecha que ocupa el resto del ancho (weight)
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text("Reino de Sombras", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)       // [R6]
            Text(
                "Aventura de acción en un mundo oscuro lleno de criaturas y misterios.",
                fontSize = 13.sp, color = Color(0xFFBDBDBD), fontStyle = FontStyle.Italic                      // [R6]
            )
            Text("★★★★☆  4,5", fontSize = 16.sp, color = Color(0xFFFFC107), fontWeight = FontWeight.SemiBold) // [R6]
            Text("29,99 €", fontSize = 20.sp, color = Color(0xFF69F0AE), fontWeight = FontWeight.ExtraBold)    // [R6]
            // [R5] botón morado
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B1FA2), contentColor = Color.White)
            ) { Text("Comprar juego") }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaJuegoBPreview() {
    PantallaJuegoB()
}

@Composable
fun ExamenBScreen(onVolver: () -> Unit = {}) {
    PantallaApunte("Examen B · Ficha de videojuego", onVolver) {
        PantallaJuegoB()
        Seccion("Criterios (10 puntos)")
        Nota("Row principal y distribución horizontal 2 · Box e Image 2 · Column y Text 2 · " +
                "Botón y colores 1,5 · Modificadores y espaciado 1,5 · Presentación y compilación 1")
        Nota("Truco: Modifier.weight(1f) en la Column hace que ocupe TODO el ancho que deja la imagen, así los textos largos no empujan fuera el botón. " +
                "Color del botón: ButtonDefaults.buttonColors(containerColor = …).")
    }
}
