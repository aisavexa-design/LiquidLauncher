package com.liquidlauncher

import android.content.Context
import android.content.Intent
import android.os.Process

class CrashHandler(private val context: Context) : Thread.UncaughtExceptionHandler {
    
    override fun uncaughtException(thread: Thread, throwable: Throwable) {
        try {
            val stackTrace = throwable.stackTraceToString()
            val intent = Intent(context, CrashActivity::class.java).apply {
                putExtra("error_log", stackTrace)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            // Agar CrashActivity bhi fail ho jaye
        }
        Process.killProcess(Process.myPid())
        System.exit(1)
    }
}
