package com.talentamenjulang.ekrutes.utils

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.google.i18n.phonenumbers.PhoneNumberUtil
import com.google.i18n.phonenumbers.Phonenumber
import com.talentamenjulang.ekrutes.data.pref.UserSession
import com.talentamenjulang.ekrutes.generalui.splash.SplashActivity
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import java.net.URLEncoder

/**
 * Created by Yudi Kurniyawan on 04/10/2020
 */
object Helper {

    fun onClickWhatsApp(context: Context, telepon: String?) {
        val pesan =
            "Halo Bapak/Ibu, apabila ada pertanyaan silahkan sampaikan melalui chat whatsapp ini"
        val phoneNumberUtil: PhoneNumberUtil = PhoneNumberUtil.getInstance()
        try {
            val phoneNumber: Phonenumber.PhoneNumber = phoneNumberUtil.parse(telepon, "ID")
            val no: String =
                phoneNumberUtil.format(phoneNumber, PhoneNumberUtil.PhoneNumberFormat.INTERNATIONAL)
            val sendMsg = Intent(Intent.ACTION_VIEW)
            val url =
                "https://api.whatsapp.com/send?phone=$no&text=" + URLEncoder.encode(
                    pesan,
                    "UTF-8"
                )
            sendMsg.setPackage("com.whatsapp")
            sendMsg.data = Uri.parse(url)
            if (sendMsg.resolveActivity(context.packageManager) != null) {
                context.startActivity(sendMsg)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun logout(activity: Activity) {
        UserSession.clearSession()
        Toast.makeText(
            activity,
            "Sesi anda telah habis, silahkan login kembali",
            Toast.LENGTH_SHORT
        ).show()
        startActivityWithFade(activity, SplashActivity::class.java)
        activity.finish()
    }
}