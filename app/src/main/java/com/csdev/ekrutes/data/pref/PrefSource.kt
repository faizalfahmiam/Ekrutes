package com.csdev.ekrutes.data.pref

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
class PrefSource {
    fun getToken() : String? = UserSession.keyToken
    fun setToken(token: String) {
        UserSession.keyToken = token
    }
    fun getName() : String? = UserSession.keyName
    fun setName(name: String) {
        UserSession.keyName = name
    }

    fun getIsCompany() : Boolean = UserSession.keyCompany
    fun setIsCompany(isCompany: Boolean) {
        UserSession.keyCompany = isCompany
    }

    fun getImgProfile() : String? = UserSession.keyImg
    fun setImgProfile(img: String) {
        UserSession.keyImg = img
    }

    fun getReminder() : String? = UserSession.keyReminder
    fun setReminder(reminder: String) {
        UserSession.keyReminder = reminder
    }

    fun getDate() : String? = UserSession.keyDate
    fun setDate(date: String) {
        UserSession.keyDate = date
    }
}