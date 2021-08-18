package com.csdev.ekrutes.industriui.webviewtes

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Size
import android.view.View
import android.view.WindowManager
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.core.app.ActivityCompat
import androidx.lifecycle.Observer
import com.cottacush.android.hiddencam.HiddenCam
import com.cottacush.android.hiddencam.OnImageCapturedListener
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.FcmData
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.utils.*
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
        baseStorageFolder = File(getExternalFilesDir(null), "HiddenCam").apply {
            if (exists()) deleteRecursively()
            mkdir()
        }

        hiddenCam = HiddenCam(
            this, baseStorageFolder, this,
            targetResolution = Size(1080, 1920)
        )

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this, arrayOf(Manifest.permission.CAMERA),
                AppConstants.REQUESTCODEPERMISSION
            )
            return
        } else {
            hiddenCam.start()
            initWebview()
        }
    }


    private fun initIntent() {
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
        viewModel.detailTes.observe(this, Observer {
            if (it != null) {
                url = it.url
                initCamera()
            }
        })

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                logi(it)
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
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
            (con as WebviewTesActivity).hiddenCam.captureImage()
        }
    }

    override fun onStop() {
        super.onStop()
        hiddenCam.stop()
    }

    override fun onDestroy() {
        super.onDestroy()
        hiddenCam.destroy()
    }

    override fun onImageCaptureError(e: Throwable?) {
        logi("onImageCapture: Gagal Sending = "+e?.localizedMessage)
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