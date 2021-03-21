package com.csdev.ekrutes.industriui.listevent

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.ListEvent
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.detailevent.DetailEventActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.list_event_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 22/03/2021
 */
class ListEventActivity : BaseActivity() {

    private val viewModel by viewModel<ListEventViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.list_event_activity)
    }

    override fun onInit() {
        initViewModel()
        initClick()
    }

    private fun initViewModel() {
        viewModel.listEvent.observe(this, Observer {
            if (it != null) {
                initAdapterEvent(it)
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

    private fun initAdapterEvent(data: List<ListEvent>) {
        val listEventAdapter = ListEventAdapter(onItemClicked = { event, _ ->
            val intent = Intent(this, DetailEventActivity::class.java)
            intent.putExtra("idEvent", event.idEvent)
            startActivity(intent)
        })

        listEventAdapter.setData(data)
        rv_event.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = listEventAdapter
        }
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getListEvent()
    }
}