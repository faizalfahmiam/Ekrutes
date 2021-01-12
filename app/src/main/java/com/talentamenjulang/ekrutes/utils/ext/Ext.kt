package com.talentamenjulang.ekrutes.utils.ext

import android.app.Activity
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.talentamenjulang.ekrutes.BuildConfig
import com.talentamenjulang.ekrutes.R
import timber.log.Timber

/**
 * Created by Yudi Kurniyawan on 27/09/2020
 */
private var exitTime: Long = 0

/** The loading progress dialog object */
var progressDialog: ProgressDialog? = null

fun startActivityWithFade(activity: Activity, clazz: Class<*>) {
    activity.startActivity(Intent(activity, clazz))
    activity.overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
}

fun doExitApp(activity: Activity) {
    if (System.currentTimeMillis() - exitTime > 2000) {
        Toast.makeText(activity, "Sentuh sekali lagi untuk keluar aplikasi", Toast.LENGTH_SHORT).show()
        exitTime = System.currentTimeMillis()
    } else {
        activity.finish()
    }
}

fun Context.toast(msg: String?) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()

fun logi(pesan: String?) = Timber.tag("LOGD").d("Message : $pesan")

fun loge(pesan: String?) = Timber.tag("LOGE").e("Message : $pesan")

fun logw(pesan: String?) = Timber.tag("LOGW").e("Message : $pesan")

/**
 * Shows a loading progress dialog.
 * @param context the context
 * @param message the dialog message string
 * @param onBackPressListener the back button press listener when loading is shown
 */
fun showProgressDialog(context: Context, message: String) {
    dismissProgressDialog()
    progressDialog = ProgressDialog(context)
    progressDialog!!.setMessage(message)
    progressDialog!!.setCancelable(false)
    if (context is Activity && !context.isFinishing) progressDialog!!.show()
}

/** Hides the currently shown loading progress dialog */
fun dismissProgressDialog() {
    if (progressDialog != null && progressDialog!!.isShowing) {
        progressDialog!!.dismiss()
        progressDialog = null
    }
}

/** makes visible a view. */
fun View.visible() {
    visibility = View.VISIBLE
}

/** makes gone a view. */
fun View.gone() {
    visibility = View.GONE
}

fun baseUrl(): String = BuildConfig.M_API_URL

fun Context.color(resource: Int): Int {
    return ContextCompat.getColor(this, resource)
}

fun Fragment.color(resource: Int): Int {
    context?.let {
        return ContextCompat.getColor(it, resource)
    }
    return 0
}

fun getStatusBarHeight(context: Context): Int {
    var result = 0
    val resourceId = context.resources.getIdentifier("status_bar_height", "dimen", "android")
    if (resourceId > 0) {
        result = context.resources.getDimensionPixelSize(resourceId)
    }
    return result
}