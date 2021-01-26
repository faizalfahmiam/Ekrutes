package com.talentamenjulang.ekrutes.industriui.editprofiletalent.informasipribadi

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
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
    private var idProvinsi = 0
    private var idKota = 0
    private var idKecamatan = 0
    private var jenisKelamin = 0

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
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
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

        if (informasiPribadi.tanggalLahir != null){
            et_tanggallahir.setText(informasiPribadi.tanggalLahir)
        }

        if (informasiPribadi.jenisKelamin != null){
            jenisKelamin = informasiPribadi.jenisKelamin.toInt()
            if (jenisKelamin == 1){
                et_jeniskelamin.setText("Pria")
            }else{
                et_jeniskelamin.setText("Wanita")
            }
        }

        et_provinsi.setText(informasiPribadi.namaProvinsi)
        et_kota.setText(informasiPribadi.namaKota)
        et_kecamatan.setText(informasiPribadi.namaKecamatan)
        et_alamat.setText(informasiPribadi.alamatLengkap)
        et_email.setText(informasiPribadi.email)
        et_nohp.setText(informasiPribadi.notelpon)

        idProvinsi = informasiPribadi.idProvinsi.toInt()
        idKota = informasiPribadi.idKota.toInt()
        idKecamatan = informasiPribadi.idKecamatan.toInt()

        Glide.with(this)
            .load(informasiPribadi.urlFotoProfile)
            .into(civ_foto)

    }

    private fun updateInformasiPribadi(){
        val namadepan = et_namadepan.text.toString().trim()
        val namabelakang = et_namabelakang.text.toString().trim()
        val tanggallahir = et_tanggallahir.text.toString().trim()
        val alamat = et_alamat.text.toString().trim()
        val email = et_email.text.toString().trim()
        val nohp = et_nohp.text.toString().trim()
        val idprovinsi = idProvinsi
        val idkota = idKota
        val idkecamatan = idKecamatan
        val jeniskelamin = jenisKelamin

        if (namadepan.isEmpty()){
            Toast.makeText(this, "Nama depan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (namabelakang.isEmpty()){
            Toast.makeText(this, "Nama belakang tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (tanggallahir.isEmpty()){
            Toast.makeText(this, "Nama belakang tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (jeniskelamin == 0){
            Toast.makeText(this, "Jenis kelamin tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (idprovinsi == 0){
            Toast.makeText(this, "Provinsi tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (idkota == 0){
            Toast.makeText(this, "Kota tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (idkecamatan == 0){
            Toast.makeText(this, "Kecamatan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (alamat.isEmpty()){
            Toast.makeText(this, "Alamat lengkap tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (email.isEmpty()){
            Toast.makeText(this, "Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (nohp.isEmpty()){
            Toast.makeText(this, "No telepon tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

}