package com.talentamenjulang.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */
data class Posisi (
    @SerializedName("id_posisi")
    val idPosisi : String,
    @SerializedName("posisi")
    val posisi : String
)