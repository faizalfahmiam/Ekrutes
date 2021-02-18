package com.csdev.ekrutes.industriui.mainindustri

import android.content.Intent
import android.os.Bundle
import android.transition.AutoTransition
import android.transition.TransitionManager
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.lifecycle.Observer
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentActivity
import com.csdev.ekrutes.utils.Helper.logout
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.doExitApp
import com.csdev.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.home_talent_fragment.*
import kotlinx.android.synthetic.main.main_industri_activity.*
import kotlinx.android.synthetic.main.side_menu_talent.*
import kotlinx.android.synthetic.main.side_menu_talent.tv_nama
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 22/12/2020
 */
class MainIndustriActivity : BaseActivity() {

    private val viewModel by viewModel<OnBoardingViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_industri_activity)
    }

    override fun onInit() {
        initViewModel()
        handleBackPressed()
        initClick()
    }

    private fun initData(){
        viewModel.getName()
        viewModel.getFoto()
    }

    private fun initViewModel(){
        viewModel.name.observe(this, Observer {
            if (it.isNotEmpty()){
                tv_nama.text = it
            }
        })

        viewModel.foto.observe(this, Observer {
            if (it.isNotEmpty()){
                Glide.with(this).load(it).into(cv_user)
            }
        })
    }

    fun refreshHomeTalent() {
        val intent = Intent("hometalent")
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
    }

    fun refreshJobTalent() {
        val intent = Intent("jobtalent")
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
    }

    fun refreshTestTalent() {
        val intent = Intent("testtalent")
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
    }

    fun initMenuTalent() {
        if (cl_menu_talent.visibility == View.VISIBLE) {
            TransitionManager.beginDelayedTransition(cl_menu_talent, AutoTransition())
            TransitionManager.beginDelayedTransition(ll_transparant, AutoTransition())
            ll_transparant.visibility = View.GONE
            cl_menu_talent.visibility = View.GONE
        } else {
            TransitionManager.beginDelayedTransition(cl_menu_talent, AutoTransition())
            TransitionManager.beginDelayedTransition(ll_transparant, AutoTransition())
            ll_transparant.visibility = View.VISIBLE
            cl_menu_talent.visibility = View.VISIBLE
        }
    }

    private fun initClick() {
        ll_transparant.setOnClickListener {
            if (cl_menu_talent.visibility == View.VISIBLE) {
                TransitionManager.beginDelayedTransition(cl_menu_talent, AutoTransition())
                TransitionManager.beginDelayedTransition(ll_transparant, AutoTransition())
                ll_transparant.visibility = View.GONE
                cl_menu_talent.visibility = View.GONE
            }
        }
        cv_user.setOnClickListener {
            startActivityWithFade(this,EditProfileTalentActivity::class.java)
        }

        tv_nama.setOnClickListener {
            startActivityWithFade(this,EditProfileTalentActivity::class.java)
        }

        cl_pointsaya.setOnClickListener {
            Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()
        }

        cl_pengaturan.setOnClickListener {
            Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()
        }

        cl_undang.setOnClickListener {
            Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()
        }

        cl_bantuan.setOnClickListener {
            Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()
        }

        cl_infoapp.setOnClickListener {
            Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()
        }

        cl_keluar.setOnClickListener {
            logout(this)
        }
    }

    private fun handleBackPressed() {
        val onBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                doExitApp(this@MainIndustriActivity)
            }
        }
        onBackPressedDispatcher.addCallback(this, onBackPressedCallback)
    }

    override fun onResume() {
        super.onResume()
        initData()
    }
}