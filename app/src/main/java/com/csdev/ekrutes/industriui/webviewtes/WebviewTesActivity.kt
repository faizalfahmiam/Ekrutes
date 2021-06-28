package com.csdev.ekrutes.industriui.webviewtes

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.lifecycle.Observer
import com.androidhiddencamera.CameraConfig
import com.androidhiddencamera.CameraError
import com.androidhiddencamera.HiddenCameraActivity
import com.androidhiddencamera.HiddenCameraUtils
import com.androidhiddencamera.config.CameraFacing
import com.androidhiddencamera.config.CameraImageFormat
import com.androidhiddencamera.config.CameraResolution
import com.androidhiddencamera.config.CameraRotation
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.FcmData
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.utils.*
import com.csdev.ekrutes.utils.ext.logi
import com.google.gson.Gson
import kotlinx.android.synthetic.main.webview_tes_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel
import java.io.File

/**
 * Created by Yudi Kurniyawan on 07/02/2021
 */
class WebviewTesActivity : HiddenCameraActivity() {

    private val viewModel by viewModel<WebviewViewModel>()

    private var url = ""
    private var idSesi: String? = null
    private lateinit var cameraConfig: CameraConfig

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.webview_tes_activity)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
        initViewModel()
        initIntent()
    }

    private fun initCamera() {
        cameraConfig = CameraConfig()
            .getBuilder(this)
            .setCameraFacing(CameraFacing.FRONT_FACING_CAMERA)
            .setCameraResolution(CameraResolution.HIGH_RESOLUTION)
            .setImageFormat(CameraImageFormat.FORMAT_JPEG)
            .setImageRotation(CameraRotation.ROTATION_270)
            .build()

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
            startCamera(cameraConfig)
            onInit()
        }
    }

    private fun onInit() {
        initWebview()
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

    override fun onImageCapture(imageFile: File) {
        if (idSesi != null) {

            val compressFile: File? = Compressors.compressImageFile(this, imageFile)


            if (compressFile != null) {

                viewModel.postCaptureTest(idSesi as String, compressFile)
            } else {
                Log.d("CaptureTes", "onImageCapture: Gagal Sending")
            }

        }
    }

    override fun onCameraError(errorCode: Int) {
        when (errorCode) {
            CameraError.ERROR_CAMERA_OPEN_FAILED -> {
                logi("onCameraError: Butuh izin camera")
            }
            CameraError.ERROR_IMAGE_WRITE_FAILED -> {
                Toast.makeText(
                    this,
                    "File tidak tersimpan, silahkan cek izin penyimpanan file dalam pengaturan aplikasi.",
                    Toast.LENGTH_LONG
                ).show()
            }
            CameraError.ERROR_CAMERA_PERMISSION_NOT_AVAILABLE -> {
                Toast.makeText(
                    this,
                    "Camera tidak dapat dibuka, silahkan cek izin penggunaan camera dalam pengaturan aplikasi",
                    Toast.LENGTH_LONG
                ).show()
            }
            CameraError.ERROR_DOES_NOT_HAVE_OVERDRAW_PERMISSION -> {
                HiddenCameraUtils.openDrawOverPermissionSetting(this)
            }
            CameraError.ERROR_DOES_NOT_HAVE_FRONT_CAMERA -> {
                Toast.makeText(
                    this,
                    "Your device does not have front camera.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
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
            (con as WebviewTesActivity).takePicture()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        stopCamera()
    }

}