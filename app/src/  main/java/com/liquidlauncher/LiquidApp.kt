package com.liquidlauncher

import android.app.Application
import android.content.Intent
import android.os.Process
import android.util.Log

class LiquidApp : Application() {
    override fun onCreate() {
        super.onCreate()
        
        val defaultHandler = Thread.getDefaultUncaughtExceptionHandler()
        
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            // 1. Error ko log mein print karo
            Log.e("LIQUID_CRASH", "App Crashed!", throwable)
            
            // 2. Error ko phone ki internal storage mein save karo
            try {
                val errorText = throwable.stackTraceToString()
                val file = java.io.File(filesDir, "last_crash.txt")
                file.writeText(errorText)
            } catch (e: Exception) {
                // ignore
            }
            
            // 3. System ko bolo ki crash handle ho gaya
            defaultHandler?.uncaughtException(thread, throwable)
        }
    }
}
