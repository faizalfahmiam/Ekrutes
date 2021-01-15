package com.talentamenjulang.ekrutes.utils.base

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.util.*

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
data class ApiResponse(
    @Expose @SerializedName("status")
    val status: Boolean = false,
    @Expose @SerializedName("message")
    val message: String? = null
)

data class ApiResponseString(
    @Expose @SerializedName("status")
    val status: Boolean = false,
    @Expose @SerializedName("message")
    val message: String? = null,
    @Expose @SerializedName("data")
    val data: String? = null
)
data class ApiResponseArray(
    @Expose @SerializedName("status")
    val status: Boolean = false,
    @Expose @SerializedName("message")
    val message: String? = null,
    @Expose @SerializedName("data")
    var data: List<Any>? = null
)

data class ApiDataResponse<T>(
    @Expose @SerializedName("status")
    val status: Boolean = false,
    @Expose @SerializedName("message")
    val message: String? = null,
    @Expose @SerializedName("data")
    val data: T? = null
)
@Expose @SerializedName("error")
val error: String? = null

data class ApiListResponse<T>(
    @Expose @SerializedName("status")
    val status: Boolean = false,
    @Expose @SerializedName("total")
    val total: Int? = 0,
    @Expose @SerializedName("message")
    val message: String? = null,
    @Expose @SerializedName("data")
    val data: List<T>? = null
)