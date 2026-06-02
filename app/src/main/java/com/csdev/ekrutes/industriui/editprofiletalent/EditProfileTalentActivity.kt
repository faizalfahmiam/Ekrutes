package com.csdev.ekrutes.industriui.editprofiletalent

import android.os.Bundle
import com.csdev.ekrutes.R
import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.ProfileBahasaActivity
import com.csdev.ekrutes.industriui.editprofiletalent.cv.ProfileCvActivity
import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.ProfileEkspektasiActivity
import com.csdev.ekrutes.industriui.editprofiletalent.informasipribadi.ProfileInformasiPribadiActivity
import com.csdev.ekrutes.industriui.editprofiletalent.keahlian.ProfileKeahlianActivity
import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.ProfilePendidikanActivity
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.ProfilePengalamanActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.edit_profile_talent_activity.*

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class EditProfileTalentActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.edit_profile_talent_activity)
    }

    override fun onInit() {
        initClick()
    }

    private fun initClick() {
        tv_pengalaman.setOnClickListener {
            startActivityWithFade(this, ProfilePengalamanActivity::class.java)
        }
        tv_pendidikan.setOnClickListener {
            startActivityWithFade(this, ProfilePendidikanActivity::class.java)
        }
        tv_keahlian.setOnClickListener {
            startActivityWithFade(this, ProfileKeahlianActivity::class.java)
        }
        tv_bahasa.setOnClickListener {
            startActivityWithFade(this, ProfileBahasaActivity::class.java)
        }
        tv_ekspektasi.setOnClickListener {
            startActivityWithFade(this, ProfileEkspektasiActivity::class.java)
        }
        tv_infopribadi.setOnClickListener {
            startActivityWithFade(this, ProfileInformasiPribadiActivity::class.java)
        }
        tv_cv.setOnClickListener {
            startActivityWithFade(this, ProfileCvActivity::class.java)
        }
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

}