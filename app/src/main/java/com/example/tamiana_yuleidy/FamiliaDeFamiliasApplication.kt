package com.example.tamiana_yuleidy

import android.app.Application
import com.example.tamiana_yuleidy.di.AppContainer
import com.example.tamiana_yuleidy.di.DefaultAppContainer

/** Se ejecuta al abrir la app y prepara todo lo que las pantallas van a usar. */
class FamiliaDeFamiliasApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
