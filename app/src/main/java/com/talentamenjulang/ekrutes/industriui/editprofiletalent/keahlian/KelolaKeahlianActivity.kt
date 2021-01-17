package com.talentamenjulang.ekrutes.industriui.editprofiletalent.keahlian

import android.os.Bundle
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.kelola_keahlian_activity.*

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class KelolaKeahlianActivity : BaseActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_keahlian_activity)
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