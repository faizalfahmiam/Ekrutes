package com.talentamenjulang.ekrutes.utils

import java.text.DecimalFormat

/**
 * Created by Yudi Kurniyawan on 24/12/2019
 */
object CurrencyHelper {

    fun RupiahFormat(nominal : String) : String{
        val formatter = DecimalFormat("###,###,##0")
        return "Rp "+formatter.format(java.lang.Double.parseDouble(nominal))
    }

}