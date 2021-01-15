package com.talentamenjulang.ekrutes.industriui.hometalent

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.transition.AutoTransition
import android.transition.TransitionManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.lifecycle.Observer
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.navigation.Navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.talentamenjulang.ekrutes.App
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.talentamenjulang.ekrutes.utils.base.BaseFragment
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.doExitApp
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.bottom_sheet_login_talent.*
import kotlinx.android.synthetic.main.home_talent_fragment.*
import kotlinx.android.synthetic.main.home_talent_fragment.tv_nama
import kotlinx.android.synthetic.main.menu_industri_fragment.*
import kotlinx.android.synthetic.main.side_menu_talent.*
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
        initLocalBroadcast()
        initViewModel()
        initClick()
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

    private fun initClick(){
        cv_lamaran.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_lamaranTalentFragment)
        }

        cv_bookmark.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_bookmarkTalentFragment)
        }

        cv_profil.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_profileTalentFragment)
        }

        cv_wawancara.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_wawancaraTalentFragment)
        }

        iv_more_menu.setOnClickListener {
            (activity as MainIndustriActivity).initMenuTalent()
        }

    }

    private fun initLocalBroadcast() {
        context?.let {
            LocalBroadcastManager.getInstance(it).registerReceiver(
                mMessageReceiver,
                IntentFilter("hometalent")
            )
        }
    }

    private val mMessageReceiver: BroadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent) {
            if (context != null && isAdded) {
                viewModel.getHomeTalent()
            }
        }
    }

}