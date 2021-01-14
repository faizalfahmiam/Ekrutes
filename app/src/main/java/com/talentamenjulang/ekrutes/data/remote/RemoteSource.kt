package com.talentamenjulang.ekrutes.data.remote

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
class RemoteSource(private val remote: RemoteInterface) {
    fun postLoginTalent(
        email: String,
        password: String
    ) = remote.postLoginTalent(email, password)

    fun getHomeTalent( token: String) = remote.getHomeTalent(token)
    fun getJobTalent( token: String) = remote.getJobTalent(token)
}