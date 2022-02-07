package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
data class Token (
    @SerializedName("token_user")
    val token : String,
    @SerializedName("is_company")
    val isCompany : Boolean = false
)