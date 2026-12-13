package com.liquidlauncher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import com.liquidlauncher.data.repository.AppRepository
import com.liquidlauncher.ui.screens.home.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        
        // Direct repository banao, koi Hilt nahi
        val appRepository = AppRepository(applicationContext)

        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                HomeScreen(repository = appRepository)
            }
        }
    }
}
