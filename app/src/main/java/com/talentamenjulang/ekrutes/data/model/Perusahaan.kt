package com.talentamenjulang.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */
data class Perusahaan (
    @SerializedName("id_perusahaan")
    val idPerusahaan : String,
    @SerializedName("nama_perusahaan")
    val namaPerusahaan : String
)