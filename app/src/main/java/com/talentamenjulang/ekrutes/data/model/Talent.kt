package com.talentamenjulang.ekrutes.data.model

import com.google.gson.annotations.SerializedName
data class Bahasa (
    @SerializedName("id_bahasa_ref")
    var idBahasaRef: Int? = null,
    @SerializedName("nama_bahasa")
    var namaBahasa: String? = null,
    @SerializedName("kode")
    var kode: String? = null
)
data class BahasaUser (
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
)
data class Keahlian(
    @SerializedName("id_keahlian_ref")
    var idKeahlianRef: Int? = null,
    @SerializedName("nama_keahlian")
    var namaKeahlian: String? = null
)
data class KeahlianUser(
    @SerializedName("id_user_keahlian")
    var idUserKeahlian: Int? = null,
    @SerializedName("id_keahlian_ref")
    var idKeahlianRef: Int? = null,
    @SerializedName("nama_keahlian")
    var namaKeahlian: String? = null,
    @SerializedName("score_keahlian")
    var scoreKeahlian: Int? = null
)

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