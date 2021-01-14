package com.talentamenjulang.ekrutes.data.repository

import com.talentamenjulang.ekrutes.data.model.Home
import com.talentamenjulang.ekrutes.data.model.Job
import com.talentamenjulang.ekrutes.data.model.Token
import com.talentamenjulang.ekrutes.utils.base.ApiDataResponse
import io.reactivex.Observable

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
interface EkrutesInterface {
    //Pref
    fun getToken(): String?
    fun setToken(token: String)

    fun postLoginTalent(email: String, password: String): Observable<ApiDataResponse<Token>>
    fun getHomeTalent(token: String): Observable<ApiDataResponse<Home>>
    fun getJobTalent(token: String): Observable<ApiDataResponse<Job>>
}