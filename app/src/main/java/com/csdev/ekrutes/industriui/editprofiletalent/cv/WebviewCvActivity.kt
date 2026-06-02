package com.csdev.ekrutes.industriui.editprofiletalent.cv

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.webkit.JavascriptInterface
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.lifecycle.Observer
import com.csdev.ekrutes.R
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.csdev.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.webview_cv_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel


/**
 * Created By Yudi kurniyawan on 6/2/21.
 */
class WebviewCvActivity : BaseActivity() {

    private val viewModel by viewModel<EditProfileTalentViewModel>()
    private var mUploadMessage: ValueCallback<Uri>? = null
    private val FILECHOOSER_RESULTCODE = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.webview_cv_activity)
    }

    override fun onInit() {
        initData()
        initViewModel()
    }

    private fun initData(){
        viewModel.getToken()
    }

    private fun initViewModel(){
        viewModel.token.observe(this, Observer {
            initWebview(it)
        })
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun initWebview(token: String){
        wv_cv.settings.loadsImagesAutomatically = true
        wv_cv.settings.domStorageEnabled = true
        wv_cv.settings.setSupportZoom(true)
        wv_cv.setInitialScale(1)
        wv_cv.settings.loadWithOverviewMode = true
        wv_cv.settings.useWideViewPort = true
        wv_cv.settings.builtInZoomControls = true
        wv_cv.settings.displayZoomControls = false
        wv_cv.scrollBarStyle = View.SCROLLBARS_INSIDE_OVERLAY
        wv_cv.settings.javaScriptEnabled = true
        wv_cv.settings.javaScriptCanOpenWindowsAutomatically = true
        wv_cv.settings.allowFileAccess = true
        wv_cv.settings.allowContentAccess = true
        wv_cv.loadUrl("https://talent.ekrutes.id/mobile/uploadcv?token=$token")
        wv_cv.webViewClient = WebViewClient()
        wv_cv.webChromeClient = object : WebChromeClient() {
            //The undocumented magic method override
            //Eclipse will swear at you if you try to put @Override here
            // For Android 3.0+
            fun openFileChooser(uploadMsg: ValueCallback<Uri>) {
                mUploadMessage = uploadMsg
                val i = Intent(Intent.ACTION_GET_CONTENT)
                i.addCategory(Intent.CATEGORY_OPENABLE)
                i.type = "image/*"
                this@WebviewCvActivity.startActivityForResult(
                    Intent.createChooser(i, "File Chooser"),
                    FILECHOOSER_RESULTCODE
                )
            }

            // For Android 3.0+
            fun openFileChooser(
                uploadMsg: ValueCallback<*>,
                acceptType: String?
            ) {
                val i = Intent(Intent.ACTION_GET_CONTENT)
                i.addCategory(Intent.CATEGORY_OPENABLE)
                i.type = "*/*"
                this@WebviewCvActivity.startActivityForResult(
                    Intent.createChooser(i, "File Browser"),
                    FILECHOOSER_RESULTCODE
                )
            }

            //For Android 4.1
            fun openFileChooser(
                uploadMsg: ValueCallback<Uri?>,
                acceptType: String?,
                capture: String?
            ) {
                val i = Intent(Intent.ACTION_GET_CONTENT)
                i.addCategory(Intent.CATEGORY_OPENABLE)
                i.type = "image/*"
                this@WebviewCvActivity.startActivityForResult(
                    Intent.createChooser(i, "File Chooser"),
                    FILECHOOSER_RESULTCODE
                )
            }
        }
        wv_cv.addJavascriptInterface(
            JavaScriptInterface(this),
            "WebviewInterface"
        )

    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == FILECHOOSER_RESULTCODE) {
            if (null == mUploadMessage) return
            val result =
                if (intent == null || resultCode != Activity.RESULT_OK) null else intent.data
            mUploadMessage!!.onReceiveValue(result)
            mUploadMessage = null
        }
    }

    internal class JavaScriptInterface(contex: Context) {
        var con = contex
        @JavascriptInterface
        fun exitWebview() {
            Toast.makeText(con, "Upload cv berhasil", Toast.LENGTH_SHORT).show()
            (con as Activity).finish()
        }
    }

}