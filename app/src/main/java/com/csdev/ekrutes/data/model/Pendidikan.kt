package com.csdev.ekrutes.data.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

/**
 * Created by Yudi Kurniyawan on 19/01/2021
 */

@Parcelize
data class Pendidikan (
    @SerializedName("id_user_pendidikan")
    val idUserPendidikan : String,
    @SerializedName("id_user")
    val idUser : String,
    @SerializedName("id_program_studi_ref")
    val idProgramStudiRef : String,
    @SerializedName("nama_institusi")
    val namaInstitusi : String,
    @SerializedName("jenjang_pendidikan")
    val jenjangPendidikan : JenjangPendidikanProfile,
    @SerializedName("tahun_kelulusan")
    val tahunKelulusan : String,
    @SerializedName("ipk_diperoleh")
    val ipkDiperoleh : String,
    @SerializedName("created_at")
    val createdAt : String,
    @SerializedName("is_delete")
    val isDelete : String,
    @SerializedName("nama_program_studi")
    val namaProgramstudi : String
) : Parcelable

@Parcelize
data class JenjangPendidikanProfile (
    @SerializedName("value")
    val value : String,
    @SerializedName("label")
    val label : String
): Parcelable