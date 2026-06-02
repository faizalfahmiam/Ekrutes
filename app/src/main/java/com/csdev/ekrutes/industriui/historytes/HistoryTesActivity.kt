package com.csdev.ekrutes.industriui.historytes

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.HistoryTes
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.history_tes_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel


/**
 * Created By Yudi kurniyawan on 06/02/21.
 */
class HistoryTesActivity : BaseActivity() {

    private val viewModel by viewModel<HistoryTesViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.history_tes_activity)
    }

    override fun onInit() {
        initViewModel()
        initClick()
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initViewModel() {

        viewModel.listHistory.observe(this, Observer {
            if (it != null) {
                rv_test.visibility = View.VISIBLE
                inc_no_tes.visibility = View.GONE
                tv_test_diselesaikan.text = "${it.size} Tes diselesaikan"
                initAdapterHistory(it)
            } else {
                rv_test.visibility = View.GONE
                inc_no_tes.visibility = View.VISIBLE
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
                    rv_test.visibility = View.GONE
                    inc_no_tes.visibility = View.VISIBLE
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

    private fun initAdapterHistory(data: List<HistoryTes>) {
        val historyTestAdapter = HistoryTestAdapter()
        historyTestAdapter.setData(data)
        rv_test.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = historyTestAdapter
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getHistoryTes()
    }
}