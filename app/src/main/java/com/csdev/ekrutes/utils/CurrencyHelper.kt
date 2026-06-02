package com.csdev.ekrutes.utils

import java.text.DecimalFormat

/**
 * Created by Yudi Kurniyawan on 24/12/2019
 */
object CurrencyHelper {

    fun rupiahFormat(nominal : String?) : String{
        val formatter = DecimalFormat("###,###,##0")
        return try {
            "Rp "+formatter.format(java.lang.Double.parseDouble(nominal as String))
        }catch (e: Exception){
            "Rp "+formatter.format(java.lang.Double.parseDouble("0"))
        }
    }

}