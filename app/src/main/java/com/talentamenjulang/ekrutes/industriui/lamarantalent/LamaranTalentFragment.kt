package com.talentamenjulang.ekrutes.industriui.lamarantalent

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
import com.talentamenjulang.ekrutes.data.model.ListLamaran
import com.talentamenjulang.ekrutes.data.model.ListWawancara
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.wawancaratalent.WawancaraAdapter
import com.talentamenjulang.ekrutes.utils.base.BaseFragment
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.lamaran_talent_fragment.*
import kotlinx.android.synthetic.main.lamaran_talent_fragment.inc_no_data
import kotlinx.android.synthetic.main.lamaran_talent_fragment.toolbar
import kotlinx.android.synthetic.main.wawancara_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel


/**
 * Created by Yudi Kurniyawan on 14/01/2021
 */
class LamaranTalentFragment : BaseFragment() {

    private val viewModel by viewModel<LamaranViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.lamaran_talent_fragment, container, false)

    override fun onInit() {
        handleBackPressed()
        initViewModel()
        initToolbarClick()
    }

    private fun initToolbarClick(){
        toolbar.setNavigationOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun initViewModel() {
        viewModel.isUpdate.observe(this, Observer {
            if (it) {
                viewModel.isUpdate.postValue(false)
                initData()
            }
        })

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(activity, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.dataLamaran.observe(this, Observer {
            if (it.isNotEmpty()){
                inc_no_data.visibility = View.GONE
                initAdapterLamaran(it)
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
        viewModel.getListLamaran()
    }

    private fun initAdapterLamaran(data: List<ListLamaran>) {
        val lamaranAdapter = LamaranAdapter(
            onItemClicked = { lamaran, _ ->
                viewModel.postBatalkanLamaran(lamaran.idApply)
            }
        )

        lamaranAdapter.setData(data)

        rv_lamaran.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = lamaranAdapter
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