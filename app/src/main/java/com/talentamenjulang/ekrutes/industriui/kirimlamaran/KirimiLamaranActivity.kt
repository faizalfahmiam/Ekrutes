package com.talentamenjulang.ekrutes.industriui.kirimlamaran

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.Observer
import com.talentamenjulang.ekrutes.App.Companion.context
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.infoLamaranUser
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.kirim_lamaran_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel


class KirimiLamaranActivity : BaseActivity() {
    private val viewModel by viewModel<KirimLamaranViewModel>()
    var idLowongan = 0
    private lateinit var infoLamaranUser : infoLamaranUser

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kirim_lamaran_activity)
    }
    override fun onInit() {
        initTollbar()
        idLowongan = intent.getIntExtra("id_lowongan", 0)
        initViewModel()
        btn_kirimlamaran.setOnClickListener {
            postKirim()
        }
    }
    fun postKirim(){
        if (infoLamaranUser.pendidikan?.isEmpty() as Boolean || infoLamaranUser.pengalaman.isNullOrEmpty() || infoLamaranUser.gaji.isNullOrEmpty()){
            Toast.makeText(this, "Silahkan lengkapi profile terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

       val keterangan =  et_deskripsi.text.toString()
        viewModel.postKirimLamaran(idLowongan, keterangan)
    }
    private fun initTollbar(){
        val toolbar: Toolbar = findViewById<View>(R.id.toolbar) as Toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
    }
    private fun initViewModel() {
        viewModel.isstatus.observe(this, Observer {
            if (it ==  true) {
                val myIntent = Intent(this, BerhasilOrGagalKirimActivity::class.java)
                myIntent.putExtra("status", it)
                startActivity(myIntent)
            }
        })
        viewModel.dataDetail.observe(this, Observer {
            if (it != null) {
                setData(it)
            }
        })
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    context?.let { it1 ->
                        showProgressDialog(
                            it1,
                            getString(R.string.str_menuunggu)
                        )
                    }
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
         viewModel.getInfoLamaran()
    }

    private fun setData(it: infoLamaranUser) {
        infoLamaranUser = it

        tv_nama.text = it.namaLengkap
        tv_umur.text = it.umur.toString()
        tv_pengalaman.text = it.pengalaman
        tv_pendidikan.text = it.pendidikan
        tv_email.text = it.email
        tv_gaji.text = it.gaji
        tv_nohp.text = it.notelpon
        tv_cv.text = it.cv
    }
}