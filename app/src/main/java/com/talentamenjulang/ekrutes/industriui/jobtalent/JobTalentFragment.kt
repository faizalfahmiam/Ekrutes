package com.talentamenjulang.ekrutes.industriui.jobtalent

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.Lowongan
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.utils.base.BaseFragment
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.job_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 12/01/2021
 */
class JobTalentFragment : BaseFragment() {
    private val viewModel by viewModel<JobTalentViewModel>()
    private lateinit var adapter:JobAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.job_talent_fragment, container, false)

    override fun onInit() {
        setupUI()
        initViewModel()
    }
    private fun setupUI() {
        rv_lowongan.layoutManager = LinearLayoutManager(context)
        adapter = JobAdapter(arrayListOf())
        rv_lowongan.addItemDecoration(
            DividerItemDecoration(
                rv_lowongan.context,
                (rv_lowongan.layoutManager as LinearLayoutManager).orientation
            )
        )
        rv_lowongan.adapter = adapter
    }
    private fun renderList(lowongan: List<Lowongan>) {
        adapter.addData(lowongan)
        adapter.notifyDataSetChanged()
    }
    private fun initViewModel() {
        viewModel.homeData.observe(this, Observer {
            if (it!=null) {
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
                    context?.let { it1 -> showProgressDialog(it1, getString(R.string.str_menuunggu)) }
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

        viewModel.getJobTalent()
    }

}