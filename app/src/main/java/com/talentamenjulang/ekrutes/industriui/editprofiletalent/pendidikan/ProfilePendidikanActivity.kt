package com.talentamenjulang.ekrutes.industriui.editprofiletalent.pendidikan

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.Pendidikan
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.profile_pendidikan_activity.*
import kotlinx.android.synthetic.main.profile_pendidikan_activity.toolbar
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfilePendidikanActivity : BaseActivity(){

    private val viewModel by viewModel<EditProfileTalentViewModel>()
    private lateinit var pendidikanAdapter : PendidikanAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_pendidikan_activity)
    }

    override fun onInit() {
        iniViewModel()
        initClick()
    }

    private fun iniViewModel() {

        viewModel.dataPendidikan.observe(this, Observer {
            if (it.isNotEmpty()){
                inc_nodata.visibility = View.GONE
                initAdapter(it)
            }else{
                inc_nodata.visibility = View.VISIBLE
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
                    showProgressDialog(this, getString(R.string.str_menuunggu))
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

    private fun initData(){
        viewModel.getPendidikanTalent()
    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
        efab_tambah_pendidikan.setOnClickListener {
            startActivityWithFade(this, KelolaPendidikanActivity::class.java)
        }
    }

    private fun initAdapter(data : List<Pendidikan>){

        pendidikanAdapter = PendidikanAdapter(
            onItemClicked = { pendidikan, _ ->
                val intent = Intent(this, KelolaPendidikanActivity::class.java)
                intent.putExtra("pendidikan", pendidikan)
                intent.putExtra("is_update", true)
                startActivity(intent)
            },
            onDeleteClicked = {pendidikan, pos ->
                deleteItem(pendidikan.idUserPendidikan, pos)
            }
        )

        pendidikanAdapter.setData(data, true)

        rv_pendidikan.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = pendidikanAdapter
        }

    }

    private fun deleteItem(idUserPendidikan : String, pos : Int){
        viewModel.deletePendidikan(idUserPendidikan)
        pendidikanAdapter.deleteItem(pos)
    }

    override fun onResume() {
        super.onResume()
        initData()
    }
}