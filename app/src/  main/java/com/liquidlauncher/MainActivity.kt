package com.liquidlauncher

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import com.liquidlauncher.data.repository.AppRepository
import com.liquidlauncher.ui.screens.home.HomeScreen
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        
        // Pichli baar ka crash check karo aur Toast mein dikhao
        val crashFile = File(filesDir, "last_crash.txt")
        if (crashFile.exists()) {
            val errorMsg = crashFile.readText()
            // Sirf pehli 3 lines dikhao taaki toast bada na ho
            val shortError = errorMsg.lines().take(3).joinToString("\n")
            Toast.makeText(this, shortError, Toast.LENGTH_LONG).show()
            
            // Error dikhane ke baad file delete kar do
            crashFile.delete()
        }

        val appRepository = AppRepository(applicationContext)

        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                HomeScreen(repository = appRepository)
            }
        }
    }
}
