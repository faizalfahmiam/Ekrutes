package com.csdev.ekrutes.industriui.profiletalent

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.*
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentActivity
import com.csdev.ekrutes.industriui.profiletalent.adapter.ProfileBahasaAdapter
import com.csdev.ekrutes.industriui.profiletalent.adapter.ProfileKeahlianAdapter
import com.csdev.ekrutes.industriui.profiletalent.adapter.ProfilePendidikanAdapter
import com.csdev.ekrutes.industriui.profiletalent.adapter.ProfilePengalamanAdapter
import com.csdev.ekrutes.utils.CurrencyHelper.RupiahFormat
import com.csdev.ekrutes.utils.base.BaseFragment
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.csdev.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.profile_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 14/01/2021
 */
class ProfileTalentFragment : BaseFragment() {

    private val viewModel by viewModel<ProfileTalentViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.profile_talent_fragment, container, false)

    override fun onInit() {
        handleBackPressed()
        initViewModel()
        initClick()
    }

    private fun initClick() {
        iv_back.setOnClickListener {
            findNavController().navigateUp()
        }
        iv_edit.setOnClickListener {
            startActivityWithFade(requireActivity(), EditProfileTalentActivity::class.java)
        }
    }

    private fun initViewModel() {

        viewModel.profileTalent.observe(this, Observer {
            if (it != null) {
                initView(it)
            }
        })

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(activity, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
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

    @SuppressLint("SetTextI18n")
    private fun initView(profileTalent: ProfileTalent) {
        tv_nama.text = profileTalent.infoPribadiProfile.namaLengkap

        if (profileTalent.infoPribadiProfile.umur != "0") {
            tv_umur.text = profileTalent.infoPribadiProfile.umur + " Tahun"
        }

        if (profileTalent.infoPribadiProfile.gajiHarapan != null) {
            tv_salary.text = RupiahFormat(profileTalent.infoPribadiProfile.gajiHarapan)
        } else {
            tv_salary.text = RupiahFormat("0")
        }

        if (profileTalent.infoPribadiProfile.lokasiHarapan.isNotEmpty()) {
            tv_lokasi.text = profileTalent.infoPribadiProfile.lokasiHarapan
        } else {
            tv_lokasi.text = "Belum ada"
        }

        tv_nohp.text = profileTalent.infoPribadiProfile.notelpon
        tv_email.text = profileTalent.infoPribadiProfile.email

        if (profileTalent.infoPribadiProfile.alamatLengkap != null) {
            tv_alamat.text = profileTalent.infoPribadiProfile.alamatLengkap
            tv_alamat.visibility = View.VISIBLE
        }

        if (profileTalent.infoPribadiProfile.posisi != null) {
            tv_bidang.text = profileTalent.infoPribadiProfile.posisi
        }

        if (profileTalent.pengalamanProfile.isNotEmpty()) {
            inc_no_data_pengalaman.visibility = View.GONE
            rv_pengalaman.visibility = View.VISIBLE
            initAdapterPengalaman(profileTalent.pengalamanProfile)
        } else {
            rv_pengalaman.visibility = View.GONE
            inc_no_data_pengalaman.visibility = View.VISIBLE
        }

        if (profileTalent.pendidikanProfile.isNotEmpty()) {
            inc_no_data_pendidikan.visibility = View.GONE
            rv_pendidikan.visibility = View.VISIBLE
            initAdapterPendidikan(profileTalent.pendidikanProfile)
        } else {
            rv_pendidikan.visibility = View.GONE
            inc_no_data_pendidikan.visibility = View.VISIBLE
        }

        if (profileTalent.keahlianProfile.isNotEmpty()) {
            inc_no_data_keahlian.visibility = View.GONE
            rv_keahlian.visibility = View.VISIBLE
            initAdapterKeahlian(profileTalent.keahlianProfile)
        } else {
            rv_keahlian.visibility = View.GONE
            inc_no_data_keahlian.visibility = View.VISIBLE
        }

        if (profileTalent.bahasaProfile.isNotEmpty()) {
            inc_no_data_bahasa.visibility = View.GONE
            rv_bahasa.visibility = View.VISIBLE
            initAdapterBahasa(profileTalent.bahasaProfile)
        } else {
            rv_bahasa.visibility = View.GONE
            inc_no_data_bahasa.visibility = View.VISIBLE
        }

        Glide.with(context as Context).load(profileTalent.infoPribadiProfile.urlFotoProfile)
            .into(iv_profile)

    }

    private fun initAdapterPengalaman(data: List<PengalamanProfile>) {
        val profilePengalamanAdapter = ProfilePengalamanAdapter(
            onItemClicked = { _, _ ->

            }
        )

        profilePengalamanAdapter.setData(data)

        rv_pengalaman.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = profilePengalamanAdapter
        }

    }

    private fun initAdapterPendidikan(data: List<PendidikanProfile>) {
        val profilePendidikanAdapter = ProfilePendidikanAdapter(
            onItemClicked = { _, _ ->

            }
        )

        profilePendidikanAdapter.setData(data)

        rv_pendidikan.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = profilePendidikanAdapter
        }

    }

    private fun initAdapterKeahlian(data: List<KeahlianProfile>) {
        val profileKeahlianAdapter = ProfileKeahlianAdapter(
            onItemClicked = { _, _ ->

            }
        )

        profileKeahlianAdapter.setData(data)

        rv_keahlian.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = profileKeahlianAdapter
        }

    }

    private fun initAdapterBahasa(data: List<BahasaProfile>) {
        val profileBahasaAdapter = ProfileBahasaAdapter(
            onItemClicked = { _, _ ->

            }
        )

        profileBahasaAdapter.setData(data)

        rv_bahasa.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = profileBahasaAdapter
        }

    }

    private fun initData() {
        viewModel.getProfileTalent()
    }

    private fun handleBackPressed() {
        val onBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                findNavController().navigateUp()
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