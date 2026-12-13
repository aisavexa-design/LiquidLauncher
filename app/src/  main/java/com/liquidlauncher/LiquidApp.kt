package com.liquidlauncher

import android.app.Application

class LiquidApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Yahan hum crash handler set kar rahe hain
        Thread.setDefaultUncaughtExceptionHandler(CrashHandler(this))
    }
}
