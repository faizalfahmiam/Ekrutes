package com.csdev.ekrutes.industriui.detailartikel

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.text.HtmlCompat
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Artikel
import com.csdev.ekrutes.data.model.FcmData
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.google.gson.Gson
import kotlinx.android.synthetic.main.detail_artikel_activity.*
import kotlinx.android.synthetic.main.detail_lowongan_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 07/07/2021
 */
class DetailArtikelActivity : BaseActivity() {

    private val viewModel by viewModel<DetailArtikelViewModel>()
    private var idPost: String? = null
    private var urlArtikel = "https://ekrutes.id"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detail_artikel_activity)
    }

    override fun onInit() {
        initIntent()
        initViewModel()
        initClick()
    }

    private fun initIntent() {
        idPost = intent.getStringExtra("idPost")
        if (idPost != null){
            viewModel.getDetailArtikel(idPost as String)
        }else{
            val extras = intent.extras
            if (extras != null) {
                val fcmData = Gson().fromJson(extras.getString("datafcm"), FcmData::class.java)
                idPost = fcmData.idDetail
                viewModel.getDetailArtikel(idPost as String)
            }
        }
    }

    private fun initViewModel() {
        viewModel.dataDetailArtikel.observe(this, Observer {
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

        btn_bagikan_artikel.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.putExtra(Intent.EXTRA_SUBJECT, "Artikel Ekrutes")
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, urlArtikel)
            startActivity(Intent.createChooser(intent, "Share via"))
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initView(data: Artikel) {

        if (!data.urlLink.isNullOrEmpty()){
            urlArtikel = data.urlLink.toString()
        }

        if (!data.urlThumnail.isNullOrEmpty()) {
            Glide.with(this)
                .load(data.urlThumnail)
                .into(iv_header_banner)
        }

        tv_header_deskripsi.text = data.title

        if (!data.date.isNullOrEmpty() && !data.author.isNullOrEmpty()) {
            tv_tanggal_author_artikel.text = "${data.date} oleh ${data.author}"
        }else if (!data.date.isNullOrEmpty() && data.author.isNullOrEmpty()){
            tv_tanggal_author_artikel.text = "${data.date}"
        }

        if (data.content != null) {

            tv_deskripsi_artikel.loadData(data.content!!, "text/html", "UTF-8");
//            tv_deskripsi_artikel.text =
//                HtmlCompat.fromHtml(data.content, HtmlCompat.FROM_HTML_MODE_LEGACY)
        }

        if (data.relatedPost.isNullOrEmpty()){
            tv_header_artikel.visibility = View.GONE
        }

        val detailArtikelAdapter = DetailArtikelAdapter(onItemClicked = { artikel, _ ->
            val intent = Intent(this, DetailArtikelActivity::class.java)
            intent.putExtra("idPost", artikel.idArtikel)
            startActivity(intent)
        })

        detailArtikelAdapter.setData(data.relatedPost)
        rv_artikel_terkait.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            setHasFixedSize(true)
            adapter = detailArtikelAdapter
        }

    }

}