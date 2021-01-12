package com.talentamenjulang.ekrutes.data.pref

import com.talentamenjulang.ekrutes.App

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
object UserSession {
    private const val KEY_TOKEN = "Pref.keyToken"

    var keyToken: String?
        get() = App.spUser.getString(KEY_TOKEN, "")
        set(token) = App.spUser.edit().putString(KEY_TOKEN, token).apply()

    fun clearSession() {
        App.spUser.edit().clear().apply()
    }
}