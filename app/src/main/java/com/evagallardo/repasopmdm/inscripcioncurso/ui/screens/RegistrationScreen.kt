package com.evagallardo.repasopmdm.inscripcioncurso.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evagallardo.repasopmdm.R
import com.evagallardo.repasopmdm.inscripcioncurso.ui.components.AppTopBar
import com.evagallardo.repasopmdm.inscripcioncurso.ui.components.CourseModeSelector
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.AzulPrincipal
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.InscripcionTheme

@Composable
fun RegistrationScreen(
    name: String,
    onNameChange: (String) -> Unit,
    presencial: Int,
    onPresencialPlus: () -> Unit,
    onPresencialMinus: () -> Unit,
    online: Int,
    onOnlinePlus: () -> Unit,
    onOnlineMinus: () -> Unit,
    onShowSummary: () -> Unit
) {
    Scaffold(
        topBar = { AppTopBar(title = "Inscripción al curso") }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.ic_person),
                contentDescription = "Alumno",
                colorFilter = ColorFilter.tint(AzulPrincipal),
                modifier = Modifier.size(56.dp)
            )
            Text("Nombre del alumno", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = name,
                onValueChange = onNameChange,
                placeholder = { Text("Introduce tu nombre") },
                singleLine = true,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(20.dp))

            CourseModeSelector(
                presencial = presencial,
                onPresencialPlus = onPresencialPlus,
                onPresencialMinus = onPresencialMinus,
                online = online,
                onOnlinePlus = onOnlinePlus,
                onOnlineMinus = onOnlineMinus
            )
            Spacer(Modifier.height(24.dp))

            Button(
                onClick = onShowSummary,
                shape = RoundedCornerShape(50),
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text("Ver resumen", fontSize = 17.sp)
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun RegistrationScreenPreview() {
    InscripcionTheme {
        RegistrationScreen("", {}, 0, {}, {}, 0, {}, {}, {})
    }
}

