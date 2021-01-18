package com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.bahasa

import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.BahasaUser
import com.talentamenjulang.ekrutes.data.model.Lowongan
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.jobtalent.JobAdapter
import com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.job_talent_fragment.*
import kotlinx.android.synthetic.main.profile_bahasa_activity.*
import kotlinx.android.synthetic.main.profile_bahasa_activity.efab_tambah_bahasa
import org.koin.androidx.viewmodel.ext.android.viewModel

class BahasaTalentActivity: BaseActivity(){

    private val viewModel by viewModel<EditProfileTalentViewModel>()
    private lateinit var adapter: BahasaAdapter
    private  var bahasanya: List<BahasaUser> = ArrayList()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_bahasa_activity)
    }

    override fun onInit() {
        val toolbar: Toolbar = findViewById<View>(R.id.toolbar)  as Toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        efab_tambah_bahasa.setOnClickListener {
            startActivityWithFade(this, AddBahasaTalentActivity::class.java)
        }
        bahasanya= ArrayList()
        setupUI()
        initViewModel()
    }
    private fun setupUI() {
        rv_bahasa.layoutManager = LinearLayoutManager(this)
        adapter = BahasaAdapter(arrayListOf(), viewModel)
        rv_bahasa.adapter = adapter
    }
    private fun renderList(bahasaUser: List<BahasaUser>) {
        adapter.addData(bahasaUser)
        adapter.notifyDataSetChanged()
    }
    private fun initViewModel() {
        viewModel.dataBahasaUser.observe(this, Observer {
            if (it != null) {
                if(it.size>0){
                    inc_nodata.visibility  = View.INVISIBLE
                }
                renderList(it)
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

        viewModel.getBahasaUser()
    }

}