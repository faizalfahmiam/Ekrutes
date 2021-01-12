package com.talentamenjulang.ekrutes.industriui.mainindustri

import android.content.Intent
import android.os.Bundle
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.base.BaseActivity

/**
 * Created by Yudi Kurniyawan on 22/12/2020
 */
class MainIndustriActivity : BaseActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_industri_activity)
    }

    override fun onInit() {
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

}