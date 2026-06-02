package com.csdev.ekrutes.industriui.registertalent

import android.annotation.SuppressLint
import android.app.Dialog
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.util.Patterns
import android.view.MotionEvent
import android.view.View
import android.view.Window
import android.webkit.WebView
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.Observer
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import com.csdev.ekrutes.utils.ValidationHelper.isValidEmail
import com.csdev.ekrutes.utils.ValidationHelper.isValidNama
import com.csdev.ekrutes.utils.ValidationHelper.isValidNewPassword
import com.csdev.ekrutes.utils.ValidationHelper.isValidTelepon
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.csdev.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.bottom_sheet_login_talent.*
import kotlinx.android.synthetic.main.register_talent_activity.*
import kotlinx.android.synthetic.main.register_talent_activity.et_email
import kotlinx.android.synthetic.main.register_talent_activity.et_password
import kotlinx.android.synthetic.main.webview_tes_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 13/01/2021
 */
class RegisterTalentActivity : BaseActivity() {

    private val viewModel by viewModel<RegisterTalentViewModel>()
    private var showpass : Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.register_talent_activity)
    }

    override fun onInit() {
        initViewModel()
        initClick()
    }

    private fun initViewModel() {

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(this, getString(R.string.str_menuunggu))
                }
                NetworkState.SUCCESS -> {
                    dismissProgressDialog()
                    finish()
                    startActivityWithFade(this, OnBoardingActivity::class.java)
                }
                NetworkState.FAILED -> {
                    dismissProgressDialog()
                }
                NetworkState.ERROR -> {
                    dismissProgressDialog()
                }
                else -> {

                }
            }
        })
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun initClick() {
        btn_buatakun.setOnClickListener {
            registerTalent()
        }

        et_password.setOnTouchListener { _, motionEvent ->
            val drawableRight = 2
            if(motionEvent.action == MotionEvent.ACTION_UP) {
                if((motionEvent.rawX +et_password.paddingRight) >= (et_password.right - et_password.compoundDrawables[drawableRight].bounds.width())) {
                    if (showpass){
                        showpass = false
                        et_password.transformationMethod = PasswordTransformationMethod()
                    }else{
                        showpass = true
                        et_password.transformationMethod = null
                    }
                    return@setOnTouchListener true
                }
            }
            return@setOnTouchListener false
        }
        cb_privasi.setOnClickListener {
            btn_buatakun.isEnabled = cb_privasi.isChecked
        }
        tv_tx_privacy.setOnClickListener {
            showDialog()
        }
    }

    private fun registerTalent() {
        val namadepan = et_namadepan.text.toString().trim()
        val namabelakang = et_namabelakang.text.toString().trim()
        val telepon = et_nohp.text.toString().trim()
        val email = et_email.text.toString().trim()
        val password = et_password.text.toString().trim()

        if (namadepan.isEmpty()) {
            Toast.makeText(this, "Nama depan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isValidNama(namadepan)){
            Toast.makeText(this, "Nama depan hanya boleh menggunakan huruf", Toast.LENGTH_SHORT).show()
            return
        }

        if (namabelakang.isEmpty()) {
            Toast.makeText(this, "Nama belakang tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isValidNama(namabelakang)){
            Toast.makeText(this, "Nama belakang hanya boleh menggunakan huruf", Toast.LENGTH_SHORT).show()
            return
        }

        if (telepon.isEmpty()) {
            Toast.makeText(this, "No telepon tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (telepon.length < 9) {
            Toast.makeText(this, "No. Telepon tidak boleh kurang dari 9 karakter", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isValidTelepon(telepon)) {
            Toast.makeText(this, "No. Telepon tidak valid", Toast.LENGTH_SHORT).show()
            return
        }

        if (email.isEmpty()) {
            Toast.makeText(this, "Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isValidEmail(email)) {
            Toast.makeText(this, "Format email salah", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Password tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.length < 8) {
            Toast.makeText(this, "Password tidak boleh kurang dari 8 karakter", Toast.LENGTH_SHORT)
                .show()
            return
        }

        if (password.length > 20) {
            Toast.makeText(this, "Password tidak boleh lebih dari 20 karakter", Toast.LENGTH_SHORT)
                .show()
            return
        }

        /*if (!isValidNewPassword(password)){
            Toast.makeText(this, "Password harus mengandung angka, simbol, huruf kecil dan kapital", Toast.LENGTH_SHORT).show()
            return
        }*/

        viewModel.postRegisterTalent(namadepan, namabelakang, telepon, email, password)

    }
    private fun showDialog() {
        val dialog = Dialog(this,android.R.style.Theme_Black_NoTitleBar_Fullscreen)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.custom_layout_privacy)
        val yesBtn = dialog.findViewById(R.id.tv_ok) as TextView
        val wv_privacy = dialog.findViewById(R.id.wv_privacy) as WebView
        val url = "https://ekrutes.id/user/privacy.html"
        initWebview(wv_privacy,url)
        yesBtn.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()

    }
    private fun initWebview(wv_privacy: WebView, url: String){
        wv_privacy.settings.loadsImagesAutomatically = true
        wv_privacy.settings.domStorageEnabled = true
        wv_privacy.settings.setSupportZoom(true)
        wv_privacy.setInitialScale(1)
        wv_privacy.settings.loadWithOverviewMode = true
        wv_privacy.settings.useWideViewPort = true
        wv_privacy.settings.builtInZoomControls = true
        wv_privacy.settings.displayZoomControls = false
        wv_privacy.scrollBarStyle = View.SCROLLBARS_INSIDE_OVERLAY
        wv_privacy.settings.javaScriptEnabled = true
        wv_privacy.settings.javaScriptCanOpenWindowsAutomatically = true
        wv_privacy.loadUrl("https://ekrutes.id/user/privacy.html?device=mobile")
        wv_privacy.addJavascriptInterface(
            WebviewTesActivity.JavaScriptInterface(this),
            "WebviewInterface"
        )


    }
}