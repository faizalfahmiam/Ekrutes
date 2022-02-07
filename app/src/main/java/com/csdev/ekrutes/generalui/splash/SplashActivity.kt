package com.csdev.ekrutes.generalui.splash

import android.Manifest
import android.os.Bundle
import com.karumi.dexter.Dexter
import com.karumi.dexter.MultiplePermissionsReport
import com.karumi.dexter.PermissionToken
import com.karumi.dexter.listener.PermissionRequest
import com.karumi.dexter.listener.multi.MultiplePermissionsListener
import com.csdev.ekrutes.R
import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.csdev.ekrutes.utils.AppConstants
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.*
import io.reactivex.disposables.CompositeDisposable
import org.koin.androidx.viewmodel.ext.android.viewModel

class SplashActivity : BaseActivity() {

    private val viewModel by viewModel<SplashViewModel>()
    private val compositeDisposable = CompositeDisposable()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.splash_activity)
    }

    override fun onInit() {
        viewModel.getToken()
        viewModel.getIsCompany()
        initPermission()
    }

    private fun initPermission() {
        Dexter.withActivity(this)
            .withPermissions(
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.CAMERA
            )
            .withListener(object : MultiplePermissionsListener {

                override fun onPermissionsChecked(report: MultiplePermissionsReport) {
                    if (report.areAllPermissionsGranted()) {
                        observe(viewModel.token) {
                            compositeDisposable.delay(AppConstants.SPLASH_TIME_MILLISECOND) {
                                if (it.isEmpty()) {
                                    initBoarding()
                                } else {
                                    initMain()
                                }
                            }
                        }
                    }
                    if (report.isAnyPermissionPermanentlyDenied) {
                        logi("All permission permanently denied")
                    }
                }

                override fun onPermissionRationaleShouldBeShown(
                    permissions: List<PermissionRequest>,
                    token: PermissionToken
                ) {
                    for (p in permissions) {
                        logi("Permission" + p.name.toString())
                    }
                    token.continuePermissionRequest()
                }

            })
            .onSameThread()
            .check()
    }

    private fun initBoarding() {
        startActivityWithFade(this, OnBoardingActivity::class.java)
        finish()
    }

    private fun initMain() {
        observe(viewModel.isCompany) {
            if (it){
                startActivityWithFade(this, MainIndustriActivity::class.java)
                finish()
            }else{
                toast("SISWA PAGE")
            }
        }

    }

}