package com.talentamenjulang.ekrutes.data.repository

import com.talentamenjulang.ekrutes.data.local.LocalSource
import com.talentamenjulang.ekrutes.data.model.Home
import com.talentamenjulang.ekrutes.data.model.Job
import com.talentamenjulang.ekrutes.data.model.Token
import com.talentamenjulang.ekrutes.data.pref.PrefSource
import com.talentamenjulang.ekrutes.data.remote.RemoteSource
import com.talentamenjulang.ekrutes.utils.base.ApiDataResponse
import io.reactivex.Observable

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
class EkrutesRepository constructor(
    private val remote: RemoteSource,
    private val pref: PrefSource,
    private val local: LocalSource
) : EkrutesInterface {

    override fun getToken(): String? = pref.getToken()
    override fun setToken(token: String) = pref.setToken(token)
    override fun postLoginTalent(email: String, password: String): Observable<ApiDataResponse<Token>> = remote.postLoginTalent(email, password)
    override fun getHomeTalent(token: String): Observable<ApiDataResponse<Home>> = remote.getHomeTalent(token)
    override fun getJobTalent(token: String): Observable<ApiDataResponse<Job>> = remote.getJobTalent(token)

}