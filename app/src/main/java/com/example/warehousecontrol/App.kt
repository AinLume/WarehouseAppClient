package com.example.warehousecontrol

import android.app.Application
import com.example.warehousecontrol.di.appModule
import com.example.warehousecontrol.di.useCaseModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(appModule, useCaseModule)
        }
    }
}