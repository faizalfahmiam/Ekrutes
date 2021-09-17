package com.csdev.ekrutes.industriui.resetpas

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.webkit.WebView
import android.webkit.WebViewClient
import com.csdev.ekrutes.R
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.reset_password_activity.*
import kotlinx.android.synthetic.main.webview_tes_activity.*


class ResetPasswordActivity : BaseActivity() {

    private var url = ""
    override fun onInit() {
        initWebview()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.reset_password_activity)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
    }
    @SuppressLint("SetJavaScriptEnabled")
    private fun initWebview() {
        val intent = intent
        url = intent.getStringExtra("url")!!
        wv_reset.clearCache(true)
        wv_reset.settings.loadsImagesAutomatically = true
        wv_reset.settings.domStorageEnabled = true
        wv_reset.settings.setSupportZoom(true)
        wv_reset.setInitialScale(1)
        wv_reset.settings.loadWithOverviewMode = true
        wv_reset.settings.useWideViewPort = true
        wv_reset.settings.builtInZoomControls = true
        wv_reset.settings.displayZoomControls = false
        wv_reset.scrollBarStyle = View.SCROLLBARS_INSIDE_OVERLAY
        wv_reset.settings.javaScriptEnabled = true
        wv_reset.settings.javaScriptCanOpenWindowsAutomatically = true
        wv_reset.loadUrl(url)

        wv_reset.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
                if (url != null) {
                    view?.loadUrl(url)
                }
                return true
            }
        }

        wv_reset.addJavascriptInterface(
            WebviewTesActivity.JavaScriptInterface(this),
            "WebviewInterface"
        )

    }

}