package com.talentamenjulang.ekrutes.data.remote

import com.talentamenjulang.ekrutes.data.model.Home
import com.talentamenjulang.ekrutes.data.model.Job
import com.talentamenjulang.ekrutes.data.model.Token
import com.talentamenjulang.ekrutes.utils.base.ApiDataResponse
import io.reactivex.Observable
import retrofit2.http.*

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
interface RemoteInterface {
    @FormUrlEncoded
    @POST(RemoteEndPoint.ENDPOINT_LOGIN)
    fun postLoginTalent(
        @Field("email") email: String,
        @Field("password") password: String
    ): Observable<ApiDataResponse<Token>>

    @GET(RemoteEndPoint.ENDPOINT_HOME_TALENT)
    fun getHomeTalent(@Header("Authorization") token : String): Observable<ApiDataResponse<Home>>

    @GET(RemoteEndPoint.ENDPOINT_JOB_TALENT)
    fun getJobTalent(@Header("Authorization") token : String): Observable<ApiDataResponse<Job>>
}