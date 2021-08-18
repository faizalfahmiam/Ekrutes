package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 19/08/2021
 */

data class Adds(
    @SerializedName("id_adds") val idAdds : Int,
    @SerializedName("gambar") val gambar : String,
    @SerializedName("deskripsi") val deskripsi : String? = null,
    @SerializedName("url") val url : String,
    @SerializedName("created_at") val createdAt : String? = null,
    @SerializedName("start_time") val startTime : String,
    @SerializedName("end_time") val endTime : String
)