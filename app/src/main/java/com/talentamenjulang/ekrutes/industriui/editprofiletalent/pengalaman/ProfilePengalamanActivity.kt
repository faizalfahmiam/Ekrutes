package com.talentamenjulang.ekrutes.industriui.editprofiletalent.pengalaman

import android.os.Bundle
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.profile_pengalaman_activity.*

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfilePengalamanActivity : BaseActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_pengalaman_activity)
    }

    override fun onInit() {
        initClick()
    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
        efab_tambah_pengalaman.setOnClickListener {
            startActivityWithFade(this, KelolaPengalamanActivity::class.java)
        }
    }

}