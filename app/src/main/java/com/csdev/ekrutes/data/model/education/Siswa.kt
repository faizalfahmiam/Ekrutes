package com.csdev.ekrutes.data.model.education

import com.google.gson.annotations.SerializedName


/**
 * Created by Yudi Kurniyawan on 02 February 2022
 */

data class Siswa(
    @SerializedName("id")
    val id : String,
    @SerializedName("id_user")
    val idUser : String,
    @SerializedName("id_class")
    val idClass : String,
    @SerializedName("id_google")
    val idGoogle : String? = null,
    @SerializedName("email")
    val email : String,
    @SerializedName("telepon_user")
    val teleponUser : String? = null,
    @SerializedName("token_user")
    val tokenUser : String,
    @SerializedName("token_fcm")
    val tokenFcm : String,
    @SerializedName("token_google")
    val tokenGoogle : String? = null,
    @SerializedName("status_login")
    val statusLogin : String,
    @SerializedName("email_verified_at")
    val emailVerifiedAt : String? = null,
    @SerializedName("status_active")
    val statusActive : String,
    @SerializedName("created_at")
    val createdAt : String,
    @SerializedName("updated_at")
    val updatedAt : String,
    @SerializedName("activity_at")
    val activityAt : String? = null,
    @SerializedName("last_login")
    val lastLogin : String? = null,
    @SerializedName("register_complete")
    val registerComplete : String,
    @SerializedName("nama_depan")
    val namaDepan : String,
    @SerializedName("nama_belakang")
    val namaBelakang : String,
    @SerializedName("nis_siswa")
    val nisSiswa : String,
    @SerializedName("nama_sekolah")
    val namaSekolah : String
)