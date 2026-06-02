package com.csdev.ekrutes.industriui.detailskor

import android.annotation.SuppressLint
import android.os.Build
import android.os.Bundle
import android.text.Html
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.*
import com.csdev.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.detail_skor_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel
import androidx.lifecycle.Observer
import com.csdev.ekrutes.industriui.testtalent.adapter.DeskripsiSkorAdapter
import kotlinx.android.synthetic.main.detail_skor_activity.rv_skor
import kotlinx.android.synthetic.main.test_talent_fragment.*

/**
 * Created By Yudi kurniyawan on 8/6/21.
 */
class DetailSkorActivity : BaseActivity() {

    private val viewModel by viewModel<DetailSkorViewModel>()
    private var skor: Skor? = null
    private var facet: Facet? = null
    var id_sesi_user:String? = null
    var id_kategori:String?= null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detail_skor_activity)
    }

    override fun onInit() {
        initClick()
        initIntent()
        initViewModel()
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    @SuppressLint("SetTextI18n")
    private fun initViewModel() {
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.skorDataBasicTest.observe(this, Observer {
            if (it != null) {
                setData(it)
            }
        })
    }
    @SuppressLint("SetTextI18n")
    private fun initIntent() {
        id_sesi_user = intent.getStringExtra("id_sesi_user")
        id_kategori = intent.getStringExtra("id_kategori")
        viewModel.getDetailSkorTalent(id_sesi_user!!,id_kategori!!)
    }
    private  fun setData(data : DataDetailSkor){
        Log.e("datanya",data.toString())
        tv_judul.text = data.judul
        tv_dikerjakan.text = data.mulaiPengerjaan
        tv_waktu_pengerjaan.text = data.timeEnd
        tv_dskip.text = data.skip
        var countDes = data.deskripsi!![0].deskripsi!!.size
        if(countDes>0){
            ll_singgle.visibility = View.GONE
            ll_rincian_singgle.visibility = View.GONE
            rv_skor.visibility = View.VISIBLE
            rv_deskripsi.visibility = View.VISIBLE
            val skorAdapter = SkorAdapter()
            skorAdapter.setData(data.skor!![0].facet)
            rv_skor.apply {
                layoutManager = LinearLayoutManager(context)
                setHasFixedSize(true)
                adapter = skorAdapter
            }
            val rincianAdapter = NarasiAdapter()
            rincianAdapter.setData(data.deskripsi!![0].deskripsi)
            rv_deskripsi.apply {
                layoutManager = LinearLayoutManager(context)
                setHasFixedSize(true)
                adapter = rincianAdapter
            }
        }else{
            ll_singgle.visibility = View.VISIBLE
            ll_rincian_singgle.visibility = View.VISIBLE
            var skor = data.skor!![0]
            tv_kategori.text = skor.namaKategori
            tv_skor_user.text = skor.skor.toString()
            var des =  data.deskripsi!![0]
            tv_rincian_kategori.text = des.namaKategori
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                tv_rincian_narasi.text = Html.fromHtml(des.narasi!!.replace("gtnama", "Anda"), Html.FROM_HTML_MODE_COMPACT)
            } else {
                tv_rincian_narasi.text = Html.fromHtml(des.narasi!!.replace("gtnama", "Anda"))
            }

        }
    }
}