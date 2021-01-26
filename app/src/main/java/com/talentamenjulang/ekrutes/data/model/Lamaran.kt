package com.talentamenjulang.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */

data class ListLamaran(
    @SerializedName("id_apply")
    val idApply : String,
    @SerializedName("id_lowongan")
    val idLowongan : String,
    @SerializedName("nama_perusahaan")
    val namaPerusahaan : String,
    @SerializedName("logo_perusahaan")
    val logoPerusahaan : String,
    @SerializedName("judul_lowongan")
    val judulLowongan : String,
    @SerializedName("applied")
    val applied : String,
    @SerializedName("process")
    val process : String,
    @SerializedName("tgl_apply")
    val tglApply : String,
    @SerializedName("status_aktif")
    val statusAktif : String,
    @SerializedName("status_lamaran")
    val statusLamaran : String
)