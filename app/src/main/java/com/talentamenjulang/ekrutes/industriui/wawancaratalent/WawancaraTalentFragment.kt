package com.talentamenjulang.ekrutes.industriui.wawancaratalent

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.ListWawancara
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.detailwawancara.DetailWawancaraActivity
import com.talentamenjulang.ekrutes.utils.base.BaseFragment
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.wawancara_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 14/01/2021
 */
class WawancaraTalentFragment : BaseFragment() {

    private val viewModel by viewModel<WawancaraViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.wawancara_talent_fragment, container, false)

    override fun onInit() {
        initViewModel()
        handleBackPressed()
        initToolbarClick()
    }

    private fun initToolbarClick() {
        toolbar.setNavigationOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun initViewModel() {
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(activity, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.dataWawancara.observe(this, Observer {
            if (it.isNotEmpty()){
                inc_no_data.visibility = View.GONE
                initAdapterWawancara(it)
            }else{
                inc_no_data.visibility = View.VISIBLE
            }
        })

        viewModel.networkState.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(requireContext(), getString(R.string.str_menuunggu))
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

    private fun initData() {
        viewModel.getListWawancara()
    }

    private fun initAdapterWawancara(data: List<ListWawancara>) {
        val wawancaraAdapter = WawancaraAdapter(
            onItemClicked = { wawancara, _ ->
                val intent = Intent(activity, DetailWawancaraActivity::class.java)
                intent.putExtra("idUndangan", wawancara.idUndangan)
                intent.putExtra("statusUndangan", wawancara.statusUndangan)
                startActivity(intent)
            }
        )

        wawancaraAdapter.setData(data)

        rv_wawancara.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = wawancaraAdapter
        }
    }

    private fun handleBackPressed() {
        val onBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                findNavController().popBackStack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(this, onBackPressedCallback)
    }

    override fun onResume() {
        super.onResume()
        initData()
        handleBackPressed()
    }
}