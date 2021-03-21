package com.csdev.ekrutes.industriui.lowonganevent

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.GridLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.LowonganEvent
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.lowongan_event_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 22/03/2021
 */
class LowonganEventActivity : BaseActivity() {

    private val viewModel by viewModel<LowonganEventViewModel>()
    private var idEvent: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.lowongan_event_activity)
    }

    override fun onInit() {
        initIntent()
        initViewModel()
        initClick()
    }

    private fun initIntent() {
        idEvent = intent.getStringExtra("idEvent")
    }

    private fun initViewModel() {
        viewModel.listLowonganEvent.observe(this, Observer {
            if (it != null) {
                initAdapterLowongan(it)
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

    private fun initAdapterLowongan(data: List<LowonganEvent>) {
        val lowonganEventAdapter = LowonganEventAdapter(onItemClicked = { lowongan, _ ->
            val intent = Intent(this, DetaiLowonganActivity::class.java)
            intent.putExtra("id_lowongan", lowongan.idLowongan?.toInt())
            intent.putExtra("is_hide", false)
            startActivity(intent)
        })

        lowonganEventAdapter.setData(data)
        rv_lowongan_event.apply {
            layoutManager = GridLayoutManager(context, 2)
            setHasFixedSize(true)
            adapter = lowonganEventAdapter
        }
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        if (idEvent != null) {
            viewModel.getLowonganEvent(idEvent as String)
        }
    }
}