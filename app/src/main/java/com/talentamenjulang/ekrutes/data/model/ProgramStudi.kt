package com.talentamenjulang.ekrutes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Created by Yudi Kurniyawan on 18/01/2021
 */
data class ProgramStudi (
    @SerializedName("id_program_studi_ref")
    val idProgramStudi : String,
    @SerializedName("nama_program_studi")
    val namaProgramStudi : String
)

data class ProgramStudiRespose (
    @SerializedName("prodi")
    val listProgramStudi : List<ProgramStudi>
)