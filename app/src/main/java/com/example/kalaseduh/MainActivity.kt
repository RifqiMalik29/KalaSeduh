package com.example.kalaseduh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.kalaseduh.navigation.AppNavGraph
import com.example.kalaseduh.ui.theme.KalaSeduhTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KalaSeduhTheme {
                AppNavGraph()
            }
        }
    }
}