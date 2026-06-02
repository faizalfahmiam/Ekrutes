package com.csdev.ekrutes.utils

import android.app.Activity
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.pref.UserSession
import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity
import com.csdev.ekrutes.utils.ext.DateTimeHelper
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.material.snackbar.Snackbar
import com.google.i18n.phonenumbers.PhoneNumberUtil
import com.google.i18n.phonenumbers.Phonenumber
import java.net.URLEncoder
import java.text.SimpleDateFormat
import java.util.*

/**
 * Created by Yudi Kurniyawan on 04/10/2020
 */
object Helper {

    fun getCurrentDate() : String{
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(Calendar.getInstance().time)
    }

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

    fun showDatePicker(context: Context, editText: EditText) {
        val newCalendar = Calendar.getInstance()
        val dpd = DatePickerDialog(
            context,
            DatePickerDialog.OnDateSetListener { view, year, monthOfYear, dayOfMonth ->
                val newDate = Calendar.getInstance()
                newDate.set(year, monthOfYear, dayOfMonth)
                editText.setText(DateTimeHelper.dateFormatDefaultReverse.format(newDate.time))
            },
            newCalendar.get(Calendar.YEAR),
            newCalendar.get(Calendar.MONTH),
            newCalendar.get(Calendar.DAY_OF_MONTH)
        )
        dpd.show()
    }

    fun showTimePicker(context: Context, editText: EditText){

        val cal = Calendar.getInstance()

        val timeSetListener = TimePickerDialog.OnTimeSetListener { timePicker, hour, minute ->
            cal.set(Calendar.HOUR_OF_DAY, hour)
            cal.set(Calendar.MINUTE, minute)

            editText.setText(SimpleDateFormat("HH:mm", Locale.getDefault()).format(cal.time))
        }

        editText.setOnClickListener {
            TimePickerDialog(
                context, timeSetListener, cal.get(Calendar.HOUR_OF_DAY), cal.get(
                    Calendar.MINUTE
                ), true
            ).show()
        }
    }

    fun generateBulan(kodeBulan: String) : String{
        return when(kodeBulan){
            "01" -> "Jan"
            "02" -> "Feb"
            "03" -> "Mar"
            "04" -> "Apr"
            "05" -> "Mei"
            "06" -> "Jun"
            "07" -> "Jul"
            "08" -> "Aug"
            "09" -> "Sep"
            "10" -> "Okt"
            "11" -> "Nov"
            else -> "Des"
        }
    }

    fun generateStatusWawancara(status: String) : String{
        return when(status){
            "-1" -> "Ditolak"
            "1" -> "Akan Hadir"
            else -> "Ganti Jadwal"
        }
    }

    fun generateStatusLamaran(status: String) : String{
        return when(status){
            "-1" -> "Lamaran ditolak"
            "0" -> "Lamaran dibatalkan"
            "1" -> "Lamaran terkirim"
            "2" -> "Lamaran ditandai"
            "3" -> "Diundang wawancara"
            "4" -> "Diundang tes"
            else -> "Direkrut"
        }
    }

    fun snackBar(context: Context, view: View, message: String){
        val snackBar: Snackbar = Snackbar.make(view, message, Snackbar.LENGTH_INDEFINITE)
        val snackbarView = snackBar.view
        snackbarView.setBackgroundColor(ContextCompat.getColor(context, R.color.colorPrimary))
        val textView = snackbarView.findViewById<View>(R.id.snackbar_text) as TextView
        textView.setTextColor(ContextCompat.getColor(context, R.color.md_white_1000))
        snackBar.setActionTextColor(ContextCompat.getColor(context, R.color.md_white_1000))
        snackBar.setAction("Ok") {
            snackBar.dismiss()
        }
        snackBar.show()
    }

    fun enableGroupView(view: View, enabled: Boolean) {
        view.isEnabled = enabled
        if (view is ViewGroup) {
            for (idx in 0 until view.childCount) {
                enableGroupView(view.getChildAt(idx), enabled)
            }
        }
    }

    fun logout(context: Context, isLogout: Boolean) {
        UserSession.clearSession()

        if (isLogout){
            Toast.makeText(
                context,
                "Berhasil logout, silahkan login kembali",
                Toast.LENGTH_SHORT
            ).show()
        }else {
            Toast.makeText(
                context,
                "Sesi anda telah habis, silahkan login kembali",
                Toast.LENGTH_SHORT
            ).show()
        }
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).build()

        val googleSignInClient = GoogleSignIn.getClient(context, gso)
        googleSignInClient.signOut()
        val intent = Intent(context, OnBoardingActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        context.startActivity(intent)
    }
}