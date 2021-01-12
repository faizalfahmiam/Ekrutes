package com.talentamenjulang.ekrutes.data.remote

import com.talentamenjulang.ekrutes.data.model.Token
import com.talentamenjulang.ekrutes.utils.base.ApiDataResponse
import io.reactivex.Observable
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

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
}