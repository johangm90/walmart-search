package com.gapsi.prueba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.gapsi.prueba.presentation.navigation.AppNavHost
import com.gapsi.prueba.presentation.theme.PruebaGapsiTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebaGapsiTheme {
                val navController = rememberNavController()
                AppNavHost(navController = navController)
            }
        }
    }
}
