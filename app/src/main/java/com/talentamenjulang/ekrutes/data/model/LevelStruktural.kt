package com.talentamenjulang.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */
data class LevelStruktural (
    @SerializedName("id_level")
    val idLevel : String,
    @SerializedName("nama_level")
    val namaLevel : String
)