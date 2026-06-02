package com.csdev.ekrutes.industriui.listnotifikasi.pesan

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Pesan
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.detailpesan.DetailPesanActivity
import com.csdev.ekrutes.industriui.listnotifikasi.ListNotifikasiViewModel
import com.csdev.ekrutes.utils.base.BaseFragment
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.pesan_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 31/05/2021
 */
class PesanFragment : BaseFragment() {

    private val viewModel by viewModel<ListNotifikasiViewModel>()
    private lateinit var pesanAdapter: PesanAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.pesan_fragment, container, false)

    override fun onInit() {
        initViewModel()
    }

    private fun initViewModel() {
        viewModel.listPesan.observe(this, Observer {
            if (it != null) {
                initAdapterPesan(it)
            } else {
                cl_nodata.visibility = View.VISIBLE
                rv_pesan.visibility = View.GONE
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

    private fun initAdapterPesan(data: List<Pesan>) {
        if (context != null && isAdded) {
            if (data.isEmpty()) {
                cl_nodata.visibility = View.VISIBLE
                rv_pesan.visibility = View.GONE
                return
            } else {
                cl_nodata.visibility = View.GONE
                rv_pesan.visibility = View.VISIBLE
            }

            pesanAdapter = PesanAdapter(onItemClicked = { pesan, _ ->

                if (pesan.isRead == "0") {
                    pesan.idPesan.let { viewModel.getOpenNotif(it) }
                }

                val intent = Intent(activity, DetailPesanActivity::class.java)
                intent.putExtra("idPesan", pesan.idPesan)
                startActivity(intent)
            })

            pesanAdapter.setData(data)
            rv_pesan.apply {
                layoutManager = LinearLayoutManager(context)
                setHasFixedSize(true)
                adapter = pesanAdapter
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getListPesan()
    }
}