package com.csdev.ekrutes.industriui.listnotifikasi.pesan

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.csdev.ekrutes.R
import com.csdev.ekrutes.industriui.listnotifikasi.ListNotifikasiViewModel
import com.csdev.ekrutes.utils.base.BaseFragment
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 31/05/2021
 */
class PesanFragment : BaseFragment(){

    private val viewModel by viewModel<ListNotifikasiViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.notif_fragment, container, false)

    override fun onInit() {
        initViewModel()
    }

    private fun initViewModel(){

    }

}