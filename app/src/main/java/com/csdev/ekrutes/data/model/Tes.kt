package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 07/02/2021
 */

data class TesTerbuka(
    @SerializedName("id_sesi")
    val idSesi : String,
    @SerializedName("url")
    val url : String
)

data class BasicTes(
    @SerializedName("id_sesi")
    val idSesi : String,
    @SerializedName("nama")
    val nama : String,
    @SerializedName("url_icon")
    val urlIcon : String,
    @SerializedName("url")
    val urlTes : String,
    @SerializedName("status_test")
    val statusTest : String
)

data class DetailTes(
    @SerializedName("id_sesi")
    val idSesi : String,
    @SerializedName("judul")
    val judul : String,
    @SerializedName("deskripsi")
    val deskripsi : String,
    @SerializedName("kategori")
    val kategori : List<KategoriTes>,
    @SerializedName("url")
    val url : String
)

data class KategoriTes(
    @SerializedName("id_kategori")
    val idKategori : String,
    @SerializedName("nama")
    val nama : String,
    @SerializedName("jumlah_soal")
    val jumlahSoal : String
)

data class ResultUndanganTes (
    @SerializedName("result")
    var result: List<UndanganTes>? = null,

    @SerializedName("pagination")
    var pagination: Pagination? = null
)

data class UndanganTes(
    @SerializedName("id_sesi")
    val idSesi : String,
    @SerializedName("id_perusahaan")
    val idPerusahaan : String,
    @SerializedName("nama_perusahaan")
    val namaPerusahaan : String,
    @SerializedName("judul")
    val judul : String,
    @SerializedName("waktu_mulai")
    val waktuMulai : String,
    @SerializedName("waktu_selesai")
    val waktuSelesai : String,
    @SerializedName("waktu_diundang")
    val waktuDiundang : String,
    @SerializedName("status_tes")
    val statusTes : String,
    @SerializedName("url")
    val url : String
)

data class ResultHistoryTes (
    @SerializedName("result")
    var result: List<HistoryTes>? = null,

    @SerializedName("pagination")
    var pagination: Pagination? = null
)

data class HistoryTes(
    @SerializedName("id_sesi")
    val idSesi : String,
    @SerializedName("id_sesi_user")
    val idSesiUser : String,
    @SerializedName("judul")
    val judul : String,
    @SerializedName("waktu_mulai_dikerjakan")
    val waktuMulaiDikerjakan : String,
    @SerializedName("waktu_selesai_dikerjakan")
    val waktuSelesaiDikerjakan : String
)