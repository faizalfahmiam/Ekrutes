package com.csdev.ekrutes.industriui.filterlowongan

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import com.csdev.ekrutes.R
import com.csdev.ekrutes.generalui.list.ListActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.filter_activity.*
import kotlinx.android.synthetic.main.filter_activity.toolbar

/**
 * Created by Yudi Kurniyawan on 11/03/2021
 */
class FilterActivity : BaseActivity() {

    private var idProvinsi = 0
    private var idKota = 0
    private var idJenjang = 0
    private val codeProvinsi = 201
    private val codeKota = 202
    private val codePendidikan = 203

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.filter_activity)
    }

    override fun onInit() {
        initClick()
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }

        tv_header_lokasi.setOnClickListener {
            if (idProvinsi != 0) {
                Toast.makeText(this, "Silahkan pilih kota", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, ListActivity::class.java)
                intent.putExtra("type", "kota")
                intent.putExtra("search", 0)
                intent.putExtra("id_provinsi", idProvinsi)
                startActivityForResult(intent, codeKota)
            } else {
                Toast.makeText(this, "Silahkan pilih provinsi terlebih dahulu", Toast.LENGTH_SHORT)
                    .show()
                val intent = Intent(this, ListActivity::class.java)
                intent.putExtra("type", "provinsi")
                intent.putExtra("search", 0)
                startActivityForResult(intent, codeProvinsi)
            }
        }

        tv_header_pendidikan.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "jenjangpendidikan")
            intent.putExtra("search", 0)
            startActivityForResult(intent, codePendidikan)
        }

        iv_clear_kota.setOnClickListener {
            idProvinsi = 0
            idKota = 0
            cl_kota.visibility = View.GONE
        }

        iv_clear_pendidikan.setOnClickListener {
            idJenjang = 0
            cl_pendidikan.visibility = View.GONE
        }

        btn_terapkan.setOnClickListener {
            val gajiDari = et_gaji_minimal.text.toString().trim()
            val gajiSampai = et_gaji_maksimal.text.toString().trim()

            if (gajiDari.isEmpty()){
                Toast.makeText(this, "Gaji minimal tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (gajiSampai.isEmpty()){
                Toast.makeText(this, "Gaji maksimal tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent()
            intent.putExtra("gajiDari", gajiDari.toInt())
            intent.putExtra("gajiSampai", gajiSampai.toInt())
            intent.putExtra("idKota", idKota)
            intent.putExtra("idJenjang", idJenjang)
            setResult(RESULT_OK, intent)
            finish()

        }

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == codeProvinsi) {
                idProvinsi = data?.getIntExtra("id", 0) as Int
                Toast.makeText(this, "Silahkan pilih kota", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, ListActivity::class.java)
                intent.putExtra("type", "kota")
                intent.putExtra("search", 0)
                intent.putExtra("id_provinsi", idProvinsi)
                startActivityForResult(intent, codeKota)
            }
            if (requestCode == codeKota) {
                idKota = data?.getIntExtra("id", 0) as Int
                tv_kota.text = data.getStringExtra("text")
                cl_kota.visibility = View.VISIBLE
            }
            if (requestCode == codePendidikan) {
                idJenjang = data?.getIntExtra("id", 0) as Int
                tv_pendidikan.text = data.getStringExtra("text")
                cl_pendidikan.visibility = View.VISIBLE
            }
        }
    }
}