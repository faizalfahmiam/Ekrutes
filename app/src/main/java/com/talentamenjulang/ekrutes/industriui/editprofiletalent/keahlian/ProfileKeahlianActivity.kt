package com.talentamenjulang.ekrutes.industriui.editprofiletalent.keahlian

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.BahasaUser
import com.talentamenjulang.ekrutes.data.model.KeahlianUser
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.bahasa.BahasaAdapter
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.profile_bahasa_activity.*
import kotlinx.android.synthetic.main.profile_keahlian_activity.*
import kotlinx.android.synthetic.main.profile_keahlian_activity.inc_nodata
import kotlinx.android.synthetic.main.profile_keahlian_activity.toolbar
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfileKeahlianActivity : BaseActivity(){
    private val viewModel by viewModel<EditProfileTalentViewModel>()
    private lateinit var adapter: KeahlianAdapter
    private  var bahasanya: List<BahasaUser> = ArrayList()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_keahlian_activity)
    }

    override fun onInit() {
        initClick()
    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
        efab_tambah_keahlian.setOnClickListener {
            startActivityWithFade(this, KelolaKeahlianActivity::class.java)
        }
        bahasanya= ArrayList()
        setupUI()
        initViewModel()
    }
    private fun setupUI() {
        rv_keahlian.layoutManager = LinearLayoutManager(this)
        adapter = KeahlianAdapter(arrayListOf(), viewModel)
        rv_keahlian.adapter = adapter
    }
    private fun renderList(keahlian: List<KeahlianUser>) {
        adapter.addData(keahlian)
        adapter.notifyDataSetChanged()
    }
    private fun initViewModel() {
        viewModel.datakeahlianUser.observe(this, Observer {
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

        viewModel.getKeahlianUser()
    }

}