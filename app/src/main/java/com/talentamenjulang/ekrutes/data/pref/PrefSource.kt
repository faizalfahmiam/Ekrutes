package com.talentamenjulang.ekrutes.data.pref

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
}