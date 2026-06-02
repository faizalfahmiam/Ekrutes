package com.csdev.ekrutes.industriui.listnotifikasi.notif

import android.app.AlertDialog
import android.content.DialogInterface
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.ListNotif
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.detailwawancara.DetailWawancaraActivity
import com.csdev.ekrutes.industriui.listnotifikasi.ListNotifikasiViewModel
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import com.csdev.ekrutes.utils.base.BaseFragment
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.notif_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 31/05/2021
 */
class NotifFragment : BaseFragment(){

    private val viewModel by viewModel<ListNotifikasiViewModel>()
    private lateinit var notifAdapter: NotifAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.notif_fragment, container, false)

    override fun onInit() {
        initViewModel()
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
                Toast.makeText(activity, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    activity?.let { it1 ->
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

        notifAdapter = NotifAdapter(onItemClicked = { notif, _ ->

            if (notif.isRead == "0") {
                notif.idNotifikasi?.let { viewModel.getOpenNotif(it) }
            }

            when (notif.jenis) {
                "1" -> {
                    val intent = Intent(activity, DetailWawancaraActivity::class.java)
                    intent.putExtra("idUndangan", notif.idDetail)
                    startActivity(intent)
                }
                "2" -> {
                    alertClick(notif)
                }
                else -> {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.data = Uri.parse(notif.urlDetail)
                    startActivity(intent)
                }
            }

        })

        notifAdapter.setData(data)
        rv_notifikasi.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = notifAdapter
        }
    }
    public fun alertClick(notif :ListNotif){
        AlertDialog.Builder(context)
            // Judul
            .setTitle(notif.judul)
            // Pesan yang di tamopilkan
            .setMessage(notif.deskripsi)
            .setPositiveButton("Ikuti Tes", DialogInterface.OnClickListener { dialogInterface, i ->
                val intent = Intent(activity, WebviewTesActivity::class.java)
                intent.putExtra("idSesi", notif.idDetail)
                intent.putExtra("url", notif.urlDetail)
                startActivity(intent)
            })
            .setNegativeButton("Tidak", DialogInterface.OnClickListener { dialogInterface, i ->

            })
            .show()
    }
    override fun onResume() {
        super.onResume()
        viewModel.getListNotifikasi()
    }
}