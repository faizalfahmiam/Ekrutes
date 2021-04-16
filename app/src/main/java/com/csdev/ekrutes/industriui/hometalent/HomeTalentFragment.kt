package com.csdev.ekrutes.industriui.hometalent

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
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Skor
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.hometalent.adapter.SkorAdapter
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.csdev.ekrutes.utils.Helper.enableGroupView
import com.csdev.ekrutes.utils.base.BaseFragment
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.home_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel
import uk.co.deanwild.materialshowcaseview.MaterialShowcaseSequence
import uk.co.deanwild.materialshowcaseview.MaterialShowcaseView
import uk.co.deanwild.materialshowcaseview.ShowcaseConfig


/**
 * Created by Yudi Kurniyawan on 12/01/2021
 */
class HomeTalentFragment : BaseFragment() {

    private val showcaseId = "ekrutesshow"

    private val viewModel by viewModel<HomeTalentViewModel>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.home_talent_fragment, container, false)

    override fun onInit() {
        presentShowcaseSequence()
        initViewModel()
        initLocalBroadcast()
        initClick()
        initData()
    }
    @SuppressLint("SetTextI18n")
    private fun initViewModel() {

        viewModel.totalNotif.observe(this, Observer {
            if (it != null) {
                if (it.jumlahNotif > 0) {
                    civ_badge1.visibility = View.VISIBLE
                } else {
                    civ_badge1.visibility = View.GONE
                }
            }
        })

        viewModel.homeData.observe(this, Observer {
            if (it != null) {

                Glide.with(this)
                    .load(it.urlFoto)
                    .placeholder(R.drawable.img_profil_default)
                    .error(R.drawable.img_profil_default)
                    .into(iv_user)

                if (it.nama != null) {
                    tv_nama.text = it.nama
                }

                if (it.pengalaman != null) {
                    tv_bidang.text = it.pengalaman
                } else {
                    tv_bidang.text = ""
                }

                if (it.jumlahLamaran != null) {
                    tv_jumlah_lamaran.text = it.jumlahLamaran.toString()
                }

                if (it.jumlahBookmark != null) {
                    tv_jumlah_bookmark.text = it.jumlahBookmark.toString()
                }

                if (it.persentase != null) {
                    tv_jumlah_profile.text = it.persentase.toString() + "%"
                }

                if (it.jadwalUndanganTerdekat != null) {
                    if (it.jadwalUndanganTerdekat?.isNotEmpty() as Boolean) {
                        tv_belum_ada_wawancara.text = it.jadwalUndanganTerdekat
                    } else {
                        tv_belum_ada_wawancara.text = "Belum ada wawancara"
                    }
                }

                if (it.skor != null) {
                    if (it.skor!!.isNotEmpty()) {
                        it.skor?.let { it1 -> renderList(it1) }
                        cl_nodata.visibility = View.GONE
                    } else {
                        cl_nodata.visibility = View.VISIBLE
                    }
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
        viewModel.getHomeTalent()
        viewModel.getTotalNotif()
    }

    private fun initClick() {
        cv_lamaran.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_lamaranTalentFragment)
        }

        cv_bookmark.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_bookmarkTalentFragment)
        }

        cv_profil.setOnClickListener {
            //MaterialShowcaseView.resetSingleUse(activity, showcaseId)
            findNavController().navigate(R.id.action_menuIndustriFragment_to_profileTalentFragment)
        }
        iv_user.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_profileTalentFragment)
        }
        cv_wawancara.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_wawancaraTalentFragment)
        }

        iv_more_menu.setOnClickListener {
            (activity as MainIndustriActivity).initMenuTalent()
            (activity as MainIndustriActivity).getTotalNotif()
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
                initData()
            }
        }

    }

    private fun renderList(data: List<Skor>) {

        val skorAdapter = SkorAdapter()

        skorAdapter.setData(data)

        rv_skor.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = skorAdapter
        }

        skorAdapter.notifyDataSetChanged()
    }

    private fun presentShowcaseSequence() {
        val config = ShowcaseConfig()
        config.delay = 200
        config.renderOverNavigationBar = true
        val sequence = MaterialShowcaseSequence(activity, showcaseId)

        if (sequence.hasFired()){
            enableGroupView(nsv_home, true)
        }else{
            enableGroupView(nsv_home, false)
        }

        sequence.setOnItemShownListener { _, position ->
            if (position == 4){
                enableGroupView(nsv_home, true)
            }
        }

        sequence.setConfig(config)

        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(iv_more_menu)
                .setMaskColour(
                    (ContextCompat.getColor(
                        requireContext(),
                        R.color.colorPrimaryTransparent
                    ))
                )
                .setDismissOnTouch(true)
                .setContentText("Notifikasi, pengaturan, dan keluar dari akun terdapat pada menu ini.")
                .build()
        )

        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(cv_profil)
                .setMaskColour(
                    (ContextCompat.getColor(
                        requireContext(),
                        R.color.colorPrimaryTransparent
                    ))
                )
                .setDismissOnTouch(true)
                .setContentText("Lakukan pengisian data-data pribadi anda sebelum melamar pekerjaan pada menu ini.")
                .build()
        )

        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(cv_lamaran)
                .setMaskColour(
                    (ContextCompat.getColor(
                        requireContext(),
                        R.color.colorPrimaryTransparent
                    ))
                )
                .setDismissOnTouch(true)
                .setContentText("Status lamaran dapat anda lihat pada menu ini.")
                .build()
        )

        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(cv_bookmark)
                .setMaskColour(
                    (ContextCompat.getColor(
                        requireContext(),
                        R.color.colorPrimaryTransparent
                    ))
                )
                .setDismissOnTouch(true)
                .setContentText("Daftar pekerjaan yang telah disimpan dapat anda lihat pada menu ini.")
                .build()
        )

        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(cv_wawancara)
                .setMaskColour(
                    (ContextCompat.getColor(
                        requireContext(),
                        R.color.colorPrimaryTransparent
                    ))
                )
                .setDismissOnTouch(true)
                .setContentText("Undangan wawancara dan waktu undangan tes dapat anda lihat pada menu ini.")
                .withRectangleShape()
                .build()
        )

        sequence.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        dismissProgressDialog()
    }
}