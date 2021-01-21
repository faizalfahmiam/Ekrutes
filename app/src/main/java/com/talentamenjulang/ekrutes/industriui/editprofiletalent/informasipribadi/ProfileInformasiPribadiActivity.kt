package com.talentamenjulang.ekrutes.industriui.editprofiletalent.informasipribadi

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.lifecycle.Observer
import com.bumptech.glide.Glide
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.InformasiPribadi
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.profile_informasi_pribadi_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfileInformasiPribadiActivity : BaseActivity() {

    private val viewModel by viewModel<EditProfileTalentViewModel>()
    private lateinit var informasiPribadi: InformasiPribadi

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_informasi_pribadi_activity)
    }

    override fun onInit() {
        initViewModel()
        initData()
        initClick()
    }

    private fun initViewModel(){
        viewModel.dataInfoPribadi.observe(this, Observer {
            if (it != null){
                informasiPribadi = it
                initView(informasiPribadi)
            }
        })

        viewModel.message.observe(this, Observer {
            if(it.isNotEmpty()){

            }
        })
    }

    private fun initData(){
        viewModel.getInfoPribadi()
    }

    @SuppressLint("SetTextI18n")
    private fun initView(informasiPribadi: InformasiPribadi){
        et_namadepan.setText(informasiPribadi.namaDepan)
        et_namabelakang.setText(informasiPribadi.namaBelakang)
        et_tanggallahir.setText(informasiPribadi.tanggalLahir)
        et_provinsi.setText(informasiPribadi.namaProvinsi)
        et_kota.setText(informasiPribadi.namaKota)
        et_kecamatan.setText(informasiPribadi.namaKecamatan)
        et_alamat.setText(informasiPribadi.alamatLengkap)
        et_email.setText(informasiPribadi.email)
        et_nohp.setText(informasiPribadi.notelpon)

        Glide.with(this)
            .load(informasiPribadi.urlFotoProfile)
            .into(civ_foto)

        if (informasiPribadi.jenisKelamin == "1"){
            et_jeniskelamin.setText("Pria")
        }else{
            et_jeniskelamin.setText("Wanita")
        }

    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

}