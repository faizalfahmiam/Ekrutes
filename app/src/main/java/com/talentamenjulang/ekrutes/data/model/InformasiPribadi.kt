package com.talentamenjulang.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 20/01/2021
 */
data class InformasiPribadi (
    @SerializedName("id_user")
    val idUser : String,
    @SerializedName("nama_depan")
    val namaDepan : String,
    @SerializedName("nama_belakang")
    val namaBelakang : String,
    @SerializedName("tanggal_lahir")
    val tanggalLahir : String? = null,
    @SerializedName("jenis_kelamin")
    val jenisKelamin : String? = null,
    @SerializedName("id_provinsi")
    val idProvinsi : String,
    @SerializedName("id_kota")
    val idKota : String,
    @SerializedName("id_kecamatan")
    val idKecamatan : String,
    @SerializedName("nama_provinsi")
    val namaProvinsi : String,
    @SerializedName("nama_kota")
    val namaKota : String,
    @SerializedName("nama_kecamatan")
    val namaKecamatan : String,
    @SerializedName("alamat_lengkap")
    val alamatLengkap : String,
    @SerializedName("kode_pos")
    val kodePos : String? = null,
    @SerializedName("email")
    val email : String,
    @SerializedName("notelpon")
    val notelpon : String,
    @SerializedName("url_foto_thumbnail")
    val urlFotoThumbnail : String,
    @SerializedName("url_foto_profile")
    val urlFotoProfile : String
)