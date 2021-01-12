package com.talentamenjulang.ekrutes.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
@Entity(tableName = "test_table")
data class TestEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    @Expose @SerializedName("id")
    val id: Int? = 0,
    @Expose @SerializedName("name")
    val name: String? = null,
    @Expose @SerializedName("username")
    val username: String? = null,
    @Expose @SerializedName("password")
    val password: String? = null,
    @Expose @SerializedName("photo")
    val photo: String? = null
)