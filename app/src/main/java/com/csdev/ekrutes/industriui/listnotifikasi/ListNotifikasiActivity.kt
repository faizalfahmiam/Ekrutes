package com.csdev.ekrutes.industriui.listnotifikasi

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.ListNotif
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.detailwawancara.DetailWawancaraActivity
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.list_notifikasi_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 24/03/2021
 */
class ListNotifikasiActivity : BaseActivity() {

    private val viewModel by viewModel<ListNotifikasiViewModel>()
    private lateinit var listNotifikasiAdapter: ListNotifikasiAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.list_notifikasi_activity)
    }

    override fun onInit() {
        initViewModel()
        initClick()
    }

    private fun initViewModel() {
        viewModel.listNotifikasi.observe(this, Observer {
            if (it != null) {
                initAdapterNotifikasi(it)
            }else{
                cl_nodata.visibility = View.VISIBLE
                rv_notifikasi.visibility = View.GONE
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

    private fun initAdapterNotifikasi(data: List<ListNotif>) {

        if (data.isEmpty()){
            cl_nodata.visibility = View.VISIBLE
            rv_notifikasi.visibility = View.GONE
            return
        }else{
            cl_nodata.visibility = View.GONE
            rv_notifikasi.visibility = View.VISIBLE
        }

        listNotifikasiAdapter = ListNotifikasiAdapter(onItemClicked = { notif, _ ->

            if (notif.isRead == "0") {
                notif.idNotifikasi?.let { viewModel.getOpenNotif(it) }
            }

            when (notif.jenis) {
                "1" -> {
                    val intent = Intent(this, DetailWawancaraActivity::class.java)
                    intent.putExtra("idUndangan", notif.idDetail)
                    startActivity(intent)
                }
                "2" -> {
                    val intent = Intent(this, WebviewTesActivity::class.java)
                    intent.putExtra("idSesi", notif.idDetail)
                    intent.putExtra("url", notif.urlDetail)
                    startActivity(intent)
                }
                else -> {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.data = Uri.parse(notif.urlDetail)
                    startActivity(intent)
                }
            }

        })

        listNotifikasiAdapter.setData(data)
        rv_notifikasi.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = listNotifikasiAdapter
        }
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getListNotifikasi()
    }
}