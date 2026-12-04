package com.evagallardo.repasopmdm.modulo3_modifier

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.evagallardo.repasopmdm.R
import com.evagallardo.repasopmdm.comun.Codigo
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion

/*
 * MÓDULO 3. MODIFIER
 * Modifier está en TODOS los composables. Es un objeto con muchas propiedades
 * de estilo que se ENCADENAN. Cada llamada devuelve un Modifier nuevo, y el
 * ORDEN en que se encadenan cambia el resultado.
 */

// a) Pantalla de perfil sin Modifier: todo muy junto
@Composable
fun ProfileA() {
    Row {
        Column { Text("AristiDev"); Text("Developer") }
        Button(onClick = {}) { Text("Follow") }
    }
}

// b) padding en el Row (puede ser distinto en horizontal y vertical)
@Composable
fun ProfileB() {
    Row(modifier = Modifier.padding(horizontal = 22.dp, vertical = 12.dp)) {
        Column { Text("AristiDev"); Text("Developer") }
        Button(onClick = {}) { Text("Follow") }
    }
}

// c) background azul concatenado al padding + fillMaxWidth
@Composable
fun ProfileC() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 12.dp)
            .background(color = Color.Blue)
    ) {
        Column(Modifier.background(Color.Red)) { Text("AristiDev", color = Color.White); Text("Developer", color = Color.White) } // d) Modifier en Column
        Button(onClick = {}) { Text("Follow") }
    }
}

// f) Box para centrar + verticalAlignment + color azul claro y texto blanco
// g) Imagen de 75 dp · h) Arrangement.SpaceAround reparte el espacio sobrante
@Composable
fun ProfileFGH() {
    Box(
        modifier = Modifier.fillMaxWidth().height(200.dp),   // en clase: fillMaxSize()
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 40.dp)
                .background(color = Color(0xFF82BBEA)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Image(
                painter = painterResource(R.drawable.gomu),
                contentDescription = "User profile",
                modifier = Modifier.size(75.dp)
            )
            Column {
                Text("AristiDev", color = Color.White)
                Text("Developer", color = Color.White)
            }
            Button(onClick = {}) { Text("Follow") }
        }
    }
}

// i) Box clicable, padding vertical y contenido arriba (TopStart)
@Composable
fun ProfileI(onClick: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clickable { onClick() }     // aquí iría el código al pulsar sobre el Box
            .padding(vertical = 20.dp),
        contentAlignment = Alignment.TopStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp)
                .background(color = Color(0xFF82BBEA)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Image(
                painter = painterResource(R.drawable.gomu),
                contentDescription = "User profile",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(60.dp).clip(CircleShape)   // extra: imagen redonda
            )
            Column { Text("AristiDev", color = Color.White); Text("Developer", color = Color.White) }
            Button(onClick = {}) { Text("Follow") }
        }
    }
}

// j) ¡El orden del Modifier importa!
@Composable
fun OrdenPaddingBackground() {
    Text(
        "padding → background",
        modifier = Modifier.padding(16.dp).background(Color(0xFF82BBEA)),
        color = Color.White
    )
}

@Composable
fun OrdenBackgroundPadding() {
    Text(
        "background → padding",
        modifier = Modifier.background(Color(0xFF82BBEA)).padding(16.dp),
        color = Color.White
    )
}

@Preview(showBackground = true)
@Composable
fun Modulo3Preview() {
    Column { ProfileFGH(); OrdenPaddingBackground(); OrdenBackgroundPadding() }
}

@Composable
fun Modulo3Screen(onVolver: () -> Unit = {}) {
    var clics by remember { mutableIntStateOf(0) }
    PantallaApunte("Módulo 3 · Modifier", onVolver) {
        Seccion("a) Sin Modifier"); ProfileA()
        Seccion("b) padding(horizontal, vertical)"); ProfileB()
        Seccion("c-d) background + fillMaxWidth"); ProfileC()
        Nota("fillMaxSize() = todo el ancho y alto · fillMaxWidth() = todo el ancho · fillMaxHeight() = todo el alto")
        Seccion("f-g-h) Box centrado, imagen y SpaceAround"); ProfileFGH()
        Nota("Box(contentAlignment = Center) no hace nada si el Box no tiene tamaño: hay que darle fillMaxSize()/size().")
        Seccion("i) Box clicable"); ProfileI(onClick = { clics++ })
        Text("Has pulsado el Box $clics veces")
        Seccion("j) El orden del Modifier funciona"); OrdenPaddingBackground(); OrdenBackgroundPadding()
        Nota("Se aplican en orden, de fuera hacia dentro: background antes de padding pinta también la zona del padding.")
        Codigo("""
            Row(modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF82BBEA))   // color a todo el ancho
                .padding(horizontal = 22.dp, vertical = 40.dp), // padding al contenido
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround) { ... }
        """)
        Seccion("Otros Modifier útiles")
        Box(
            Modifier.size(120.dp, 60.dp).clip(RoundedCornerShape(16.dp)).background(Color(0xFF7E57C2)),
            contentAlignment = Alignment.Center
        ) { Text("clip + size", color = Color.White) }
    }
}
