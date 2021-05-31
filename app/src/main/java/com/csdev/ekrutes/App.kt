package com.csdev.ekrutes

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate
import com.csdev.ekrutes.data.local.LocalDb
import com.csdev.ekrutes.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import timber.log.Timber

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
class App : Application() {

    lateinit var db: LocalDb

    override fun onCreate() {
        super.onCreate()
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        context = this
        singleton = this

        db = LocalDb.getInstance(this)

        Timber.plant(Timber.DebugTree())

        startKoin {
            androidContext(this@App)
            modules(appModule)
        }
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true)
    }

    companion object {
        @SuppressLint("StaticFieldLeak")
                /**
                 * The application [Context] made static.
                 * Do **NOT** use this as the context for a view,
                 * this is mostly used to simplify calling of resources
                 * (esp. String resources) outside activities.
                 */
        var context: Context? = null
            private set

        @SuppressLint("StaticFieldLeak")
        var singleton: App? = null
            private set

        val getInstance: App?
            get() = singleton

        val spUser: SharedPreferences
            get() = getInstance!!.getSharedPreferences("myUserPref", Context.MODE_PRIVATE)

        val spOnboarding: SharedPreferences
            get() = getInstance!!.getSharedPreferences("myOnboardingPref", Context.MODE_PRIVATE)
    }

}