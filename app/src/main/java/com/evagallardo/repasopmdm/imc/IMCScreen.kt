package com.evagallardo.repasopmdm.imc

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.imc.componentes.CounterSelector
import com.evagallardo.repasopmdm.imc.componentes.GenderSelector
import com.evagallardo.repasopmdm.imc.componentes.HeightSelector
import com.evagallardo.repasopmdm.ui.theme.colorAppBackground
import com.evagallardo.repasopmdm.ui.theme.colorPrimaryButton

/*
 * MÓDULO 7. IMC APP
 * IMCScreen es el "abuelo" que guarda TODO el estado (state hoisting):
 *   isMaleSelected, height, age, weight
 * Los hijos (GenderSelector, HeightSelector, CounterSelector) solo pintan
 * y avisan con lambdas. Al pulsar Calcular se navega a IMCResultScreen
 * enviándole el resultado: backStack.add(IMCResult(resultado)).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun IMCScreen(
    onResultSelected: (Float) -> Unit = {},
    onBackSelected: () -> Unit = {}
) {
    var isMaleSelected by rememberSaveable { mutableStateOf(true) }
    var height by rememberSaveable { mutableFloatStateOf(160f) }
    var age by rememberSaveable { mutableIntStateOf(18) }
    var weight by rememberSaveable { mutableIntStateOf(60) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("IMC Calculadora") },
                navigationIcon = { TextButton(onClick = onBackSelected) { Text("←", fontSize = 24.sp, color = Color.White) } },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorAppBackground,
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = colorAppBackground
    ) { paddingValues ->
        Column(Modifier.fillMaxSize().padding(paddingValues)) {
            GenderSelector(isMaleSelected = isMaleSelected, onGenderSelected = { isMaleSelected = it })
            HeightSelector(height = height, onHeightChange = { height = it })
            CounterSelector(
                age = age,
                onPlusAgeSelected = { if (age < 120) age++ },
                onMinusAgeSelected = { if (age > 1) age-- },          // mejora: sin valores negativos
                weight = weight,
                onPlusWeightSelected = { if (weight < 300) weight++ },
                onMinusWeightSelected = { if (weight > 1) weight-- }
            )
            Spacer(Modifier.weight(1f))                                 // empuja el botón abajo
            Button(
                onClick = { onResultSelected(calculateBMI(weight, height)) },
                modifier = Modifier.fillMaxWidth().padding(16.dp).height(56.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = colorPrimaryButton)
            ) {
                Text("Calcular", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

/** IMC = peso (kg) / altura (m)² */
fun calculateBMI(weight: Int, height: Float): Float {
    val heightMetres = height / 100
    return weight / (heightMetres * heightMetres)
}
