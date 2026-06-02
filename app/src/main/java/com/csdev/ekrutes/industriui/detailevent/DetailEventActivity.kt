package com.csdev.ekrutes.industriui.detailevent

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.core.text.HtmlCompat
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.DetailEvent
import com.csdev.ekrutes.data.model.PerusahaanEvent
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.lowonganevent.LowonganEventActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.detail_event_activity.*
import kotlinx.android.synthetic.main.item_lowongan.view.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 21/03/2021
 */
class DetailEventActivity : BaseActivity() {

    private val viewModel by viewModel<DetailEventViewModel>()
    private var idEvent : String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detail_event_activity)
    }

    override fun onInit() {
        initIntent()
        initViewModel()
        initClick()
    }

    private fun initIntent(){
        idEvent = intent.getStringExtra("idEvent")
    }

    private fun initViewModel() {
        viewModel.dataDetailEvent.observe(this, Observer {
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

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
        btn_lihat_lowongan.setOnClickListener {
            val intent = Intent(this, LowonganEventActivity::class.java)
            intent.putExtra("idEvent", idEvent)
            startActivity(intent)
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initView(detailEvent: DetailEvent) {
        if (detailEvent.gambarHeader != null) {
            Glide.with(this)
                .load(detailEvent.gambarHeader)
                .placeholder(R.color.colorPrimary)
                .into(iv_header_banner)
        }

        if (detailEvent.judul != null) {
            tv_judul_event.text = detailEvent.judul
        }

        if (detailEvent.waktuBuka != null) {
            tv_waktu_mulai.text = detailEvent.waktuBuka
        }

        if (detailEvent.waktuTutup != null) {
            tv_waktu_selesai.text = detailEvent.waktuTutup
        }

        if (detailEvent.urlEvent != null){
            tv_urlevent.text = detailEvent.urlEvent
            tv_urlevent.setOnClickListener {
                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(detailEvent.urlEvent))
                startActivity(browserIntent)
            }
        }

        if (detailEvent.deskripsi1 != null && detailEvent.deskripsi2 != null) {
            val deskripsi1 = HtmlCompat.fromHtml(
                detailEvent.deskripsi1 as String,
                HtmlCompat.FROM_HTML_MODE_LEGACY
            )
            val deskripsi2 = HtmlCompat.fromHtml(
                detailEvent.deskripsi2 as String,
                HtmlCompat.FROM_HTML_MODE_LEGACY
            )
            tv_deskripsi_event.text = "$deskripsi1$deskripsi2"
        } else if (detailEvent.deskripsi1 != null) {
            tv_deskripsi_event.text = HtmlCompat.fromHtml(
                detailEvent.deskripsi1 as String,
                HtmlCompat.FROM_HTML_MODE_LEGACY
            )
        } else if (detailEvent.deskripsi2 != null) {
            tv_deskripsi_event.text = HtmlCompat.fromHtml(
                detailEvent.deskripsi2 as String,
                HtmlCompat.FROM_HTML_MODE_LEGACY
            )
        }

        val listAlamat: ArrayList<String> = ArrayList()
        if (detailEvent.alamatEvent != null){
            for (i in detailEvent.alamatEvent!!.indices){
                detailEvent.alamatEvent!![i].alamat.let {
                    if (it != null) {
                        listAlamat.add(it)
                    }
                }
            }
            var alamat = "-"

            if(listAlamat.size > 0 ){
                alamat = listAlamat.joinToString("\n\n")
            }

            tv_lokasi_event.text = alamat

        }

        if (detailEvent.perusahaan != null) {
            initAdapterPerusahaan(detailEvent.perusahaan as List<PerusahaanEvent>)
        }

    }

    private fun initAdapterPerusahaan(perusahaanEvent: List<PerusahaanEvent>) {
        val adapterPerusahaan = PerusahaanEventAdapter(onItemClicked = { _, _ ->

        })

        adapterPerusahaan.setData(perusahaanEvent)
        rv_perusahaan_event.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = adapterPerusahaan
        }
    }

    override fun onResume() {
        super.onResume()
        if (idEvent != null){
            viewModel.getDetailEvent(idEvent as String)
        }
    }

}