package com.murilo.antesdeir

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.murilo.antesdeir.navigation.AppNavigation
import com.murilo.antesdeir.ui.theme.AntesDeIrTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            AntesDeIrTheme {
                AppNavigation()
            }
        }
    }
}