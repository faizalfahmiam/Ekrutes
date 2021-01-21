package com.talentamenjulang.ekrutes.industriui.mainindustri

import android.content.Intent
import android.os.Bundle
import android.transition.AutoTransition
import android.transition.TransitionManager
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.ProfileTalent
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.doExitApp
import kotlinx.android.synthetic.main.main_industri_activity.*
import kotlinx.android.synthetic.main.side_menu_talent.*

/**
 * Created by Yudi Kurniyawan on 22/12/2020
 */
class MainIndustriActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_industri_activity)
    }

    override fun onInit() {
        handleBackPressed()
        initClick()
        refreshHomeTalent()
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
    }
}