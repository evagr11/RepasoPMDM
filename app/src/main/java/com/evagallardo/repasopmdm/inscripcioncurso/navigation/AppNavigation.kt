package com.evagallardo.repasopmdm.inscripcioncurso.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.evagallardo.repasopmdm.inscripcioncurso.ui.screens.RegistrationScreen
import com.evagallardo.repasopmdm.inscripcioncurso.ui.screens.SummaryScreen
import com.evagallardo.repasopmdm.inscripcioncurso.ui.theme.InscripcionTheme

@Composable
fun AppNavigation(onSalir: () -> Unit = {}) {
    var name by rememberSaveable { mutableStateOf("") }
    var presencial by rememberSaveable { mutableIntStateOf(0) }
    var online by rememberSaveable { mutableIntStateOf(0) }

    val backStack = rememberNavBackStack(Registration)

    InscripcionTheme {
    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() else onSalir() },
        entryProvider = entryProvider {
            entry<Registration> {
                RegistrationScreen(
                    name = name,
                    onNameChange = { name = it },
                    presencial = presencial,
                    onPresencialPlus = { presencial++ },
                    onPresencialMinus = { if (presencial > 0) presencial-- },
                    online = online,
                    onOnlinePlus = { online++ },
                    onOnlineMinus = { if (online > 0) online-- },
                    onShowSummary = { backStack.add(Summary) }
                )
            }
            entry<Summary> {
                SummaryScreen(
                    name = name,
                    presencial = presencial,
                    online = online,
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
    }
}
