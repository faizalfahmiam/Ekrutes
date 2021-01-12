package com.talentamenjulang.ekrutes.generalui.onboarding

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.*
import io.reactivex.disposables.CompositeDisposable
import kotlinx.android.synthetic.main.bottom_sheet_login_talent.*
import kotlinx.android.synthetic.main.onboarding_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 22/12/2020
 */
class OnBoardingActivity : BaseActivity() {

    private val viewModel by viewModel<OnBoardingViewModel>()
    lateinit var bottomSheetBehavior: BottomSheetBehavior<*>
    private val compositeDisposable by lazy { CompositeDisposable() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.onboarding_activity)
    }

    override fun onInit() {
        initViewModel()
        initBottomSheet()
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
                    startActivityWithFade(this, MainIndustriActivity::class.java)
                    finish()
                }
                NetworkState.FAILED -> {
                    dismissProgressDialog()
                    et_password.setText("")
                }
                NetworkState.ERROR -> {
                    dismissProgressDialog()
                    et_password.setText("")
                }
                else -> {

                }
            }
        })

    }

    private fun initClick() {
        btn_buatakun.setOnClickListener {

        }

        btn_login.setOnClickListener {
            bottomSheetBehavior.expand(compositeDisposable)
        }

        btn_masuk.setOnClickListener {
            postLoginTalent()
        }
    }

    private fun initBottomSheet() {
        bottomSheetBehavior = BottomSheetBehavior.from(cl_bottomsheet)
        bottomSheetBehavior.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onSlide(p0: View, p1: Float) {
            }

            @SuppressLint("SwitchIntDef")
            override fun onStateChanged(p0: View, p1: Int) {
                when (p1) {
                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        bottomSheetBehavior.hide()
                    }
                }
            }

        })
        bottomSheetBehavior.hide()
    }

    private fun postLoginTalent() {
        val email = et_email.text.toString()
        val password = et_password.text.toString()

        if (email.isEmpty()) {
            Toast.makeText(this, "Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Password tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        viewModel.postLoginTalent(email, password)

    }

}