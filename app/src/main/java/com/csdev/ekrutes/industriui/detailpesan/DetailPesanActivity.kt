package com.csdev.ekrutes.industriui.detailpesan

import android.os.Bundle
import android.widget.Toast
import androidx.core.text.HtmlCompat
import androidx.lifecycle.Observer
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.DetailPesan
import com.csdev.ekrutes.data.model.FcmData
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.detailevent.DetailEventViewModel
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.google.gson.Gson
import kotlinx.android.synthetic.main.detail_pesan_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel


/**
 * Created By Yudi kurniyawan on 5/31/21.
 */
class DetailPesanActivity : BaseActivity() {

    private val viewModel by viewModel<DetailPesanViewModel>()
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

    private fun initIntent() {
        idPesan = intent.getStringExtra("idPesan")
        if (idPesan != null){
            viewModel.getDetailPesan(idPesan as String)
        }else{
            val extras = intent.extras
            if (extras != null) {
                val fcmData = Gson().fromJson(extras.getString("datafcm"), FcmData::class.java)
                idPesan = fcmData.idDetail
                viewModel.getDetailPesan(idPesan as String)
            }
        }
    }

    private fun initViewModel() {
        viewModel.dataDetailPesan.observe(this, Observer {
            if (it != null) {
                initView(it)
            }
        })

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(
                        this,
                        getString(R.string.str_menuunggu)
                    )
                }
                NetworkState.SUCCESS -> {
                    dismissProgressDialog()
                }
                NetworkState.FAILED -> {
                    dismissProgressDialog()
                }
                NetworkState.ERROR -> {
                    dismissProgressDialog()
                }
                else -> {

                }
            }
        })
    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun initView(data : DetailPesan){
        if (!data.gambar.isNullOrEmpty()){
            Glide.with(this)
                .load(data.gambar)
                .into(iv_header_banner)
        }

        tv_header_deskripsi.text = data.judul
        tv_deskripsi.text = HtmlCompat.fromHtml(data.deskripsi, HtmlCompat.FROM_HTML_MODE_LEGACY)
    }

}