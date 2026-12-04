package com.evagallardo.repasopmdm.codelabs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.comun.Nota
import com.evagallardo.repasopmdm.comun.PantallaApunte
import com.evagallardo.repasopmdm.comun.Seccion
import java.text.NumberFormat
import kotlin.math.ceil

/*
 * CODELAB (Unidad 2 · "Cómo interactuar con la UI y el estado") → app Tip Time
 * - TextField con teclado numérico
 * - Estado elevado (state hoisting) a la pantalla
 * - Switch para redondear
 * - Lógica separada en una función normal (calculateTip) → fácil de probar
 */
@Composable
fun EditNumberField(label: String, value: String, onValueChange: (String) -> Unit, imeAction: ImeAction, modifier: Modifier = Modifier) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = imeAction),
        modifier = modifier
    )
}

@Composable
fun RoundTheTipRow(roundUp: Boolean, onRoundUpChanged: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
        Text("¿Redondear la propina?")
        Switch(checked = roundUp, onCheckedChange = onRoundUpChanged)
    }
}

fun calculateTip(amount: Double, tipPercent: Double = 15.0, roundUp: Boolean): String {
    var tip = tipPercent / 100 * amount
    if (roundUp) tip = ceil(tip)
    return NumberFormat.getCurrencyInstance().format(tip)
}

@Preview(showBackground = true)
@Composable
fun TipTimeLayout() {
    var amountInput by remember { mutableStateOf("") }
    var tipInput by remember { mutableStateOf("") }
    var roundUp by remember { mutableStateOf(false) }

    // toDoubleOrNull(): si no es un número devuelve null → ?: 0.0
    val amount = amountInput.replace(',', '.').toDoubleOrNull() ?: 0.0
    val tipPercent = tipInput.replace(',', '.').toDoubleOrNull() ?: 0.0
    val tip = calculateTip(amount, tipPercent, roundUp)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calcular propina", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        EditNumberField("Importe de la factura", amountInput, { amountInput = it }, ImeAction.Next, Modifier.fillMaxWidth())
        EditNumberField("Propina (%)", tipInput, { tipInput = it }, ImeAction.Done, Modifier.fillMaxWidth())
        RoundTheTipRow(roundUp = roundUp, onRoundUpChanged = { roundUp = it })
        Text("Propina: $tip", style = MaterialTheme.typography.displaySmall)
    }
}

@Composable
fun PropinaScreen(onVolver: () -> Unit = {}) {
    PantallaApunte("Codelab · Estado (propinas)", onVolver) {
        TipTimeLayout()
        Seccion("Qué se practica")
        Nota("1) Composición: cada vez que cambia un estado (amountInput, tipInput, roundUp) Compose RECOMPONE y recalcula la propina.\n" +
                "2) State hoisting: EditNumberField y RoundTheTipRow no guardan estado; reciben value + onValueChange.\n" +
                "3) KeyboardOptions: teclado numérico e ImeAction (Next / Done).\n" +
                "4) La lógica (calculateTip) va fuera del composable.")
    }
}
