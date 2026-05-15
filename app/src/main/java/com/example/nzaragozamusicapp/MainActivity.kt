package com.example.nzaragozamusicapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.nzaragozamusicapp.navigation.AppNavigation
import com.example.nzaragozamusicapp.ui.theme.NZaragozaMusicAppTheme

/**
 * Main entry point of the NZaragozaMusicApp.
 * Sets up edge-to-edge display, applies the dark music theme,
 * and delegates to the navigation graph.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NZaragozaMusicAppTheme {
                AppNavigation()
            }
        }
    }
}