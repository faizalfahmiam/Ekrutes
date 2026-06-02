package com.csdev.ekrutes.industriui.undangantes

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.UndanganTes
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import com.csdev.ekrutes.utils.Helper.snackBar
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.undangan_test_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel


/**
 * Created By Yudi kurniyawan on 08/02/21.
 */
class UndanganTesActivity : BaseActivity() {

    private val viewModel by viewModel<UndanganTesViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.undangan_test_activity)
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

    private fun initViewModel() {

        viewModel.listUndanganTes.observe(this, Observer {
            if (it.isNotEmpty()) {
                cl_nodata.visibility = View.GONE
                rv_undangantes.visibility = View.VISIBLE
                initAdapterUndanganTes(it)
            } else {
                cl_nodata.visibility = View.VISIBLE
                rv_undangantes.visibility = View.GONE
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

    private fun initAdapterUndanganTes(dataUndangan: List<UndanganTes>) {
        val undanganTestAdapter = UndanganTestAdapter(
            onItemClicked = { data, _ ->
                if (data.statusTes == "1") {
                    snackBar(this, cl_undangan, "Undangan tes sudah selesai")
                } else {
                    val intent = Intent(this, WebviewTesActivity::class.java)
                    intent.putExtra("url", data.url)
                    intent.putExtra("idSesi", data.idSesi)
                    startActivity(intent)
                }
            })

        undanganTestAdapter.setData(dataUndangan)
        rv_undangantes.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = undanganTestAdapter
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getUndanganTest()
    }
}