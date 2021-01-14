package com.talentamenjulang.ekrutes.industriui.hometalent

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Observer
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.talentamenjulang.ekrutes.utils.base.BaseFragment
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.bottom_sheet_login_talent.*
import kotlinx.android.synthetic.main.home_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 12/01/2021
 */
class HomeTalentFragment : BaseFragment() {

    private val viewModel by viewModel<HomeTalentViewModel>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.home_talent_fragment, container, false)

    override fun onInit() {
        initViewModel()
    }

    @SuppressLint("SetTextI18n")
    private fun initViewModel() {
        viewModel.homeData.observe(this, Observer {
            if (it!=null) {
                tv_nama.text = it.nama
                tv_bidang.text = it.pengalaman
                tv_jumlah_lamaran.text = it.jumlahLamaran.toString()
                tv_jumlah_bookmark.text = it.jumlahBookmark.toString()
                tv_jumlah_profile.text = it.persentase.toString()+"%"
                if(it.jadwalUndanganTerdekat?.isNotEmpty() as Boolean){
                    tv_belum_ada_wawancara.text = it.jadwalUndanganTerdekat
                }
                else{
                    tv_belum_ada_wawancara.text = "Belum ada wanwancara"
                }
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

        viewModel.getHomeTalent()
    }

}