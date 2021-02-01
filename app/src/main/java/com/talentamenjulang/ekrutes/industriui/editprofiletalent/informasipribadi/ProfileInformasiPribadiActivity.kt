package com.talentamenjulang.ekrutes.industriui.editprofiletalent.informasipribadi

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.lifecycle.Observer
import com.bumptech.glide.Glide
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.InformasiPribadi
import com.talentamenjulang.ekrutes.generalui.list.ListActivity
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.Helper.showDatePicker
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

    private val codeProvinsi = 201
    private val codeKota = 202
    private val codeKecamatan = 203
    private val codeJenisKelamin = 204

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_informasi_pribadi_activity)
    }

    override fun onInit() {
        initViewModel()
        initData()
        initClick()
    }

    private fun initViewModel() {
        viewModel.dataInfoPribadi.observe(this, Observer {
            if (it != null) {
                informasiPribadi = it
                initView(informasiPribadi)
            }
        })

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun initData() {
        viewModel.getInfoPribadi()
    }

    @SuppressLint("SetTextI18n")
    private fun initView(informasiPribadi: InformasiPribadi) {
        et_namadepan.setText(informasiPribadi.namaDepan)
        et_namabelakang.setText(informasiPribadi.namaBelakang)

        if (informasiPribadi.tanggalLahir != null) {
            et_tanggallahir.setText(informasiPribadi.tanggalLahir)
        }

        if (informasiPribadi.jenisKelamin != null) {
            jenisKelamin = informasiPribadi.jenisKelamin.toInt()
            if (jenisKelamin == 1) {
                et_jeniskelamin.setText("Pria")
            } else {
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

    private fun updateInformasiPribadi() {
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

        if (namadepan.isEmpty()) {
            Toast.makeText(this, "Nama depan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (namabelakang.isEmpty()) {
            Toast.makeText(this, "Nama belakang tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (tanggallahir.isEmpty()) {
            Toast.makeText(this, "Nama belakang tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (jeniskelamin == 0) {
            Toast.makeText(this, "Jenis kelamin tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (idprovinsi == 0) {
            Toast.makeText(this, "Provinsi tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (idkota == 0) {
            Toast.makeText(this, "Kota tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (idkecamatan == 0) {
            Toast.makeText(this, "Kecamatan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (alamat.isEmpty()) {
            Toast.makeText(this, "Alamat lengkap tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (email.isEmpty()) {
            Toast.makeText(this, "Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (nohp.isEmpty()) {
            Toast.makeText(this, "No telepon tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        viewModel.updateInfoTalent(
            namadepan,
            namabelakang,
            tanggallahir,
            alamat,
            email,
            nohp,
            idProvinsi.toString(),
            idKota.toString(),
            idKecamatan.toString(),
            jenisKelamin.toString()
        )

        viewModel.setName("$namadepan $namabelakang")

    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }

        et_tanggallahir.setOnClickListener {
            showDatePicker(this, et_tanggallahir)
        }

        et_jeniskelamin.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "jeniskelamin")
            intent.putExtra("search", 1)
            startActivityForResult(intent, codeJenisKelamin)
        }

        et_provinsi.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "provinsi")
            intent.putExtra("search", 0)
            startActivityForResult(intent, codeProvinsi)
        }

        et_kota.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "kota")
            intent.putExtra("search", 0)
            intent.putExtra("id_provinsi", idProvinsi)
            startActivityForResult(intent, codeKota)
        }

        et_kecamatan.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "kecamatan")
            intent.putExtra("search", 0)
            intent.putExtra("id_kota", idKota)
            startActivityForResult(intent, codeKecamatan)
        }

        btn_simpan.setOnClickListener {
            updateInformasiPribadi()
        }

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == codeJenisKelamin) {
                jenisKelamin = data?.getIntExtra("id", 0) as Int
                et_jeniskelamin.setText(data.getStringExtra("text"))
            }
            if (requestCode == codeProvinsi) {
                idProvinsi = data?.getIntExtra("id", 0) as Int
                idKota = 0
                idKecamatan = 0

                et_provinsi.setText(data.getStringExtra("text"))

                et_kota.text = null
                et_kota.hint = resources.getString(R.string.str_kota_kabupaten)
                et_kota.isEnabled = true

                et_kecamatan.text = null
                et_kecamatan.hint = resources.getString(R.string.str_kecamatan)
                et_kecamatan.isEnabled = false
            }
            if (requestCode == codeKota) {
                idKota = data?.getIntExtra("id", 0) as Int
                idKecamatan = 0

                et_kota.setText(data.getStringExtra("text"))

                et_kecamatan.text = null
                et_kecamatan.hint = resources.getString(R.string.str_kecamatan)
                et_kecamatan.isEnabled = true
            }
            if (requestCode == codeKecamatan) {
                idKecamatan = data?.getIntExtra("id", 0) as Int
                et_kecamatan.setText(data.getStringExtra("text"))
            }
        }
    }
}