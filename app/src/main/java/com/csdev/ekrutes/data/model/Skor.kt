package com.csdev.ekrutes.data.model

import com.google.gson.annotations.Expose

import com.google.gson.annotations.SerializedName

data class DataSkor (
    @SerializedName("skor")
    @Expose
    var skor: List<Skors>? = null
)
data class Skors(
    @SerializedName("id_kategori")
    @Expose
    var idKategori: Int? = null,

    @SerializedName("id_sesi_user")
    @Expose
    var idSesiUser: Int? = null,

    @SerializedName("nama_kategori")
    @Expose
    var namaKategori: String? = null,

    @SerializedName("url")
    @Expose
    var url: String? = null,

    @SerializedName("id_sesi")
    @Expose
    var idSesi: Int? = null,

    @SerializedName("waktu_pengerjaan")
    @Expose
    var waktuPengerjaan: String? = null,

    @SerializedName("url_icon")
    @Expose
    var urlIcon: String? = null,

    @SerializedName("deskripsi")
    @Expose
    var deskripsi: List<String>? = null,

    @SerializedName("hasil")
    @Expose
    var hasil: String? = null
)
