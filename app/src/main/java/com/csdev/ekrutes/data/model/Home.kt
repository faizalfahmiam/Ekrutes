package com.csdev.ekrutes.data.model
import android.os.Parcelable
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

data class Home(
    @SerializedName("nama")
    var nama: String? = null,

    @SerializedName("url_foto")
    var urlFoto: String? = null,

    @SerializedName("pengalaman")
    var pengalaman: String? = null,

    @SerializedName("jumlah_lamaran")
    var jumlahLamaran: Int? = null,

    @SerializedName("jumlah_bookmark")
    var jumlahBookmark: Int? = null,

    @SerializedName("persentase")
    var persentase: Int? = null,

    @SerializedName("persentase_basic_test")
    var persentaseBasicTest: Int? = null,

    @SerializedName("jumlah_undangan")
    var jumlahUndangan: Int? = null,

    @SerializedName("jadwal_undangan_terdekat")
    var jadwalUndanganTerdekat: String? = null,

    @SerializedName("skor")
    var skor: List<Skor>
)

@Parcelize
data class Skor (
    @SerializedName("id_kategori")
    var idKategori: Int? = null,

    @SerializedName("nama_kategori")
    var namaKategori: String? = null,

    @SerializedName("url_icon")
    var urlIcon: String? = null,

    @SerializedName("facet")
    var facet: List<Facet>,

    @SerializedName("dominan")
    var dominan: Int? = null,

    @SerializedName("skor")
    var skor: Double? = null,

    @SerializedName("deskripsi")
    var deskripsi: String? = null,

    @SerializedName("hasil")
    var hasil: String? = null
) : Parcelable

@Parcelize
data class Facet (
    @SerializedName("id_facet")
    var idFacet: Int? = null,

    @SerializedName("nama_facet_1")
    var namaFacet1: String? = null,

    @SerializedName("nama_facet_2")

    var namaFacet2: String? = null,

    @SerializedName("skor")

    var skor: String? = null,

    @SerializedName("deskripsi")

    var deskripsi: String? = null,

    @SerializedName("bobot_maksimum")

    var bobotMaksimum: Int? = null,

    @SerializedName("sub_facet")

    var subFacet: List<SubFacet>

) : Parcelable

@Parcelize
data class SubFacet (
    @SerializedName("id_sub_facet")

    var idSubFacet: Int? = null,
    @SerializedName("nama_sub_facet_1")

    var namaSubFacet1: String? = null,

    @SerializedName("nama_sub_facet_2")

    var namaSubFacet2: String? = null,

    @SerializedName("skor")

    var skor: Int? = null ,

    @SerializedName("deskripsi")

    var deskripsi: String? = null
) : Parcelable