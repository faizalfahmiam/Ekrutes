package com.csdev.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 07/07/2021
 */

data class Artikel(
    @SerializedName("id_artikel") val idArtikel : String,
    @SerializedName("title") val title : String? = null,
    @SerializedName("content") val content : String? = null,
    @SerializedName("author") val author : String? = null,
    @SerializedName("date") val date : String? = null,
    @SerializedName("url_thumnail") val urlThumnail : String? = null,
    @SerializedName("url_link") val urlLink : String? = null,
    @SerializedName("related_post") val relatedPost : List<ArtikelTerkait>? = null
)

data class ArtikelTerkait(
    @SerializedName("id_artikel") val idArtikel : String,
    @SerializedName("title") val title : String? = null,
    @SerializedName("content") val content : String? = null,
    @SerializedName("author") val author : String? = null,
    @SerializedName("date") val date : String? = null,
    @SerializedName("url_thumnail") val urlThumnail : String? = null
)