package com.csdev.ekrutes.industriui.webviewtes

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.webkit.JavascriptInterface
import androidx.constraintlayout.widget.ConstraintLayout
import com.csdev.ekrutes.R
import com.csdev.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.webview_tes_activity.*

/**
 * Created by Yudi Kurniyawan on 07/02/2021
 */
class WebviewTesActivity : BaseActivity(){

    private var url = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.webview_tes_activity)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )

    }

    override fun onInit() {
        initIntent()
        initWebview()
    }

    private fun initIntent(){
        url = intent.getStringExtra("url") as String
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun initWebview(){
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

        wv_tes.addJavascriptInterface(
            JavaScriptInterface(this),
            "WebviewInterface"
        )


    }

    internal class JavaScriptInterface(contex: Context) {
        var con = contex
        @JavascriptInterface
        fun exitWebview() {
            (con as Activity).finish()
        }
    }

}