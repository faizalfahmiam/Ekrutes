package com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.pengalaman

import android.os.Bundle
import android.view.View
import androidx.appcompat.widget.Toolbar
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.base.BaseActivity

class PengalamanTalentActivity: BaseActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_pengalaman_activity)
    }

    override fun onInit() {
        val toolbar: Toolbar = findViewById<View>(R.id.toolbar)  as Toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
    }

}