package ru.nickolay.taskfirst

import android.app.Application

class MyApp: Application() {
    override fun onCreate() {
        super.onCreate()
        val times = System.currentTimeMillis()
        TimesCounter.initialize(times)
    }
}