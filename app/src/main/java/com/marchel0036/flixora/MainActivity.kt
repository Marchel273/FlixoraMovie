package com.marchel0036.flixora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.marchel0036.flixora.ui.screen.MainScreen
import com.marchel0036.flixora.ui.theme.FlixoraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            FlixoraTheme {
                MainScreen()
            }
        }
    }
}