package com.csdev.ekrutes.industriui.webviewtes

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.util.Size
import android.view.View
import android.view.WindowManager
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.core.app.ActivityCompat
import com.cottacush.android.hiddencam.HiddenCam
import com.cottacush.android.hiddencam.OnImageCapturedListener
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.FcmData
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.di.repositoryModule
import com.csdev.ekrutes.utils.AppConstants
import com.csdev.ekrutes.utils.Compressors
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.logi
import com.google.gson.Gson
import kotlinx.android.synthetic.main.webview_tes_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel
import java.io.File

/**
 * Created by Yudi Kurniyawan on 07/02/2021
 */
class WebviewTesActivity : BaseActivity(), OnImageCapturedListener {

    private lateinit var hiddenCam: HiddenCam
    private lateinit var baseStorageFolder: File
    private val viewModel by viewModel<WebviewViewModel>()
    private var url = ""
    private var idSesi: String? = null
    private var type: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.webview_tes_activity)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
    }

    override fun onInit() {
        initIntent()
        initViewModel()
    }

    private fun initCamera() {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) + ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            ) + ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.READ_EXTERNAL_STORAGE
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE,
                    Manifest.permission.READ_EXTERNAL_STORAGE
                ),
                AppConstants.REQUESTCODEPERMISSION
            )
            return
        } else {
            baseStorageFolder = File(getExternalFilesDir(null), "HiddenCam").apply {
                if (exists()) deleteRecursively()
                mkdir()
            }

            hiddenCam = HiddenCam(
                this, baseStorageFolder, this,
                targetResolution = Size(1080, 1920)
            )

            hiddenCam.start()

            initWebview()
        }
    }


    private fun initIntent() {
        type =  intent.getStringExtra("type")
        Log.e("tipe", type.toString())
        if(type == null){
            idSesi = intent.getStringExtra("idSesi")
            if (idSesi != null) {
                viewModel.getDetailTest(idSesi as String)
            } else {
                val extras = intent.extras
                if (extras != null) {
                    val fcmData = Gson().fromJson(extras.getString("datafcm"), FcmData::class.java)
                    idSesi = fcmData.idDetail
                    viewModel.getDetailTest(idSesi as String)
                }
            }
        }
        else{
            viewModel.getToken()
        }
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun initWebview() {
        wv_tes.clearCache(true)
        wv_tes.settings.loadsImagesAutomatically = true
        wv_tes.settings.domStorageEnabled = true
        wv_tes.settings.setSupportZoom(true)
        wv_tes.setInitialScale(1)
        wv_tes.settings.loadWithOverviewMode = true
        wv_tes.settings.useWideViewPort = true
        wv_tes.settings.builtInZoomControls = true
        wv_tes.settings.displayZoomControls = false
        wv_tes.scrollBarStyle = View.SCROLLBARS_INSIDE_OVERLAY
        wv_tes.settings.javaScriptEnabled = true
        wv_tes.settings.javaScriptCanOpenWindowsAutomatically = true
        wv_tes.loadUrl("$url&mobile=true")

        wv_tes.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
                if (url != null) {
                    view?.loadUrl("$url&mobile=true")
                }
                return true
            }
        }

        wv_tes.addJavascriptInterface(
            JavaScriptInterface(this),
            "WebviewInterface"
        )

    }

    private fun initViewModel() {
        viewModel.token.observe(this, {
            if (it != null) {
                url = intent.getStringExtra("url").toString()
                val uri: Uri = Uri.parse(url)
                val token: String = uri.lastPathSegment.toString()
                Log.e("token",token)
                Log.e("token1",it)
                Log.e("url",url)
                if (token == it ){
                    initCamera()
                }
                else{
                    Toast.makeText(this,"Maaf anda tidak diundang di sesi tes ini",Toast.LENGTH_LONG).show()
                    finish()
                }
            }
        })
        viewModel.detailTes.observe(this, {
            if (it != null) {
                url = it.url + "&mobile=true"
                Log.e("url",url)
                initCamera()
            }
        })

        viewModel.message.observe(this, {
            if (it.isNotEmpty()) {
                logi(it)
            }
        })

        viewModel.networkStateIndustri.observe(this, {
            when (it) {
                NetworkState.LOADING -> {

                }
                NetworkState.SUCCESS -> {

                }
                NetworkState.FAILED -> {

                }
                NetworkState.ERROR -> {

                }
                else -> {

                }
            }
        })
    }

    internal class JavaScriptInterface(contex: Context) {
        var con = contex

        @JavascriptInterface
        fun exitWebview() {
            val intent = Intent()
            (con as Activity).setResult(RESULT_OK, intent)
            (con as Activity).finish()
        }

        @JavascriptInterface
        fun screenCapture() {
            try {
                (con as WebviewTesActivity).hiddenCam.captureImage()
            } catch (e: Exception) {
                logi("hiddenCam Capture" + e.localizedMessage)
            }
        }
    }

    override fun onStop() {
        super.onStop()
        try {
            hiddenCam.stop()
        } catch (e: Exception) {
            logi("hiddenCam Stop" + e.localizedMessage)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            hiddenCam.destroy()
        } catch (e: Exception) {
            logi("hiddenCam Destroy" + e.localizedMessage)
        }
    }

    override fun onImageCaptureError(e: Throwable?) {
        logi("onImageCapture: Gagal Sending = " + e?.localizedMessage)
    }

    override fun onImageCaptured(image: File) {
        if (idSesi != null) {

            val compressFile: File? = Compressors.compressImageFile(this, image)
            if (compressFile != null) {

                viewModel.postCaptureTest(idSesi as String, compressFile)
            } else {
                logi("onImageCapture: Gagal Sending")
            }

        }
    }

}