package com.talentamenjulang.ekrutes.industriui.editprofiletalent.ekspektasilokasi

import android.os.Bundle
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.kelola_lokasi_activity.*

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class KelolaLokasiActivity : BaseActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_lokasi_activity)
    }

    override fun onInit() {
        initClick()
    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

}