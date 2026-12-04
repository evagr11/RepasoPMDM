package com.evagallardo.repasopmdm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.evagallardo.repasopmdm.core.AppNavigation
import com.evagallardo.repasopmdm.ui.theme.RepasoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RepasoTheme {
                AppNavigation()
            }
        }
    }
}
