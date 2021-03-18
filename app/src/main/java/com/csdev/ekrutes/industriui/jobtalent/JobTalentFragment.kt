package com.csdev.ekrutes.industriui.jobtalent

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.view.inputmethod.EditorInfo
import android.widget.TextView.OnEditorActionListener
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Lowongan
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.filterlowongan.FilterActivity
import com.csdev.ekrutes.utils.Helper.logout
import com.csdev.ekrutes.utils.base.BaseFragment
import com.csdev.ekrutes.utils.ext.delay
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.csdev.ekrutes.utils.ext.startActivityWithFade
import com.google.android.material.bottomsheet.BottomSheetBehavior
import io.reactivex.disposables.CompositeDisposable
import kotlinx.android.synthetic.main.job_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel


/**
 * Created by Yudi Kurniyawan on 12/01/2021
 */
class JobTalentFragment : BaseFragment() {
    private var idKota = 0
    private var gajiDari = 0
    private var gajiSampai = 0
    private val codeFilter = 221
    private var judul = ""

    private val viewModel by viewModel<JobTalentViewModel>()
    private val compositeDisposable by lazy { CompositeDisposable() }
    private lateinit var adapter: JobAdapter
    private var lowongan_: List<Lowongan> = ArrayList()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.job_talent_fragment, container, false)

    override fun onInit() {
        initLocalBroadcast()
        lowongan_ = ArrayList()
        setupUI()
        initViewModel()
        initData()

        iv_qrscan.setOnClickListener {
            activity?.let { it1 -> startActivityWithFade(it1,QrScanActivity::class.java) }
        }

        efab_filter.setOnClickListener {
            val intent = Intent(activity, FilterActivity::class.java)
            startActivityForResult(intent, codeFilter)
        }

    }

    private fun setupUI() {
        rv_lowongan.layoutManager = LinearLayoutManager(context)
        adapter = JobAdapter(arrayListOf(), viewModel)
        rv_lowongan.adapter = adapter
    }

    private fun renderList(lowongan: List<Lowongan>) {
        adapter.addData(lowongan)
        adapter.notifyDataSetChanged()
    }

    private fun initViewModel() {
        viewModel.isExpired.observe(this, Observer {
            if (it){
                logout(activity as Activity)
            }
        })

        viewModel.homeData.observe(this, Observer {
            if (it != null) {
                it.result?.let { it1 -> renderList(it1) }
            }
        })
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
                    idKota = 0
                    gajiSampai = 0
                    gajiDari = 0
                    dismissProgressDialog()
                }
                NetworkState.ERROR -> {
                    idKota = 0
                    gajiSampai = 0
                    gajiDari = 0
                    dismissProgressDialog()
                }
                else -> {

                }
            }
        })

        et_cari_lowongan.setOnEditorActionListener(OnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                judul = et_cari_lowongan.text.toString()
                if (judul.length >= 3) {
                    if (idKota == 0){
                        viewModel.searchJobFilter(judul, gajiDari.toString(), gajiSampai.toString(), "")
                    }else{
                        viewModel.searchJobFilter(judul, gajiDari.toString(), gajiSampai.toString(), idKota.toString())
                    }
                } else {
                    Toast.makeText(context, "Harus lebih dari 3 karakter", Toast.LENGTH_SHORT)
                        .show()
                }
                return@OnEditorActionListener true
            }
            false
        })

        et_cari_lowongan.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun afterTextChanged(p0: Editable?) {
                judul = p0.toString()

                compositeDisposable.delay(200) {
                    if (judul.isEmpty()){
                        viewModel.getJobTalent()
                    }
                }
            }

        })

    }

    private fun initData() {
        viewModel.getJobTalent()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == codeFilter) {
                gajiDari = data?.getIntExtra("gajiDari", 0) as Int
                gajiSampai = data.getIntExtra("gajiSampai", 0)
                idKota = data.getIntExtra("idKota", 0)

                if (judul.isEmpty() && gajiDari == 0 && gajiSampai == 0 && idKota == 0){
                    viewModel.getJobTalent()
                    return
                }

                if (idKota == 0){
                    viewModel.searchJobFilter(judul, gajiDari.toString(), gajiSampai.toString(), "")
                }else{
                    viewModel.searchJobFilter(judul, gajiDari.toString(), gajiSampai.toString(), idKota.toString())
                }
            }
        }
    }

    private fun initLocalBroadcast() {
        context?.let {
            LocalBroadcastManager.getInstance(it).registerReceiver(
                mMessageReceiver,
                IntentFilter("jobtalent")
            )
        }
    }

    private val mMessageReceiver: BroadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent) {
            if (context != null && isAdded) {
                viewModel.getJobTalent()
            }
        }
    }

}