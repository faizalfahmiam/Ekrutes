package com.csdev.ekrutes.industriui.detailpesan

import android.os.Bundle
import com.csdev.ekrutes.R
import com.csdev.ekrutes.industriui.detailevent.DetailEventViewModel
import com.csdev.ekrutes.utils.base.BaseActivity
import org.koin.androidx.viewmodel.ext.android.viewModel


/**
 * Created By Yudi kurniyawan on 5/31/21.
 */
class DetailPesanActivity : BaseActivity() {

    private val viewModel by viewModel<DetailEventViewModel>()
    private var idPesan : String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detail_pesan_activity)
    }

    override fun onInit() {
        initIntent()
        initViewModel()
        initClick()
    }

    private fun initIntent(){
        idPesan = intent.getStringExtra("idPesan")
    }

    private fun initViewModel(){

    }

    private fun initClick(){

    }

}