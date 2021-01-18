package com.talentamenjulang.ekrutes.industriui.editprofiletalent.informasipribadi

import android.os.Bundle
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.profile_informasi_pribadi_activity.*

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfileInformasiPribadiActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_informasi_pribadi_activity)
    }

    override fun onInit() {
        initClick()
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

}