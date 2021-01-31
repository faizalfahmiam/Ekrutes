package com.talentamenjulang.ekrutes.industriui.editprofiletalent.pengalaman

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.Pengalaman
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.profile_pengalaman_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfilePengalamanActivity : BaseActivity() {

    private val viewModel by viewModel<EditProfileTalentViewModel>()
    private lateinit var adapter: PengalamanAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_pengalaman_activity)
    }

    override fun onInit() {
        initClick()
        initViewModel()
    }

    private fun renderList(pengalaman: List<Pengalaman>) {

        adapter = PengalamanAdapter(onItemClicked = { data, _ ->
            val intent = Intent(this, KelolaPengalamanActivity::class.java)
            intent.putExtra("pengalaman", data)
            intent.putExtra("is_update", true)
            startActivity(intent)
        },

            onDeleteClicked = { data, position ->
                viewModel.deletePengalaman(data.idUserPengalaman.toString())
                adapter.deleteItem(position)
            })

        adapter.setData(pengalaman)
        rv_pengalaman.layoutManager = LinearLayoutManager(this)
        rv_pengalaman.adapter = adapter
    }

    private fun initViewModel() {
        viewModel.pengalaman.observe(this, Observer {
            if (it.isNotEmpty()) {
                inc_nodata.visibility = View.GONE
                renderList(it)
            } else {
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
        efab_tambah_pengalaman.setOnClickListener {
            startActivityWithFade(this, KelolaPengalamanActivity::class.java)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getPengalaman()
    }
}