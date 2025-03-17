package com.example.locker.audit

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("locker-open-log", "engine ready=$ok ($message)") }
    }
}
