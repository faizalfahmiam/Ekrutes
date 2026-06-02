package com.csdev.ekrutes.data.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

data class Bahasa(
    @SerializedName("id_bahasa_ref")
    var idBahasaRef: Int? = null,
    @SerializedName("nama_bahasa")
    var namaBahasa: String? = null,
    @SerializedName("kode")
    var kode: String? = null
)

@Parcelize
data class BahasaUser(
    @SerializedName("id_user_bahasa")
    var idUserBahasa: Int? = null,
    @SerializedName("id_bahasa_ref")
    var idBahasaRef: Int? = null,
    @SerializedName("nama_bahasa")
    var namaBahasa: String? = null,
    @SerializedName("kode")
    var kode: String? = null,
    @SerializedName("score_lisan")
    var scoreLisan: Int? = null,
    @SerializedName("score_tulisan")
    var scoreTulisan: Int? = null
) : Parcelable

data class Keahlian(
    @SerializedName("id_keahlian_ref")
    var idKeahlianRef: Int? = null,
    @SerializedName("nama_keahlian")
    var namaKeahlian: String? = null
)

@Parcelize
data class KeahlianUser(
    @SerializedName("id_user_keahlian")
    var idUserKeahlian: Int? = null,
    @SerializedName("id_keahlian_ref")
    var idKeahlianRef: Int? = null,
    @SerializedName("nama_keahlian")
    var namaKeahlian: String? = null,
    @SerializedName("score_keahlian")
    var scoreKeahlian: Int? = null
) : Parcelable

data class Ekspektasi(
    @SerializedName("gaji")
    var gaji: Int? = null,
    @SerializedName("lokasi_harapan")
    var lokasiHarapan: List<lokasiHarapan>? = null
)
data class ProvKot(
    @SerializedName("id")
    var id: Int? = null,
    @SerializedName("value")
    var value: String? = null
)

data class lokasiHarapan(
    @SerializedName("id_user_lokasi_harapan")
    var idUserLokasiHarapan: Int? = null,
    @SerializedName("nama_provinsi")
    var namaProvinsi: String? = null,
    @SerializedName("nama_kota")
    var namaKota: String? = null
)

@Parcelize
data class Pengalaman (
    @SerializedName("id_user_pengalaman")
    var idUserPengalaman: Int? = null,

    @SerializedName("id_user")
    var idUser: Int? = null,

    @SerializedName("id_perusahaan")
    var idPerusahaan: Int? = null,

    @SerializedName("nama_perusahaan")
    var namaPerusahaan: String? = null,

    @SerializedName("url_logo")
    var urlLogo: String? = null,

    @SerializedName("id_industri_ref")
    var idIndustriRef: Int? = null,

    @SerializedName("id_jabatan_fungsional_ref")
    var idJabatanFungsionalRef: Int? = null,

    @SerializedName("id_negara")
    var idNegara: Int? = null,

    @SerializedName("id_mata_uang_ref")
    var idMataUangRef: Int? = null,

    @SerializedName("jabatan_struktural")
    var jabatanStruktural: String? = null,

    @SerializedName("posisi_kerja")
    var posisiKerja: String? = null,

    @SerializedName("id_posisi")
    var idPosisi: Int? = null,

    @SerializedName("id_level_struktural")
    var idLevelStruktural: Int? = null,

    @SerializedName("custom_jabatan")
    var customJabatan: String? = null,

    @SerializedName("nominal")
    var nominal: String? = null,

    @SerializedName("deskripsi")
    var deskripsi: String? = null,

    @SerializedName("mulai_bekerja")
    var mulaiBekerja: String? = null,

    @SerializedName("akhir_bekerja")
    var akhirBekerja: String? = null,

    @SerializedName("total_tahun_bekerja")
    var totalTahunBekerja: String? = null,

    @SerializedName("status_kerja")
    var statusKerja: Int? = null,

    @SerializedName("created_at")
    var createdAt: String? = null,

    @SerializedName("is_deleted")
    var isDeleted: Int? = null
    ) : Parcelable