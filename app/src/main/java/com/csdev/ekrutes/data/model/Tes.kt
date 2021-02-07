package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 07/02/2021
 */

data class TesTerbuka(
    @SerializedName("url")
    val url : String
)

data class BasicTes(
    @SerializedName("id_sesi")
    val idSesi : String,
    @SerializedName("nama")
    val nama : String
)