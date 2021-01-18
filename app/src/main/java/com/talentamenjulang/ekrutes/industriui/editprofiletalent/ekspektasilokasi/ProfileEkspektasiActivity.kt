package com.talentamenjulang.ekrutes.industriui.editprofiletalent.ekspektasilokasi

import android.os.Bundle
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.profile_ekspektasi_activity.*

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfileEkspektasiActivity : BaseActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_ekspektasi_activity)
    }

    override fun onInit() {
        initClick()
    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
        tv_tambah_lokasi.setOnClickListener {
            startActivityWithFade(this, KelolaLokasiActivity::class.java)
        }
    }

}