package com.talentamenjulang.ekrutes.industriui.registertalent

import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.lifecycle.Observer
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.generalui.onboarding.OnBoardingActivity
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.register_talent_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 13/01/2021
 */
class RegisterTalentActivity : BaseActivity() {

    private val viewModel by viewModel<RegisterTalentViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.register_talent_activity)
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
                    startActivityWithFade(this, OnBoardingActivity::class.java)
                }
                NetworkState.FAILED -> {
                    dismissProgressDialog()
                }
                NetworkState.ERROR -> {
                    dismissProgressDialog()
                }
                else -> {

                }
            }
        })
    }

    private fun initClick() {
        btn_buatakun.setOnClickListener {
            registerTalent()
        }
    }

    private fun registerTalent() {
        val namadepan = et_namadepan.text.toString().trim()
        val namabelakang = et_namabelakang.text.toString().trim()
        val telepon = et_nohp.text.toString().trim()
        val email = et_email.text.toString().trim()
        val password = et_password.text.toString().trim()

        if (namadepan.isEmpty()) {
            Toast.makeText(this, "Nama depan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (namabelakang.isEmpty()) {
            Toast.makeText(this, "Nama belakang tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (telepon.isEmpty()) {
            Toast.makeText(this, "No telepon tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (email.isEmpty()) {
            Toast.makeText(this, "Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Format email salah", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Password tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.length < 6) {
            Toast.makeText(this, "Password tidak boleh kurang dari 6 karakter", Toast.LENGTH_SHORT)
                .show()
            return
        }

        viewModel.postRegisterTalent(namadepan, namabelakang, telepon, email, password)

    }

}