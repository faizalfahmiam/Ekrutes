package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 07/03/2021
 */
data class Auth(
    @SerializedName("url_cv")
    val urlCv: String? = null,
    @SerializedName("nama_cv")
    val namaCv: String
)