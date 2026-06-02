package com.csdev.ekrutes.data.model

import com.google.gson.annotations.Expose

import com.google.gson.annotations.SerializedName

/*data class DataDetailSkor(
    @SerializedName("id_sesi")
    @Expose
    var idSesi: Int? = null,

    @SerializedName("id_sesi_user")
    @Expose
    var idSesiUser: Int? = null,

    @SerializedName("judul")
    @Expose
    var judul: String? = null,

    @SerializedName("mulai_pengerjaan")
    @Expose
    var mulaiPengerjaan: String? = null,

    @SerializedName("time_end")
    @Expose
    var timeEnd: String? = null,

    @SerializedName("skip")
    @Expose
    var skip: String? = null,

    @SerializedName("skor")
    @Expose
    var skor: List<DSkor>? = null,

    @SerializedName("deskripsi")
    @Expose
    var deskripsi: List<Deskripsi>? = null
)
data class Deskripsi(
    @SerializedName("id_kategori")
    @Expose
    var idKategori: Int? = null,

    @SerializedName("nama_kategori")
    @Expose
    var namaKategori: String? = null,

    @SerializedName("deskripsi")
    @Expose
    var deskripsi: List<Deskripsi__1>? = null
)
data class Deskripsi__1(
    @SerializedName("nama_facet_1")
    @Expose
    var namaFacet1: String? = null,

    @SerializedName("nama_facet_2")
    @Expose
    var namaFacet2: String? = null,

    @SerializedName("deksripsi")
    @Expose
    var deksripsi: List<String>? = null
)
class DFacet(
    @SerializedName("id_facet")
    @Expose
    var idFacet: Int? = null,

    @SerializedName("nama_facet_1")
    @Expose
    var namaFacet1: String? = null,

    @SerializedName("nama_facet_2")
    @Expose
    var namaFacet2: String? = null,

    @SerializedName("skor")
    @Expose
    var skor: String? = null,

    @SerializedName("deskripsi")
    @Expose
    var deskripsi: String? = null,

    @SerializedName("bobot_maksimum")
    @Expose
    var bobotMaksimum: Int? = null,

    @SerializedName("sub_facet")
    @Expose
    var subFacet: List<Any>? = null
)
data class DSkor(
    @SerializedName("id_kategori")
    @Expose
    var idKategori: Int? = null,

    @SerializedName("id_sesi_user")
    @Expose
    var idSesiUser: Int? = null,

    @SerializedName("nama_kategori")
    @Expose
    var namaKategori: String? = null,

    @SerializedName("url_icon")
    @Expose
    var urlIcon: String? = null,

    @SerializedName("facet")
    @Expose
    var facet: List<DFacet>? = null,

    @SerializedName("dominan")
    @Expose
    var dominan: Int? = null,

    @SerializedName("skor")
    @Expose
    var skor: Int? = null,

    @SerializedName("hasil")
    @Expose
    var hasil: String? = null,

    @SerializedName("deskripsi")
    @Expose
    var deskripsi: String? = null
)*/

class DataDetailSkor {
    @SerializedName("id_sesi")
    @Expose
    var idSesi: Int? = null

    @SerializedName("id_sesi_user")
    @Expose
    var idSesiUser: String? = null

    @SerializedName("judul")
    @Expose
    var judul: String? = null

    @SerializedName("mulai_pengerjaan")
    @Expose
    var mulaiPengerjaan: String? = null

    @SerializedName("time_end")
    @Expose
    var timeEnd: String? = null

    @SerializedName("skip")
    @Expose
    var skip: String? = null

    @SerializedName("skor")
    @Expose
    var skor: List<SkorNya>? = null

    @SerializedName("deskripsi")
    @Expose
    var deskripsi: List<Deskripsi>? = null
}
class Deskripsi {
    @SerializedName("id_kategori")
    @Expose
    var idKategori: Int? = null

    @SerializedName("nama_kategori")
    @Expose
    var namaKategori: String? = null

    @SerializedName("deskripsi")
    @Expose
    var deskripsi: List<Deskripsi__1>? = null

    @SerializedName("narasi")
    @Expose
    var narasi: String? = null
}
class SkorNya {
    @SerializedName("id_kategori")
    @Expose
    var idKategori: Int? = null

    @SerializedName("id_sesi_user")
    @Expose
    var idSesiUser: Int? = null

    @SerializedName("nama_kategori")
    @Expose
    var namaKategori: String? = null

    @SerializedName("url_icon")
    @Expose
    var urlIcon: String? = null

    @SerializedName("skor")
    @Expose
    var skor: Int? = null

    @SerializedName("deskripsi")
    @Expose
    var deskripsi: String? = null

    @SerializedName("hasil")
    @Expose
    var hasil: String? = null

    @SerializedName("facet")
    @Expose
    var facet: List<Facet>? = null
}
data class Deskripsi__1(
    @SerializedName("nama_facet_1")
    @Expose
    var namaFacet1: String? = null,

    @SerializedName("nama_facet_2")
    @Expose
    var namaFacet2: String? = null,

    @SerializedName("deksripsi")
    @Expose
    var deksripsi: List<String>? = null
)