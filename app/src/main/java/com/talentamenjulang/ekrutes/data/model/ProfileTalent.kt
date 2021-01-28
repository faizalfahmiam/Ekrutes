package com.talentamenjulang.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 21/01/2021
 */

data class ProfileTalent (
    @SerializedName("informasi_pribadi")
    val infoPribadiProfile: InfoPribadiProfile,
    @SerializedName("pendidikan")
    val pendidikanProfile: List<PendidikanProfile>,
    @SerializedName("kahlian")
    val keahlianProfile: List<KeahlianProfile>,
    @SerializedName("bahasa")
    val bahasaProfile: List<BahasaProfile>,
    @SerializedName("pengalaman")
    val pengalamanProfile: List<PengalamanProfile>
)

data class InfoPribadiProfile (
    @SerializedName("id_user")
    val idUser : String,
    @SerializedName("nama_lengkap")
    val namaLengkap : String,
    @SerializedName("posisi")
    val posisi : String? = null,
    @SerializedName("umur")
    val umur : String,
    @SerializedName("gaji_harapan")
    val gajiHarapan : String? = null,
    @SerializedName("lokasi_harapan")
    val lokasiHarapan : String,
    @SerializedName("alamat_lengkap")
    val alamatLengkap : String? = null,
    @SerializedName("kode_pos")
    val kodePos : String,
    @SerializedName("email")
    val email : String,
    @SerializedName("notelpon")
    val notelpon : String,
    @SerializedName("url_foto_thumbnail")
    val urlFotoThumbnail : String,
    @SerializedName("url_foto_profile")
    val urlFotoProfile : String
)

data class PendidikanProfile (
    @SerializedName("id_user_pendidikan")
    val idUserPendidikan : String,
    @SerializedName("nama_institusi")
    val namaInstitusi : String,
    @SerializedName("jenjang_pendidikan")
    val jenjangPendidikan : String,
    @SerializedName("tahun_kelulusan")
    val tahunKelulusan : String,
    @SerializedName("ipk_diperoleh")
    val ipkDiperoleh : String,
    @SerializedName("nama_program_studi")
    val namaProgramStudi : String
)

data class KeahlianProfile (
    @SerializedName("id_user_keahlian")
    val idUserKeahlian : String,
    @SerializedName("nama_keahlian")
    val namaKeahlian : String,
    @SerializedName("score_keahlian")
    val scoreKeahlian : String
)

data class BahasaProfile (
    @SerializedName("id_user_bahasa")
    val idUserBahasa : String,
    @SerializedName("nama_bahasa")
    val namaBahasa : String,
    @SerializedName("score_lisan")
    val scoreLisan : String,
    @SerializedName("score_tulisan")
    val scoreTulisan : String
)

data class PengalamanProfile (
    @SerializedName("id_user_pengalaman")
    val idUserPengalaman : String,
    @SerializedName("deskripsi")
    val deskripsi : String,
    @SerializedName("nominal")
    val nominal : String,
    @SerializedName("mulai_bekerja")
    val mulaiBekerja : String,
    @SerializedName("akhir_bekerja")
    val akhirBekerja : String,
    @SerializedName("status_kerja")
    val statusKerja : String,
    @SerializedName("nama_perusahaan")
    val namaPerusahaan : String,
    @SerializedName("url_logo")
    val urlLogo : String,
    @SerializedName("posisi_kerja")
    val posisiKerja : String
)