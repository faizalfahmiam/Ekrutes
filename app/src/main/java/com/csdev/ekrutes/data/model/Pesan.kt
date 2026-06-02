package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 31/05/2021
 */
data class Pesan (
    @SerializedName("id_pesan")
    val idPesan : String,
    @SerializedName("judul")
    val judul : String,
    @SerializedName("deskripsi")
    val deskripsi : String,
    @SerializedName("gambar")
    val gambar : String? = null,
    @SerializedName("is_read")
    val isRead : String,
    @SerializedName("created_at")
    val createdAt : String
)

data class DetailPesan (
    @SerializedName("id_pesan")
    val idPesan : String,
    @SerializedName("jenis")
    val jenis : String,
    @SerializedName("judul")
    val judul : String,
    @SerializedName("deskripsi")
    val deskripsi : String,
    @SerializedName("expired")
    val expired : String,
    @SerializedName("gambar")
    val gambar : String? = null,
    @SerializedName("status")
    val status : String,
    @SerializedName("created_at")
    val createdAt : String,
    @SerializedName("url_detail")
    val urlDetail : String
)
