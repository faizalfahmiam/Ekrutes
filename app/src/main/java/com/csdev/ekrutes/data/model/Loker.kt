package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName


data class Loker(
    @SerializedName("id_lowongan")

    var idLowongan: String? = null,

    @SerializedName("judul")

    var judul: String? = null,

    @SerializedName("deskripsi")

    var deskripsi: String? = null,

    @SerializedName("logo_perusahaan")

    var logoPerusahaan: String? = null,

    @SerializedName("header_perusahaan")

    var headerPerusahaan: Any? = null,

    @SerializedName("id_perusahaan")

    var idPerusahaan: Int? = null,

    @SerializedName("nama_perusahaan")

    var namaPerusahaan: String? = null,

    @SerializedName("email_perusahaan")

    var emailPerusahaan: String? = null,

    @SerializedName("kapasitas_perusahaan")

    var kapasitasPerusahaan: String? = null,

    @SerializedName("deskripsi_perusahaan")

    var deskripsiPerusahaan: String? = null,

    @SerializedName("kontak_perusahaan")

    var kontakPerusahaan: String? = null,

    @SerializedName("situs_perusahaan")

    var situsPerusahaan: String? = null,

    @SerializedName("gaji_dari")

    var gajiDari: Int? = null,

    @SerializedName("gaji_sampai")

    var gajiSampai: Int? = null,


    @SerializedName("is_show_gaji")

    var visibiltyGaji: Int? = null,

    @SerializedName("tanggal")

    var tanggal: String? = null,

    @SerializedName("is_bookmark")

    var isBookmark: Int? = null,

    @SerializedName("id_bookmark")

    var idBookmark: Int? = null,

    @SerializedName("is_apply")

    var isApply: Int? = null,

    @SerializedName("id_apply")

    var id_apply: Int? = null,

    @SerializedName("workhour")

    var workhour: String? = null,

    @SerializedName("tipe_pekerjaan")

    var tipePekerjaan: String? = null,

    @SerializedName("seniority")

    var seniority: String? = null,

    @SerializedName("bidang")

    var bidang: String? = null,

    @SerializedName("dress_code")

    var dressCode: String? = null,

    @SerializedName("minimum_pengalaman")

    var minimumPengalaman: Int? = null,

    @SerializedName("applied")

    var applied: Int? = null,

    @SerializedName("alamat")

    var alamat: List<Alamat_>? = null,

    @SerializedName("pendidikan")

    var pendidikan: List<Pendidikan_>? = null,

    @SerializedName("keahlian")

    var keahlian: List<Keahlian_>? = null,

    @SerializedName("bahasa")

    var bahasa: List<Bahasa_>? = null,

    @SerializedName("tunjangan")

    var tunjangan: List<Tunjangan>? = null,

    @SerializedName("gallery")

    var gallery: List<gallery>? = null
)


data class Keahlian_(
    @SerializedName("nama_keahlian")

    var namaKeahlian: String? = null
)


data class Pendidikan_(
    @SerializedName("kualifikasi")

    var kualifikasi: String? = null,

    @SerializedName("nama_program_studi")

    var namaProgramStudi: String? = null
)


data class Tunjangan(
    @SerializedName("tunjangan")

    var tunjangan: String? = null
)


data class Bahasa_(
    @SerializedName("nama_bahasa")

    var namaBahasa: String? = null
)


data class Alamat_(
    @SerializedName("nama_kota")

    var namaKota: String? = null
)


data class infoLamaranUser (
    @SerializedName("id_user")

    var idUser: Int? = null,

    @SerializedName("nama_lengkap")

    var namaLengkap: String? = null,

    @SerializedName("email")

    var email: String? = null,

    @SerializedName("jenis_kelamin")

    var jenisKelamin: Int? = null,

    @SerializedName("umur")

    var umur: Int? = null,

    @SerializedName("notelpon")

    var notelpon: String? = null,

    @SerializedName("pendidikan")

    var pendidikan: String? = null,

    @SerializedName("pengalaman")

    var pengalaman: String? = null,

    @SerializedName("gaji")

    var gaji: String? = null,

    @SerializedName("cv")

    var cv: String? = null,

    @SerializedName("nama_cv")

    var namaCv: String? = null,

    @SerializedName("url_foto_thumbnail")

    var urlFotoThumbnail: String? = null,

    @SerializedName("url_foto_profile")

    var urlFotoProfile: String? = null
)
data class gallery(
    @SerializedName("url_img")
    var urlImg: String? = null,
    @SerializedName("deskripsi")
    var deskripsi: String? = null
)

