package com.csdev.ekrutes.data.pref

import com.csdev.ekrutes.App

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
object UserSession {
    private const val KEY_TOKEN = "Pref.keyToken"
    private const val KEY_NAME = "Pref.keyName"
    private const val KEY_COMPANY = "Pref.keyCompany"
    private const val KEY_IMG = "Pref.keyImg"
    private const val KEY_REMINDER = "Pref.keyReminder"
    private const val KEY_DATE = "Pref.keyDate"

    var keyToken: String?
        get() = App.spUser.getString(KEY_TOKEN, "")
        set(token) = App.spUser.edit().putString(KEY_TOKEN, token).apply()

    var keyName: String?
        get() = App.spUser.getString(KEY_NAME, "")
        set(name) = App.spUser.edit().putString(KEY_NAME, name).apply()

    var keyCompany: Boolean
        get() = App.spUser.getBoolean(KEY_COMPANY, false)
        set(isCompany) = App.spUser.edit().putBoolean(KEY_COMPANY, isCompany).apply()

    var keyImg: String?
        get() = App.spUser.getString(KEY_IMG, "")
        set(img) = App.spUser.edit().putString(KEY_IMG, img).apply()

    var keyReminder: String?
        get() = App.spUser.getString(KEY_REMINDER, "")
        set(img) = App.spUser.edit().putString(KEY_REMINDER, img).apply()

    var keyDate: String?
        get() = App.spUser.getString(KEY_DATE, "")
        set(date) = App.spUser.edit().putString(KEY_DATE, date).apply()

    fun clearSession() {
        App.spUser.edit().clear().apply()
    }
}