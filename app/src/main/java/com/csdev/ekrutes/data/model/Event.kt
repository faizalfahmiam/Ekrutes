package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 21/03/2021
 */

data class ListEvent(
    @SerializedName("id_event")
    var idEvent: String? = null,
    @SerializedName("judul")
    var judul: String? = null,
    @SerializedName("deskripsi_1")
    var deskripsi1: String? = null,
    @SerializedName("deskripsi_2")
    var deskripsi2: String? = null,
    @SerializedName("gambar_header")
    var gambarHeader: String? = null,
    @SerializedName("waktu_buka")
    var waktuBuka: String? = null,
    @SerializedName("waktu_tutup")
    var waktuTutup: String? = null,
    @SerializedName("harga")
    var harga: String? = null,
    @SerializedName("jumlah_lowongan")
    var jumlahLowongan: String? = null,
    @SerializedName("created_at")
    var createdAt: String? = null,
    @SerializedName("kota_event")
    var kotaEvent: List<KotaEvent>? = null
)

data class KotaEvent(
    @SerializedName("id_kota")
    var idKota: String? = null,
    @SerializedName("nama_kota")
    var namaKota: String? = null,
    @SerializedName("id_provinsi")
    var idProvinsi: String? = null,
    @SerializedName("nama_provinsi")
    var namaProvinsi: String? = null
)

data class DetailEvent(
    @SerializedName("id_event")
    var idEvent: String? = null,
    @SerializedName("judul")
    var judul: String? = null,
    @SerializedName("deskripsi_1")
    var deskripsi1: String? = null,
    @SerializedName("deskripsi_2")
    var deskripsi2: String? = null,
    @SerializedName("gambar_header")
    var gambarHeader: String? = null,
    @SerializedName("waktu_buka")
    var waktuBuka: String? = null,
    @SerializedName("waktu_tutup")
    var waktuTutup: String? = null,
    @SerializedName("created_at")
    var createdAt: String? = null,
    @SerializedName("url_event")
    var urlEvent: String? = null,
    @SerializedName("alamat_event")
    var alamatEvent: List<AlamatEvent>? = null,
    @SerializedName("perusahaan")
    var perusahaan: List<PerusahaanEvent>? = null
)

data class AlamatEvent(
    @SerializedName("alamat")
    var alamat: String? = null
)

data class PerusahaanEvent(
    @SerializedName("id_perusahaan")
    var idPerusahaan: String? = null,
    @SerializedName("nama_perusahaan")
    var namaPerusahaan: String? = null,
    @SerializedName("bidang_industri")
    var bidangIndustri: String? = null,
    @SerializedName("url_logo")
    var urlLogo: String? = null
)

data class LowonganEvent(
    @SerializedName("id_lowongan")
    var idLowongan: String? = null,
    @SerializedName("judul")
    var judul: String? = null,
    @SerializedName("logo_perusahaan")
    var logoPerusahaan: String? = null,
    @SerializedName("lokasi_lowongan")
    var lokasiLowongan: String? = null
)