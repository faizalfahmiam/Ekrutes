package com.talentamenjulang.ekrutes.data.model

import com.google.gson.annotations.SerializedName

data class Job (
    @SerializedName("result")
    var result: List<Lowongan>? = null,

    @SerializedName("pagination")
    var pagination: Pagination? = null
)


data class Lowongan(
    @SerializedName("id_lowongan")
    var idLowongan: Int? = null,

    @SerializedName("judul")
    var judul: String? = null,

    @SerializedName("logo_perusahaan")
    var logoPerusahaan: Any? = null,

    @SerializedName("nama_perusahaan")
    var namaPerusahaan: String? = null,

    @SerializedName("alamat")
    var alamat: List<Alamat>? = null,

    @SerializedName("gaji_dari")
    var gajiDari: Int? = null,

    @SerializedName("gaji_sampai")
    var gajiSampai: Int? = null,

    @SerializedName("tanggal")
    var tanggal: String? = null,

    @SerializedName("is_bookmark")
    var isBookmark: Int? = null,

    @SerializedName("visibility_gaji")
    var visibilityGaji: Int? = null,

    @SerializedName("id_bookmark")
    var idBookmark: Int? = null
)

data class Alamat(
    @SerializedName("nama_kota")
    var namaKota: String? = null
)

data class Pagination(
    @SerializedName("total")
    var total: Int? = null,

    @SerializedName("offset")
    var offset: Int? = null,

    @SerializedName("current")
    var current: Int? = null,

    @SerializedName("last")
    var last: Int? = null,

    @SerializedName("next")
    var next: Any? = null,

    @SerializedName("prev")
    var prev: Any? = null
)