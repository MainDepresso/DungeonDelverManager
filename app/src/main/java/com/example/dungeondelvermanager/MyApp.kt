package com.example.dungeondelvermanager

import android.app.Application
import android.content.Context

class MyApp : Application() {



    companion object {
        lateinit var appContext: Context
        var appStarted = false
    }

    override fun onCreate() {
        super.onCreate()
        appContext = applicationContext
    }

}