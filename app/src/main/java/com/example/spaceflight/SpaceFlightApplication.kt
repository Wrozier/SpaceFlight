package com.example.spaceflight

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import com.example.spaceflight.di.appModule  // ← import your combined module

class SpaceFlightApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@SpaceFlightApplication)
            modules(appModule)
        }
    }
}