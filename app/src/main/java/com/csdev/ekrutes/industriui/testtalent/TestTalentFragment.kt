package com.csdev.ekrutes.industriui.testtalent

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.HistoryTes
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.daftartes.DaftarTesActivity
import com.csdev.ekrutes.industriui.undangantes.UndanganTesActivity
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import com.csdev.ekrutes.utils.base.BaseFragment
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.expand
import com.csdev.ekrutes.utils.ext.hide
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.google.android.material.bottomsheet.BottomSheetBehavior
import io.reactivex.disposables.CompositeDisposable
import kotlinx.android.synthetic.main.bottom_sheet_ikuti_tes.*
import kotlinx.android.synthetic.main.test_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 12/01/2021
 */
class TestTalentFragment : BaseFragment() {

    private val viewModel by viewModel<TestTalentViewModel>()
    private val compositeDisposable by lazy { CompositeDisposable() }
    private lateinit var bottomSheetBehavior: BottomSheetBehavior<*>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.test_talent_fragment, container, false)

    override fun onInit() {
        initViewModel()
        initLocalBroadcast()
        initBottomSheet()
        initClick()
        initData()
    }

    @SuppressLint("SetTextI18n")
    private fun initViewModel(){
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.tesTerbuka.observe(this, Observer {
            if (it != null) {
                val intent = Intent(activity, WebviewTesActivity::class.java)
                intent.putExtra("url", it.url)
                intent.putExtra("idSesi", it.idSesi)
                startActivity(intent)
            }
        })

        viewModel.listHistory.observe(this, Observer {
            if (it != null){
                rv_test.visibility = View.VISIBLE
                inc_no_tes.visibility = View.GONE
                tv_test_diselesaikan.text = "${it.size} Tes diselesaikan"
                initAdapterHistory(it)
            }else{
                rv_test.visibility = View.GONE
                inc_no_tes.visibility = View.VISIBLE
            }
        })

        viewModel.networkStateTes.observe(this, Observer {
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
                    ll_transparant.visibility = View.GONE
                    bottomSheetBehavior.hide()
                    pv_kodetes.text = null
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

        viewModel.networkStateHistory.observe(this, Observer {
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

    private fun initData(){
        viewModel.getHistoryTes()
    }

    private fun initClick() {
        ll_transparant.setOnClickListener {
            ll_transparant.visibility = View.GONE
            bottomSheetBehavior.hide()
        }

        efab_ikuti_test.setOnClickListener {
            ll_transparant.visibility = View.VISIBLE
            bottomSheetBehavior.expand(compositeDisposable)
        }

        btn_kerjakan.setOnClickListener {
            postTesTerbuka()
        }

        cv_daftar_test.setOnClickListener {
            val intent = Intent(activity, DaftarTesActivity::class.java)
            startActivity(intent)
        }

        cv_undangan_test.setOnClickListener {
            val intent = Intent(activity, UndanganTesActivity::class.java)
            startActivity(intent)
        }
    }

    private fun initBottomSheet() {
        bottomSheetBehavior = BottomSheetBehavior.from(cl_bottomsheet_ikutites)
        bottomSheetBehavior.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onSlide(p0: View, p1: Float) {
            }

            @SuppressLint("SwitchIntDef")
            override fun onStateChanged(p0: View, p1: Int) {
                when (p1) {
                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        ll_transparant.visibility = View.GONE
                        bottomSheetBehavior.hide()
                    }
                }
            }

        })
        bottomSheetBehavior.hide()
    }

    private fun postTesTerbuka(){
        val kodeSesi = pv_kodetes.text.toString().trim()

        if (kodeSesi.isEmpty()){
            Toast.makeText(activity, "Masukan kode sesi terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

        viewModel.postTesTerbuka(kodeSesi)
    }

    private fun initAdapterHistory(data : List<HistoryTes>){
        val historyTestAdapter = HistoryTestAdapter()
        historyTestAdapter.setData(data)
        rv_test.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = historyTestAdapter
        }
    }

    private fun initLocalBroadcast() {
        context?.let {
            LocalBroadcastManager.getInstance(it).registerReceiver(
                mMessageReceiver,
                IntentFilter("testtalent")
            )
        }
    }

    private val mMessageReceiver: BroadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent) {
            if (context != null && isAdded) {
                initData()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        dismissProgressDialog()
    }

}