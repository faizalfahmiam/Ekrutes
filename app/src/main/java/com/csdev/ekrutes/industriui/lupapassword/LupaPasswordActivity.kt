package com.csdev.ekrutes.industriui.lupapassword

import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.lifecycle.Observer
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.bottom_sheet_login_talent.*
import kotlinx.android.synthetic.main.bottom_sheet_login_talent.et_email
import kotlinx.android.synthetic.main.lupa_password_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 20/02/2021
 */
class LupaPasswordActivity : BaseActivity() {

    private val viewModel by viewModel<OnBoardingViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.lupa_password_activity)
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
                }
                NetworkState.FAILED -> {
                    dismissProgressDialog()
                    et_email.setText("")
                }
                NetworkState.ERROR -> {
                    dismissProgressDialog()
                    et_email.setText("")
                }
                else -> {

                }
            }
        })
    }

    private fun initClick() {
        btn_kirim_permintaan.setOnClickListener {
            val email = et_email.text.toString().trim()
            if (email.isEmpty()){
                Toast.makeText(this, "Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Format email salah", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.postLupaPassword(email)
        }

        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

}