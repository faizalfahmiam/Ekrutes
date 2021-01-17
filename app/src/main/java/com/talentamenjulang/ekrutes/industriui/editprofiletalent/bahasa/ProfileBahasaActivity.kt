package com.talentamenjulang.ekrutes.industriui.editprofiletalent.bahasa

import android.os.Bundle
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.profile_bahasa_activity.*

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfileBahasaActivity : BaseActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_bahasa_activity)
    }

    override fun onInit() {
        initClick()
    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
        efab_tambah_bahasa.setOnClickListener {
            startActivityWithFade(this, KelolaBahasaActivity::class.java)
        }
    }

}