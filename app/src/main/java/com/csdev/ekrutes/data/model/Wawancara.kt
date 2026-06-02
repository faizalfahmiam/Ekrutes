package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */

data class ListWawancara(
    @SerializedName("id_undangan")
    val idUndangan : String,
    @SerializedName("id_lowongan")
    val idLowongan : String,
    @SerializedName("status_aktif")
    val statusAktif : String,
    @SerializedName("status_undangan")
    val statusUndangan : String? = null,
    @SerializedName("timestamp")
    val timestamp : String,
    @SerializedName("judul_lowongan")
    val judulLowongan : String,
    @SerializedName("waktu_mulai")
    val waktuMulai : String,
    @SerializedName("nama_perusahaan")
    val namaPerusahaan : String,
    @SerializedName("is_read")
    val isRead : String
)

data class DetailWawancara(
    @SerializedName("id_undangan")
    val idUndangan : String,
    @SerializedName("id_perusahaan")
    val idPerusahaan : String,
    @SerializedName("nama_perusahaan")
    val namaPerusahaan : String,
    @SerializedName("logo_perusahaan")
    val logoPerusahaan : String? = null,
    @SerializedName("judul_lowongan")
    val judulLowongan : String,
    @SerializedName("timestamp")
    val timestamp : String,
    @SerializedName("nama_pic")
    val namaPic : String,
    @SerializedName("kontak")
    val kontak : String,
    @SerializedName("waktu_mulai")
    val waktuMulai : String,
    @SerializedName("waktu_selesai")
    val waktuSelesai : String,
    @SerializedName("alamat")
    val alamat : String,
    @SerializedName("keterangan_alamat")
    val keteranganAlamat : String,
    @SerializedName("deskripsi")
    val deskripsi : String,
    @SerializedName("log_terakhir")
    val logTerakhir : String,
    @SerializedName("status_undangan")
    val statusUndangan : String
)