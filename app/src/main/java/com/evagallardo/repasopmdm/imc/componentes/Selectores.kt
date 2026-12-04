package com.evagallardo.repasopmdm.imc.componentes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.ui.theme.colorBackgroundComponent
import com.evagallardo.repasopmdm.ui.theme.colorBackgroundComponentSelected

/* ---------- 7.1 GenderSelector: dos tarjetas en un Row, cada una con weight(1f) ---------- */
@Preview
@Composable
fun GenderSelector(isMaleSelected: Boolean = true, onGenderSelected: (Boolean) -> Unit = {}) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        GenderCard(Modifier.weight(1f), "Hombre", "♂", isSelected = isMaleSelected) { onGenderSelected(true) }
        // ¡Ojo! se NIEGA: si isMaleSelected es true, Mujer NO está seleccionada
        GenderCard(Modifier.weight(1f), "Mujer", "♀", isSelected = !isMaleSelected) { onGenderSelected(false) }
    }
}

@Composable
fun GenderCard(modifier: Modifier, gender: String, simbolo: String, isSelected: Boolean, onClick: () -> Unit) {
    val colorContenedor = if (isSelected) colorBackgroundComponentSelected else colorBackgroundComponent
    Card(
        // Card clicable: al pulsar llama a onClick, que cambia el estado en el abuelo IMCScreen
        modifier = modifier.height(140.dp).clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = colorContenedor, contentColor = Color.White)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(simbolo, fontSize = 56.sp, fontWeight = FontWeight.ExtraBold)
            Text(gender, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

/* ---------- 7.2 HeightSelector: Slider con rango 120..220 ---------- */
@Composable
fun HeightSelector(height: Float, onHeightChange: (Float) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).height(160.dp),
        colors = CardDefaults.cardColors(containerColor = colorBackgroundComponent)
    ) {
        Column(
            Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Altura", fontSize = 18.sp, color = Color.White)
            Text("${height.toInt()} cm", fontSize = 40.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Slider(value = height, onValueChange = { onHeightChange(it) }, valueRange = 120f..220f)
        }
    }
}

@Preview
@Composable
fun HeightSelectorPreview() {
    HeightSelector(height = 160f, onHeightChange = {})
}

/* ---------- 7.3 CounterSelector: dos CounterCard reutilizables (peso y edad) ---------- */
@Composable
fun CounterSelector(
    age: Int, onPlusAgeSelected: () -> Unit, onMinusAgeSelected: () -> Unit,
    weight: Int, onPlusWeightSelected: () -> Unit, onMinusWeightSelected: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        CounterCard(Modifier.weight(1f), "Peso", weight, onPlusWeightSelected, onMinusWeightSelected)
        CounterCard(Modifier.weight(1f), "Edad", age, onPlusAgeSelected, onMinusAgeSelected)
    }
}

@Preview
@Composable
fun CounterCard(
    modifier: Modifier = Modifier, title: String = "Peso", value: Int = 60,
    onPlus: () -> Unit = {}, onMinus: () -> Unit = {}
) {
    Card(modifier.height(170.dp), colors = CardDefaults.cardColors(containerColor = colorBackgroundComponent)) {
        Column(
            Modifier.fillMaxSize().padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(value.toString(), fontSize = 40.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = { onMinus() }, modifier = Modifier.size(42.dp), contentPadding = PaddingValues(0.dp)) { Text("-") }
                Button(onClick = { onPlus() }, modifier = Modifier.size(42.dp), contentPadding = PaddingValues(0.dp)) { Text("+") }
            }
        }
    }
}
