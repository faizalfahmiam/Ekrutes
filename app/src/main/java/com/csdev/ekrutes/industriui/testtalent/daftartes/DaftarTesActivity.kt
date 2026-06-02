package com.csdev.ekrutes.industriui.testtalent.daftartes

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.App.Companion.context
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.BasicTes
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.testtalent.TestTalentViewModel
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.daftar_tes_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 07/07/2021
 */
class DaftarTesActivity : BaseActivity(){

    private val viewModel by viewModel<DaftarTesViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.daftar_tes_activity)
    }

    override fun onInit() {
        initViewModel()
        initClick()
    }

    private fun initViewModel(){
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    context?.let { it1 ->
                        showProgressDialog(
                            it1,
                            getString(R.string.str_menuunggu)
                        )
                    }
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

        viewModel.listBasicTes.observe(this, Observer {
            if (it.isNotEmpty()) {
                rv_daftartes.visibility = View.VISIBLE
                initAdapterBasicTes(it)
            } else {
                rv_daftartes.visibility = View.GONE
            }
        })
    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun initData(){
        viewModel.getListBasicTes()
    }

    private fun initAdapterBasicTes(data : List<BasicTes>){
        val daftarTesAdapter = DaftarTesAdapter(
            onItemClicked = { tes, _ ->
                val intent = Intent(this, WebviewTesActivity::class.java)
                intent.putExtra("url", tes.urlTes)
                intent.putExtra("idSesi", tes.idSesi)
                startActivity(intent)
            })

        daftarTesAdapter.setData(data)
        rv_daftartes.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = daftarTesAdapter
        }
    }

    override fun onResume() {
        super.onResume()
        initData()
    }
}