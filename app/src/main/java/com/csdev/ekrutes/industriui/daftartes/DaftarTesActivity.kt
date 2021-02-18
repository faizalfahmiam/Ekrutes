package com.csdev.ekrutes.industriui.daftartes

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.BasicTes
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.daftar_tes_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel


/**
 * Created By Yudi kurniyawan on 06/02/21.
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

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun initViewModel() {

        viewModel.listBasicTes.observe(this, Observer {
            if (it.isNotEmpty()) {
                rv_daftartes.visibility = View.VISIBLE
                initAdapterDaftarTes(it)
            }else{
                rv_daftartes.visibility = View.GONE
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

    private fun initAdapterDaftarTes(data : List<BasicTes>){
        val daftarTesAdapter = DaftarTesAdapter(
            onItemClicked = { tes, pos ->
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
        viewModel.getListBasicTes()
    }
}