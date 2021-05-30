package com.csdev.ekrutes.industriui.listnotifikasi

import android.os.Bundle
import com.csdev.ekrutes.R
import com.csdev.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.list_notifikasi_activity.*

/**
 * Created by Yudi Kurniyawan on 24/03/2021
 */
class ListNotifikasiActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.list_notifikasi_activity)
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