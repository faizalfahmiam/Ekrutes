package com.csdev.ekrutes.industriui.jobtalent

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.widget.Toast
import com.csdev.ekrutes.R
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import com.google.zxing.Result
import kotlinx.android.synthetic.main.activity_qr_scan.*
import me.dm7.barcodescanner.zxing.ZXingScannerView

class QrScanActivity : BaseActivity(), ZXingScannerView.ResultHandler {

    private lateinit var mScannerView: ZXingScannerView
    private var urlLamaran = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_qr_scan)
    }

    override fun onInit() {
        initScannerView()
    }

    private fun initScannerView() {
        mScannerView = ZXingScannerView(this)
        mScannerView.setAutoFocus(true)
        mScannerView.setResultHandler(this)
        frame_layout_camera.addView(mScannerView)
    }

    override fun onStart() {
        mScannerView.startCamera()
        doRequestPermission()
        super.onStart()
    }

    override fun onResume() {
        super.onResume()
        mScannerView.setResultHandler(this)
        mScannerView.startCamera()
    }

    private fun doRequestPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(arrayOf(Manifest.permission.CAMERA), 100)
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        when (requestCode) {
            100 -> {
                initScannerView()
            }
            else -> {
                /* nothing to do in here */
            }
        }
    }

    override fun onPause() {
        mScannerView.stopCamera()
        super.onPause()
    }

    override fun handleResult(rawResult: Result?) {
        urlLamaran = rawResult?.text as String
        if (urlLamaran.isNotEmpty()) {
            val splitUrl = urlLamaran.split("/detail/")
            if (splitUrl.isNotEmpty()) {
                try {
                    val intent = Intent(this, DetaiLowonganActivity::class.java)
                    intent.putExtra("id_lowongan", splitUrl[1].toInt())
                    intent.putExtra("is_hide", false)
                    startActivity(intent)
                }catch (e: Exception){
                    Toast.makeText(this, "QR tidak dikenali", Toast.LENGTH_SHORT).show()
                    resumeCamera()
                }
            }else{
                Toast.makeText(this, "QR tidak dikenali", Toast.LENGTH_SHORT).show()
            }
        }else {
            resumeCamera()
        }
    }

    private fun resumeCamera() {
        val handler = Handler()
        handler.postDelayed({
            mScannerView.resumeCameraPreview(this)
        }, 2000)
    }


}
