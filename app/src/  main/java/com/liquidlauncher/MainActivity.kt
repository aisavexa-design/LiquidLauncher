package com.liquidlauncher

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import com.liquidlauncher.data.repository.AppRepository
import com.liquidlauncher.ui.screens.home.HomeScreen
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent

class MainActivity : ComponentActivity() {

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface MainActivityEntryPoint {
        fun getAppRepository(): AppRepository
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        
        // Hilt se repository nikalne ka safe tarika
        val entryPoint = EntryPointAccessors.fromApplication(
            applicationContext,
            MainActivityEntryPoint::class.java
        )
        val appRepository = entryPoint.getAppRepository()

        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                HomeScreen(repository = appRepository)
            }
        }
    }
}
