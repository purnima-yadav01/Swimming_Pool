package com.swimming.pool.application

import android.app.Application
import android.content.res.Configuration
import com.swimming.pool.utils.PreferenceManager
import dagger.hilt.android.HiltAndroidApp
import java.io.File

@HiltAndroidApp
class SwimmingPool : Application() {
    companion object {
        lateinit var encryptedPrefs: PreferenceManager
        lateinit var instance: SwimmingPool
    }

    override fun onCreate() {
        super.onCreate()
        val dexOutputDir: File = codeCacheDir
        dexOutputDir.setReadOnly()
        encryptedPrefs = PreferenceManager(applicationContext).getInstance(applicationContext)
        instance = this

        //FirebaseApp.initializeApp(this)
    }

    fun isDarkThemeOn(): Boolean {
        return resources.configuration.uiMode and
                Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
    }
}