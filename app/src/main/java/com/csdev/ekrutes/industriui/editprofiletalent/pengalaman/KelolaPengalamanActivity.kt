package com.csdev.ekrutes.industriui.editprofiletalent.pengalaman

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.lifecycle.Observer
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Pengalaman
import com.csdev.ekrutes.data.model.Perusahaan
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.generalui.list.ListActivity
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.csdev.ekrutes.utils.Helper.showDatePicker
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.kelola_pengalaman_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class KelolaPengalamanActivity : BaseActivity() {

    private val viewModel by viewModel<EditProfileTalentViewModel>()

    private val codePosisi = 102
    private val codeStruktural = 103
    private var idPosisi = 0
    private var idLevel = 0
    private var positionPerusahaan = 0
    private var namaPerusahaan = ""
    private var listPerusahaan: ArrayList<Perusahaan> = ArrayList()

    private var isUpdate = false
    private var pengalaman : Pengalaman? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_pengalaman_activity)
    }

    override fun onInit() {
        initIntent()
        initViewModel()
        initData()
        initClick()
        initUpdate()
    }

    private fun initIntent() {
        isUpdate = intent.getBooleanExtra("is_update", false)
    }

    private fun initUpdate() {
        if (isUpdate) {
            pengalaman = intent.getParcelableExtra("pengalaman")
            if (pengalaman != null){
                et_nama_perusahaan.setText(pengalaman?.namaPerusahaan)
                et_posisi.setText(pengalaman?.posisiKerja)
                et_struktural.setText(pengalaman?.jabatanStruktural)
                et_gaji.setText(pengalaman?.nominal)
                et_deskripsi.setText(pengalaman?.deskripsi)
                et_tanggalmulai.setText(pengalaman?.mulaiBekerja)

                cb_pengalaman.isChecked = pengalaman?.statusKerja == 0

                if (pengalaman?.akhirBekerja != null) {
                    et_tanggalberhenti.setText(pengalaman?.akhirBekerja)
                }
            }
        }
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }

        et_nama_perusahaan.onItemClickListener =
            AdapterView.OnItemClickListener { parent, view, position, id ->
                positionPerusahaan = position
                namaPerusahaan = parent.getItemAtPosition(position).toString()
            }

        et_tanggalmulai.setOnClickListener {
            showDatePicker(this, et_tanggalmulai)
        }

        et_tanggalberhenti.setOnClickListener {
            showDatePicker(this, et_tanggalberhenti)
        }

        et_posisi.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "posisi")
            intent.putExtra("search", 0)
            startActivityForResult(intent, codePosisi)
        }

        et_struktural.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "levelstruktural")
            intent.putExtra("search", 1)
            startActivityForResult(intent, codeStruktural)
        }

        btn_berikutnya.setOnClickListener {
            addPenglaman()
        }

    }

    private fun initData(){
        viewModel.getPerusahaan("")
    }

    private fun initViewModel(){
        viewModel.dataPerusahaan.observe(this, Observer {
            if (it.isNotEmpty()){
                listPerusahaan.addAll(it)

                val perusahaan: ArrayList<String> = ArrayList()

                for (i in 0 until listPerusahaan.size) {
                    perusahaan.add(listPerusahaan[i].namaPerusahaan)
                }

                val adapter = ArrayAdapter(
                    this,
                    android.R.layout.simple_dropdown_item_1line,
                    perusahaan
                )
                et_nama_perusahaan.setAdapter(adapter)
                et_nama_perusahaan.threshold = 1
            }
        })

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()){
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.networkStatePengalaman.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(this, getString(R.string.str_menuunggu))
                }
                NetworkState.SUCCESS -> {
                    finish()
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

    private fun addPenglaman(){
        val perusahaans = et_nama_perusahaan.text.toString().trim()
        val posisi = et_posisi.text.toString().trim()
        val struktural = et_struktural.text.toString().trim()
        var gaji = et_gaji.text.toString().trim()
        val deskripsi = et_deskripsi.text.toString().trim()
        val tanggalmulai = et_tanggalmulai.text.toString().trim()
        var tanggalberhenti = et_tanggalberhenti.text.toString().trim()
        var statusKerja = "0"

        if (perusahaans.isEmpty()){
            Toast.makeText(this, "Perusahaan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (posisi.isEmpty()){
            Toast.makeText(this, "Posisi tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (struktural.isEmpty()){
            Toast.makeText(this, "Level struktural tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (deskripsi.isEmpty()){
            Toast.makeText(this, "Deskripsi tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (tanggalmulai.isEmpty()){
            Toast.makeText(this, "Tanggal mulai tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (tanggalberhenti.isEmpty()){
            tanggalberhenti = ""
        }

        if (gaji.isEmpty()){
            gaji = "0"
        }

        statusKerja = if (cb_pengalaman.isChecked){
            "0"
        }else{
            "1"
        }

        if (positionPerusahaan == 0){
            viewModel.addPengalaman("0", perusahaans, idPosisi.toString(), idLevel.toString(), gaji, deskripsi, tanggalmulai, tanggalberhenti, statusKerja)
        }else{
            val id = listPerusahaan[positionPerusahaan].idPerusahaan
            val nama = listPerusahaan[positionPerusahaan].namaPerusahaan
            viewModel.addPengalaman(id, nama, idPosisi.toString(), idLevel.toString(), gaji, deskripsi, tanggalmulai, tanggalberhenti, statusKerja)
        }

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == codePosisi) {
                idPosisi = data?.getIntExtra("id", 0) as Int
                et_posisi.setText(data.getStringExtra("text"))
            }
            if (requestCode == codeStruktural) {
                idLevel = data?.getIntExtra("id", 0) as Int
                et_struktural.setText(data.getStringExtra("text"))
            }
        }
    }

}