package com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi

import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.lokasiHarapan
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.csdev.ekrutes.utils.ValidationHelper
import com.csdev.ekrutes.utils.ValidationHelper.isValidNumber
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.csdev.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.profile_ekspektasi_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfileEkspektasiActivity : BaseActivity() {
    private val viewModel by viewModel<EditProfileTalentViewModel>()
    private lateinit var adapter: LokasiAdapter
    private var lokasi: List<lokasiHarapan> = ArrayList()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_ekspektasi_activity)
    }

    override fun onInit() {
        initClick()
        lokasi = ArrayList()
        setupUI()
        initViewModel()
    }

    private fun setupUI() {
        rv_lokasi.layoutManager = LinearLayoutManager(this)
        adapter = LokasiAdapter(arrayListOf(), viewModel)
        rv_lokasi.adapter = adapter
        et_gaji.setOnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                var nominal = et_gaji.text.toString()
                if (nominal.isNotEmpty()) {
                    if (!isValidNumber(nominal)){
                        Toast.makeText(this, "Nominal gaji hanya boleh menggunakan angka", Toast.LENGTH_SHORT).show()
                    }else{
                        if (nominal.length <= 9) {
                            viewModel.updateEkspektasiGaji(nominal.toInt())
                        } else {
                            Toast.makeText(this, "Maksimal gaji di harapkan adalah 9 karakter", Toast.LENGTH_SHORT).show()
                        }
                    }
                }else {
                    nominal = "0"
                    et_gaji.setText(nominal)
                    viewModel.updateEkspektasiGaji(nominal.toInt())
                }
                true
            } else {
                false
            }
        }
    }

    private fun renderList(data: List<lokasiHarapan>) {
        adapter.addData(data)
        adapter.notifyDataSetChanged()
    }

    private fun initViewModel() {
        viewModel.ekpektasi.observe(this, Observer {
            if (it != null) {

                if (it.gaji != null) {
                    if (it.gaji.toString().isNotEmpty()) {
                        et_gaji.setText(it.gaji.toString())
                    }
                }

                if (it.lokasiHarapan != null) {
                    if (it.lokasiHarapan?.size!! > 0) {
                        inc_no_data.visibility = View.INVISIBLE
                    }
                    it.lokasiHarapan?.let { it1 -> renderList(it1) }
                }
            }
        })
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.isDeleteLokasi.observe(this, Observer {
            if (it) {
                finish()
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
        tv_tambah_lokasi.setOnClickListener {
            startActivityWithFade(this, KelolaLokasiActivity::class.java)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getEkspektasiTalent()
    }
}