package com.swimming.pool.utils

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class PreferenceManager(context: Context) {
    private var mPrefs: PreferenceManager? = null
    private val masterKeyAlias: String = MasterKey.DEFAULT_MASTER_KEY_ALIAS
    private val masterKey: MasterKey =
        MasterKey.Builder(context, masterKeyAlias).setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

    private val prefs = EncryptedSharedPreferences.create(
        context, "Ramakunwar",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    /* private var masterKey = MasterKey.Builder(context, MasterKey.DEFAULT_MASTER_KEY_ALIAS)
         .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
         .build()

     private var prefs = EncryptedSharedPreferences.create(
         context,
         "PromotrEncryptedPreferences",
         masterKey,
         EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
         EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
     )
 */

    private val editor = prefs.edit()

    fun getInstance(context: Context): PreferenceManager {
        if (mPrefs == null) {
            synchronized(PreferenceManager::class.java) {
                if (mPrefs == null) mPrefs = PreferenceManager(context)
            }
        }
        return mPrefs!!
    }

    // region "Getters & Setters"
    var isFirstTime: Boolean
        get() = prefs.getBoolean(IS_FIRST_TIME, true)
        set(isFirstTime) {
            editor.putBoolean(IS_FIRST_TIME, isFirstTime)
            editor.apply()
        }

    var bearerToken: String
        get() = prefs.getString(BEARER_USER_TOKEN, "") ?: ""
        set(userToken) {
            editor.putString(BEARER_USER_TOKEN, userToken)
            editor.apply()
        }

    var graphToken: String
        get() = prefs.getString(GRAPH_TOKEN, "") ?: ""
        set(graphToken) {
            editor.putString(GRAPH_TOKEN, graphToken)
            editor.apply()
        }

    var isNotification: Boolean
        get() = prefs.getBoolean(IS_NOTIFICATION, true)
        set(isNotification) {
            editor.putBoolean(IS_NOTIFICATION, isNotification)
            editor.apply()
        }

    var companyIds: String
        get() = prefs.getString(COMPANY_ID, "") ?: ""
        set(companyId) {
            editor.putString(COMPANY_ID, companyId)
            editor.apply()
        }

    var userId: String
        get() = prefs.getString(USER_ID, "") ?: ""
        set(userIds) {
            editor.putString(USER_ID, userIds)
            editor.apply()
        }

    var userType: String
        get() = prefs.getString(USER_TYPE, "") ?: ""
        set(userTypes) {
            editor.putString(USER_TYPE, userTypes)
            editor.apply()
        }

    companion object {
        // region "Tags"
        private const val IS_FIRST_TIME = "isFirstTime"
        private const val BEARER_USER_TOKEN = "BEARER_USER_TOKEN"
        private const val GRAPH_TOKEN = "GRAPH_TOKEN"
        private const val IS_NOTIFICATION = "IS_NOTIFICATION"
        private const val COMPANY_ID = "COMPANY_ID"
        private const val USER_ID = "USER_ID"
        private const val USER_TYPE = "USER_TYPE"
    }
}