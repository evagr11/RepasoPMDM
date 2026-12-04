package com.evagallardo.repasopmdm.imc

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.ui.theme.colorAppBackground
import com.evagallardo.repasopmdm.ui.theme.colorBackgroundComponent
import com.evagallardo.repasopmdm.ui.theme.colorPrimaryButton
import java.util.Locale

/* Pantalla de resultado: RECIBE el dato enviado por la navegación (IMCResult.result) */
@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun IMCResultScreen(result: Float = 22.5f, onBackSelected: () -> Unit = {}) {
    val color = getBmiColor(result)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tu resultado") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorAppBackground,
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = colorAppBackground
    ) { paddingValues ->
        Column(Modifier.fillMaxSize().padding(paddingValues).padding(16.dp)) {
            Card(
                modifier = Modifier.fillMaxWidth().weight(1f),
                colors = CardDefaults.cardColors(containerColor = colorBackgroundComponent)
            ) {
                Column(
                    Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.SpaceEvenly,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(getBmiCategory(result), color = color, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
                    // String.format para mostrar 1 decimal (mejora del módulo 7.4)
                    Text(String.format(Locale.getDefault(), "%.1f", result), color = Color.White, fontSize = 74.sp, fontWeight = FontWeight.Bold)
                    Text(getBmiDescription(result), color = Color.White, fontSize = 20.sp, textAlign = TextAlign.Center)
                }
            }
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = { onBackSelected() },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = colorPrimaryButton)
            ) { Text("Recalcular", fontSize = 20.sp, fontWeight = FontWeight.Bold) }
        }
    }
}

// "when" sin argumento: como un if-else if encadenado
fun getBmiCategory(bmi: Float): String = when {
    bmi < 18.5f -> "Bajo peso"
    bmi < 25f -> "Normal"
    bmi < 30f -> "Sobrepeso"
    else -> "Obesidad"
}

fun getBmiDescription(bmi: Float): String = when {
    bmi < 18.5f -> "Estás por debajo del peso recomendado"
    bmi < 25f -> "Tu peso es el recomendado"
    bmi < 30f -> "Tu peso excede lo recomendado"
    else -> "Conviene consultar con un profesional"
}

fun getBmiColor(bmi: Float): Color = when {
    bmi < 18.5f -> Color(0xFF0D47A1)
    bmi < 25f -> Color(0xFF1B5E20)
    bmi < 30f -> Color(0xFF6A1B9A)
    else -> Color(0xFFB71C1C)
}
