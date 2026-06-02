package com.csdev.ekrutes.industriui.kirimlamaran

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.Observer
import com.bumptech.glide.Glide
import com.csdev.ekrutes.App.Companion.context
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.infoLamaranUser
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.csdev.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.kirim_lamaran_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel


class KirimiLamaranActivity : BaseActivity() {
    private val viewModel by viewModel<KirimLamaranViewModel>()
    var idLowongan = 0
    private var infoLamaranUser : infoLamaranUser? = null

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
        btn_edit_profile.setOnClickListener {
            startActivityWithFade(this, EditProfileTalentActivity::class.java)
        }
    }

    private fun postKirim(){
        if (infoLamaranUser == null){
            Toast.makeText(this, "Silahkan lengkapi profile terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

        if (infoLamaranUser?.pendidikan?.isEmpty() as Boolean || infoLamaranUser?.pengalaman.isNullOrEmpty() || infoLamaranUser?.gaji.isNullOrEmpty()){
            Toast.makeText(this, "Silahkan lengkapi profile terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

       val keterangan =  et_deskripsi.text.toString()

        if (keterangan.isEmpty()){
            Toast.makeText(this, "Silahkan isi deskripsi terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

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

        if (it.urlFotoProfile != null){
            Glide.with(this).load(it.urlFotoProfile).into(iv_user)
        }

        tv_nama.text = it.namaLengkap
        tv_umur.text = it.umur.toString()
        tv_pengalaman.text = it.pengalaman
        tv_pendidikan.text = it.pendidikan
        tv_email.text = it.email
        tv_gaji.text = it.gaji
        tv_nohp.text = it.notelpon

        if (it.namaCv != null) {
            tv_cv.text = it.namaCv
        }

        if (it.cv != null){
            val urlCv = it.cv
            tv_cv.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = Uri.parse(urlCv)
                startActivity(intent)
            }
        }
    }
}