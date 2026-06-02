package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 24/03/2021
 */

data class TotalNotif(
    @SerializedName("notif_not_read")
    val jumlahNotif : Int
)

data class ListNotif(
    @SerializedName("id_notifikasi")
    val idNotifikasi : String? = null,
    @SerializedName("id_detail")
    val idDetail : String? = null,
    @SerializedName("jenis")
    val jenis : String? = null,
    @SerializedName("judul")
    var judul : String? = null,
    @SerializedName("deskripsi")
    val deskripsi : String? = null,
    @SerializedName("is_read")
    var isRead : String? = null,
    @SerializedName("expired")
    val expired : String? = null,
    @SerializedName("created_at")
    val createdAt : String? = null,
    @SerializedName("gambar")
    val gambar : String? = null,
    @SerializedName("status")
    val status : String? = null,
    @SerializedName("status_undangan")
    val statusUndangan : String? = null,
    @SerializedName("url_detail")
    val urlDetail : String? = null
)