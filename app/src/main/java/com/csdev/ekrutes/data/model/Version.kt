package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 25/06/2021
 */
data class Version (
    @SerializedName("code_update") val codeUpdate : Int
)