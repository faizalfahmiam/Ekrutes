package com.talentamenjulang.ekrutes.data.model
import com.google.gson.annotations.SerializedName

data class Home(
    @SerializedName("nama")
    var nama: String? = null,

    @SerializedName("pengalaman")
    var pengalaman: String? = null,

    @SerializedName("jumlah_lamaran")
    var jumlahLamaran: Int? = null,

    @SerializedName("jumlah_bookmark")
    var jumlahBookmark: Int? = null,

    @SerializedName("persentase")
    var persentase: Int? = null,

    @SerializedName("jumlah_undangan")
    var jumlahUndangan: Int? = null,

    @SerializedName("jadwal_undangan_terdekat")
    var jadwalUndanganTerdekat: String? = null,

    @SerializedName("skor")
    var skor: List<Any>? = null
)