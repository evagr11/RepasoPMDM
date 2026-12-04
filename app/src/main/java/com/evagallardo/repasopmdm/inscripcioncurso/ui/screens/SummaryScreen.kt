package com.evagallardo.repasopmdm.inscripcioncurso.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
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
import com.evagallardo.repasopmdm.inscripcioncurso.ui.components.AppTopBar
import com.evagallardo.repasopmdm.inscripcioncurso.ui.components.RegistrationData
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.AzulPrincipal
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.CelesteOk
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.FondoOnline
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.FondoPresencial
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.InscripcionTheme
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.MoradoOnline

@Composable
fun SummaryScreen(
    name: String,
    presencial: Int,
    online: Int,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = { AppTopBar(title = "Resumen de inscripción", onBack = onBack) }   // con flecha atrás
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Check dentro de un círculo celeste: Box para superponer icono sobre fondo
            Box(
                modifier = Modifier.size(64.dp).background(CelesteOk, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_ok),
                    contentDescription = "Inscripción correcta",
                    colorFilter = ColorFilter.tint(Color(0xFF1C1C1C)),
                    modifier = Modifier.size(44.dp)
                )
            }
            Text("Resumen de inscripción", fontSize = 20.sp, fontWeight = FontWeight.Bold)

            RegistrationData(
                label = "Alumno:",
                value = name.ifBlank { "Sin nombre" },
                icon = R.drawable.ic_person,
                iconColor = AzulPrincipal,
                backgroundColor = FondoPresencial
            )

            Text(
                "Horas semanales",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            )
            RegistrationData(
                label = "Formación presencial",
                value = "$presencial horas",
                icon = R.drawable.ic_personal_education,
                iconColor = AzulPrincipal,
                backgroundColor = FondoPresencial
            )
            RegistrationData(
                label = "Formación online",
                value = "$online horas",
                icon = R.drawable.ic_online_education,
                iconColor = MoradoOnline,
                backgroundColor = FondoOnline
            )

            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = onBack,
                shape = RoundedCornerShape(50),
                border = BorderStroke(2.dp, AzulPrincipal),
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text("Volver a inscripción", color = AzulPrincipal, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun SummaryScreenPreview() {
    InscripcionTheme {
        SummaryScreen(name = "Ana García", presencial = 4, online = 6, onBack = {})
    }
}
