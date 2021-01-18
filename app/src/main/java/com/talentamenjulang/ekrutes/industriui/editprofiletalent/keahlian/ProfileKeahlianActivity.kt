package com.talentamenjulang.ekrutes.industriui.editprofiletalent.keahlian

import android.os.Bundle
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.profile_keahlian_activity.*

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfileKeahlianActivity : BaseActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_keahlian_activity)
    }

    override fun onInit() {
        initClick()
    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
        efab_tambah_keahlian.setOnClickListener {
            startActivityWithFade(this, KelolaKeahlianActivity::class.java)
        }
    }

}