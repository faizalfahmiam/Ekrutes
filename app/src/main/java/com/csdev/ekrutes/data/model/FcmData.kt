package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName


/**
 * Created By Yudi kurniyawan on 3/29/21.
 */
data class FcmData (
    @SerializedName("id_detail")
    val idDetail : String,
    @SerializedName("jenis_detail")
    val jenisDetail : String,
    @SerializedName("url_detail")
    val urlDetail : String
)