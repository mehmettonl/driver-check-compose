package com.example.driver.compose

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("driver-check-compose", "engine ready=$ok ($message)") }
    }
}
