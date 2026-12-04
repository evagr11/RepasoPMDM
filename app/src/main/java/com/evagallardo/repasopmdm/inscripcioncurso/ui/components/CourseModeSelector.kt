package com.evagallardo.repasopmdm.inscripcioncurso.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.R
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.AzulClaroBoton
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.AzulOscuro
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.AzulPrincipal
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.FondoOnline
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.FondoPresencial
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.MoradoOnline
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.TextoOscuro

@Composable
fun CourseModeSelector(
    presencial: Int,
    onPresencialPlus: () -> Unit,
    onPresencialMinus: () -> Unit,
    online: Int,
    onOnlinePlus: () -> Unit,
    onOnlineMinus: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        CourseModeCard(
            title = "Formación presencial",
            hours = presencial,
            icon = R.drawable.ic_personal_education,
            iconColor = AzulPrincipal,
            backgroundColor = FondoPresencial,
            onPlus = onPresencialPlus,
            onMinus = onPresencialMinus
        )
        CourseModeCard(
            title = "Formación online",
            hours = online,
            icon = R.drawable.ic_online_education,
            iconColor = MoradoOnline,
            backgroundColor = FondoOnline,
            onPlus = onOnlinePlus,
            onMinus = onOnlineMinus
        )
    }
}


@Composable
fun CourseModeCard(
    title: String,
    hours: Int,
    @DrawableRes icon: Int,
    iconColor: Color,
    backgroundColor: Color,
    onPlus: () -> Unit,
    onMinus: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(icon),
                contentDescription = title,
                colorFilter = ColorFilter.tint(iconColor),   // pinta el SVG del color de la modalidad
                modifier = Modifier.size(64.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(title, fontSize = 15.sp, color = TextoOscuro)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "$hours horas",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        modifier = Modifier.weight(1f)
                    )
                    CircleButton(text = "−", enabled = hours > 0, color = AzulClaroBoton, onClick = onMinus)
                    Spacer(Modifier.width(10.dp))
                    CircleButton(text = "+", enabled = true, color = AzulOscuro, onClick = onPlus)
                }
            }
        }
    }
}

@Composable
private fun CircleButton(text: String, enabled: Boolean, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = CircleShape,
        contentPadding = PaddingValues(0.dp),
        modifier = Modifier.size(40.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            contentColor = Color.White,
            disabledContainerColor = color.copy(alpha = 0.45f),
            disabledContentColor = Color.White
        )
    ) {
        Text(text, fontSize = 22.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
private fun CourseModeSelectorPreview() {
    CourseModeSelector(0, {}, {}, 3, {}, {}, Modifier.padding(16.dp))
}
