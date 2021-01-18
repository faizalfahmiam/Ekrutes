package com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent

import android.os.Bundle
import android.view.View
import androidx.appcompat.widget.Toolbar
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.bahasa.BahasaTalentActivity
import com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.ekspektasi.EkspektasiTalentActivity
import com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.infopribadi.InfoPribadiActivity
import com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.keahlian.KeahlianTalentActivity
import com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.pendidikan.PendidikanTalentAcivity
import com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.pengalaman.PengalamanTalentActivity
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.edit_talent_activity.*


class EditTalentActivty : BaseActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.edit_talent_activity)
    }

    override fun onInit() {
        val toolbar: Toolbar = findViewById<View>(R.id.toolbar)  as Toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        tv_pengalaman.setOnClickListener {
            startActivityWithFade(this, PengalamanTalentActivity::class.java)
        }
        tv_pendidikan.setOnClickListener {
            startActivityWithFade(this, PendidikanTalentAcivity::class.java)
        }
        tv_keahlian.setOnClickListener {
            startActivityWithFade(this, KeahlianTalentActivity::class.java)
        }
        tv_bahasa.setOnClickListener {
            startActivityWithFade(this, BahasaTalentActivity::class.java)
        }
        tv_ekspektasi.setOnClickListener {
            startActivityWithFade(this, EkspektasiTalentActivity::class.java)
        }
        tv_infopribadi.setOnClickListener {
            startActivityWithFade(this, InfoPribadiActivity::class.java)
        }
    }

}