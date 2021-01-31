package com.talentamenjulang.ekrutes.industriui.editprofiletalent.bahasa

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.BahasaUser
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.profile_bahasa_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfileBahasaActivity : BaseActivity(){

    private val viewModel by viewModel<EditProfileTalentViewModel>()
    private lateinit var adapter: BahasaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_bahasa_activity)
    }

    override fun onInit() {
        initClick()
        efab_tambah_bahasa.setOnClickListener {
            startActivityWithFade(this, KelolaBahasaActivity::class.java)
        }
        initViewModel()
    }

    private fun renderList(bahasaUser: List<BahasaUser>) {
        adapter = BahasaAdapter(onItemClicked = { data, _ ->
            val intent = Intent(this, KelolaBahasaActivity::class.java)
            intent.putExtra("bahasa", data)
            intent.putExtra("is_update", true)
            startActivity(intent)
        }, onDeleteClicked = { data, pos ->
            viewModel.deleteBahasaTalent(data.idUserBahasa)
            adapter.deleteItem(pos)
        })

        rv_bahasa.layoutManager = LinearLayoutManager(this)
        adapter.setData(bahasaUser)
        rv_bahasa.adapter = adapter
    }

    private fun initViewModel() {
        viewModel.dataBahasaUser.observe(this, Observer {
            if (it.isNotEmpty()) {
                inc_nodata.visibility  = View.GONE
                renderList(it)
            }else{
                inc_nodata.visibility  = View.VISIBLE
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

    }
    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
        efab_tambah_bahasa.setOnClickListener {
            startActivityWithFade(this, KelolaBahasaActivity::class.java)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getBahasaUser()
    }

}