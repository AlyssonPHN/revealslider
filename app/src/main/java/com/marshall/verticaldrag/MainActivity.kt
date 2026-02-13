package com.marshall.verticaldrag

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.marshall.verticaldrag.ui.screens.RevealSliderScreen
import com.marshall.verticaldrag.ui.theme.VerticalDragTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VerticalDragTheme {
                RevealSliderScreen()
            }
        }
    }
}
