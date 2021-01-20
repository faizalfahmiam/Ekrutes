package com.talentamenjulang.ekrutes.industriui.editprofiletalent.pengalaman

import android.os.Bundle
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.Helper.showDatePicker
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.kelola_pengalaman_activity.*

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class KelolaPengalamanActivity : BaseActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_pengalaman_activity)
    }

    override fun onInit() {
        initClick()
    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }

        et_tanggalmulai.setOnClickListener {
            showDatePicker(this, et_tanggalmulai)
        }

        et_tanggalberhenti.setOnClickListener {
            showDatePicker(this, et_tanggalberhenti)
        }

    }

}