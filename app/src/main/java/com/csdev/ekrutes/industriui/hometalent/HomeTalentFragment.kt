package com.csdev.ekrutes.industriui.hometalent

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Artikel
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.detailartikel.DetailArtikelActivity
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.csdev.ekrutes.industriui.testtalent.daftartes.DaftarTesActivity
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

    companion object{
        const val showcaseId = "ekrutesshow"
    }

    private val viewModel by viewModel<HomeTalentViewModel>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.home_talent_fragment, container, false)

    override fun onInit() {
        presentShowcaseSequence()
        initViewModel()
        initClick()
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

                if (!it.pengalaman.isNullOrEmpty()) {
                    tv_bidang.text = it.pengalaman
                } else {
                    tv_bidang.text = "Belum Ada"
                }

                if (it.jumlahLamaran != null) {
                    tv_jumlah_lamaran.text = it.jumlahLamaran.toString()
                }

                if (it.jumlahBookmark != null) {
                    tv_jumlah_bookmark.text = it.jumlahBookmark.toString()
                }

                if (it.jumlahUndangan != null) {
                    tv_jumlah_wawancara.text = it.jumlahUndangan.toString()
                }

                if (it.persentase != null) {
                    val persentase = it.persentase ?: 0
                    tv_progress_profile.text = it.persentase.toString() + "%"
                    pb_profile.progress = persentase
                }

                if (it.persentaseBasicTest != null) {
                    val persentase = it.persentaseBasicTest ?: 0
                    tv_progress_skor.text = it.persentaseBasicTest.toString() + "%"
                    pb_skor.progress = persentase
                }

            }
        })

        viewModel.dataArtikel.observe(this, Observer {
            if (it != null){
                val listArtikel = it.data as List<Artikel>
                if (listArtikel.isNotEmpty()){
                    initAdapterArtikel(listArtikel)
                }
            }
        })

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            }
        })

        /*viewModel.networkStateIndustri.observe(this, Observer {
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
        })*/
    }

    private fun initData() {
        viewModel.getHomeTalent()
        viewModel.getTotalNotif()
        viewModel.getArtikel(perPage = 10, page = 1)
    }

    private fun initClick() {
        cl_cv_lamaran.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_lamaranTalentFragment)
        }

        cl_cv_bookmark.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_bookmarkTalentFragment)
        }

        cl_cv_wawancara.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_wawancaraTalentFragment)
        }

        cl_cv_profile.setOnClickListener {
            // Untuk reset shared preference gunakan : MaterialShowcaseView.resetSingleUse(activity, showcaseId)
            findNavController().navigate(R.id.action_menuIndustriFragment_to_profileTalentFragment)
        }

        cl_cv_skor.setOnClickListener {
            val intent = Intent(activity, DaftarTesActivity::class.java)
            startActivity(intent)
        }

        iv_user.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_profileTalentFragment)
        }

        tv_nama.setOnClickListener {
            findNavController().navigate(R.id.action_menuIndustriFragment_to_profileTalentFragment)
        }

        iv_more_menu.setOnClickListener {
            (activity as MainIndustriActivity).initMenuTalent()
            (activity as MainIndustriActivity).getTotalNotif()
        }

    }

    private fun initAdapterArtikel(data: List<Artikel>) {
        val artikelAdapter = ArtikelAdapter(onItemClicked = { artikel, _ ->
            val intent = Intent(context, DetailArtikelActivity::class.java)
            intent.putExtra("idPost", artikel.idArtikel)
            startActivity(intent)
        })

        artikelAdapter.setData(data)

        rv_artikel.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = artikelAdapter
        }
    }

    private fun presentShowcaseSequence() {
        val config = ShowcaseConfig()
        config.delay = 200
        config.renderOverNavigationBar = true
        val sequence = MaterialShowcaseSequence(activity, showcaseId)

        if (sequence.hasFired()) {
            enableGroupView(cl_home, true)
        } else {
            enableGroupView(cl_home, false)
        }

        sequence.setOnItemShownListener { _, position ->
            if (position == 5) {
                enableGroupView(cl_home, true)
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
                .setTarget(cl_cv_profile)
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
                .setTarget(cl_cv_skor)
                .setMaskColour(
                    (ContextCompat.getColor(
                        requireContext(),
                        R.color.colorPrimaryTransparent
                    ))
                )
                .setDismissOnTouch(true)
                .setContentText("Lakukan pengerjaan basic tes terlebih dahulu sebelum melamar pekerjaan pada menu ini.")
                .build()
        )

        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(cl_cv_lamaran)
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
                .setTarget(cl_cv_bookmark)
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
                .setTarget(cl_cv_wawancara)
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

    override fun onResume() {
        super.onResume()
        initData()
    }

    override fun onDestroy() {
        super.onDestroy()
        dismissProgressDialog()
    }
}