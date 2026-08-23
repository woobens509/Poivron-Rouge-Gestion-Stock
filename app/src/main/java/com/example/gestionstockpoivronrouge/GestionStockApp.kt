package com.example.gestionstockpoivronrouge

import android.app.Application

class GestionStockApp : Application() {

    lateinit var database: AppDatabase
        private set

    override fun onCreate() {
        super.onCreate()
        database = AppDatabase.getInstance(this)
        AppData.init(database)
    }
}
