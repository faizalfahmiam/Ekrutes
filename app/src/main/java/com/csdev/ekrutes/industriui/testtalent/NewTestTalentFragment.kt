package com.csdev.ekrutes.industriui.testtalent

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Skor
import com.csdev.ekrutes.data.model.Skors
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.historytes.HistoryTesActivity
import com.csdev.ekrutes.industriui.testtalent.adapter.DeskripsiSkorAdapter
import com.csdev.ekrutes.industriui.testtalent.adapter.SkorAdapter
import com.csdev.ekrutes.industriui.testtalent.daftartes.DaftarTesActivity
import com.csdev.ekrutes.industriui.undangantes.UndanganTesActivity
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import com.csdev.ekrutes.utils.Helper.enableGroupView
import com.csdev.ekrutes.utils.base.BaseFragment
import com.csdev.ekrutes.utils.ext.*
import com.google.android.material.bottomsheet.BottomSheetBehavior
import io.reactivex.disposables.CompositeDisposable
import kotlinx.android.synthetic.main.bottom_sheet_ikuti_tes.*
import kotlinx.android.synthetic.main.bottom_sheet_lakukan_tes.*
import kotlinx.android.synthetic.main.test_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel
import uk.co.deanwild.materialshowcaseview.MaterialShowcaseSequence
import uk.co.deanwild.materialshowcaseview.MaterialShowcaseView
import uk.co.deanwild.materialshowcaseview.ShowcaseConfig

/**
 * Created by Yudi Kurniyawan on 12/01/2021
 */
class NewTestTalentFragment : BaseFragment() {

    private val showcaseId = "tesshow"

    private val viewModel by viewModel<TestTalentViewModel>()
    private val compositeDisposable by lazy { CompositeDisposable() }
    private lateinit var bottomSheetBehaviorTesTerbuka: BottomSheetBehavior<*>
    private lateinit var bottomSheetBehaviorLakukanTes: BottomSheetBehavior<*>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.test_talent_fragment, container, false)

    override fun onInit() {
        presentShowcaseSequence()
        initViewModel()
        initBottomSheet()
        initClick()
    }

    @SuppressLint("SetTextI18n")
    private fun initViewModel() {
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.dataUrl.observe(this, Observer {
            if (it.isNotEmpty()) {
                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(it))
                startActivity(browserIntent)
            }
        })

        viewModel.tesTerbuka.observe(this, Observer {
            if (it != null) {
                val intent = Intent(activity, WebviewTesActivity::class.java)
                intent.putExtra("url", it.url)
                intent.putExtra("idSesi", it.idSesi)
                startActivity(intent)
            }
        })

        viewModel.skorDataBasicTest.observe(this, Observer {
            if (!it.skor.isNullOrEmpty()) {
                initAdapterSkorBasicTest(it.skor)
            }
        })
        viewModel.deskripsiSkorTalent.observe(this, Observer {
            if (!it.skor.isNullOrEmpty()) {
                initAdapterDeskripsiTes(it.skor)
            }
        })

        viewModel.networkStateTes.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    /*context?.let { it1 ->
                        showProgressDialog(
                            it1,
                            getString(R.string.str_menuunggu)
                        )
                    }*/
                }
                NetworkState.SUCCESS -> {
                    //dismissProgressDialog()
                    ll_transparant.visibility = View.GONE
                    bottomSheetBehaviorTesTerbuka.hide()
                    pv_kodetes.text = null
                }
                NetworkState.FAILED -> {
                    //dismissProgressDialog()
                }
                NetworkState.ERROR -> {
                    //dismissProgressDialog()
                }
                else -> {

                }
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
        viewModel.getDeskripsiSkorTalent()
    }

    private fun initClick() {
        ll_transparant.setOnClickListener {
            ll_transparant.visibility = View.GONE
            if (bottomSheetBehaviorTesTerbuka.isExpand()) {
                bottomSheetBehaviorTesTerbuka.hide()
            } else if (bottomSheetBehaviorLakukanTes.isExpand()) {
                bottomSheetBehaviorLakukanTes.hide()
            }

        }

//        tv_tes_dengan_kode.setOnClickListener {
//            ll_transparant.visibility = View.VISIBLE
//            bottomSheetBehaviorLakukanTes.expand(compositeDisposable)
//        }

        tv_tes_dengan_kode.setOnClickListener {
            ll_transparant.visibility = View.VISIBLE
            bottomSheetBehaviorLakukanTes.hide()
            bottomSheetBehaviorTesTerbuka.expand(compositeDisposable)
        }

        cv_basic_tes.setOnClickListener {
            bottomSheetBehaviorLakukanTes.hide()
            ll_transparant.visibility = View.GONE
            compositeDisposable.delay(200) {
                val intent = Intent(activity, DaftarTesActivity::class.java)
                startActivity(intent)
            }
        }

        btn_kerjakan.setOnClickListener {
            postTesTerbuka()
        }

        tv_daftartes.setOnClickListener {
            val intent = Intent(activity, HistoryTesActivity::class.java)
            startActivity(intent)
        }

        tv_undangan_tes.setOnClickListener {
            val intent = Intent(activity, UndanganTesActivity::class.java)
            startActivity(intent)
        }
        tv_downlad.setOnClickListener {
            viewModel.downloadReport()
        }
    }

    private fun initBottomSheet() {
        //Bottom Sheet Ikuti Tes
        bottomSheetBehaviorLakukanTes = BottomSheetBehavior.from(cl_bottomsheet_lakukantes)
        bottomSheetBehaviorLakukanTes.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onSlide(p0: View, p1: Float) {
            }

            @SuppressLint("SwitchIntDef")
            override fun onStateChanged(p0: View, p1: Int) {
                when (p1) {
                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        ll_transparant.visibility = View.GONE
                        bottomSheetBehaviorLakukanTes.hide()
                    }
                }
            }

        })
        bottomSheetBehaviorLakukanTes.hide()

        //Bottom Sheet Tes Terbuka
        bottomSheetBehaviorTesTerbuka = BottomSheetBehavior.from(cl_bottomsheet_testerbuka)
        bottomSheetBehaviorTesTerbuka.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onSlide(p0: View, p1: Float) {
            }

            @SuppressLint("SwitchIntDef")
            override fun onStateChanged(p0: View, p1: Int) {
                when (p1) {
                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        ll_transparant.visibility = View.GONE
                        bottomSheetBehaviorTesTerbuka.hide()
                    }
                }
            }

        })
        bottomSheetBehaviorTesTerbuka.hide()
    }

    private fun postTesTerbuka() {
        val kodeSesi = pv_kodetes.text.toString().trim()

        if (kodeSesi.isEmpty()) {
            Toast.makeText(activity, "Masukan kode sesi terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

        viewModel.postTesTerbuka(kodeSesi)
    }

    private fun initAdapterSkorBasicTest(data: List<Skor>?) {
        val skorAdapter = SkorAdapter()
        skorAdapter.setData(data)
        rv_skor.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = skorAdapter
        }
    }
    private fun initAdapterDeskripsiTes(data: List<Skors>?) {
        val skorAdapter = DeskripsiSkorAdapter()
        skorAdapter.setData(data)
        rv_skor.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = skorAdapter
        }
    }
    private fun presentShowcaseSequence() {
        val config = ShowcaseConfig()
        config.delay = 200
        config.renderOverNavigationBar = true
        val sequence = MaterialShowcaseSequence(activity, showcaseId)

        if (sequence.hasFired()) {
            enableGroupView(cl_maintes, true)
        } else {
            enableGroupView(cl_maintes, false)
        }

        sequence.setOnItemShownListener { _, position ->
            if (position == 3) {
                enableGroupView(cl_maintes, true)
            }
        }

        sequence.setConfig(config)

        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(efab_ikuti_test)
                .setMaskColour(
                    (ContextCompat.getColor(
                        requireContext(),
                        R.color.colorPrimaryTransparent
                    ))
                )
                .setDismissOnTouch(true)
                .withCircleShape()
                .setContentText("Download hasil tes anda")
                .build()
        )



        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(tv_daftartes)
                .setMaskColour(
                    (ContextCompat.getColor(
                        requireContext(),
                        R.color.colorPrimaryTransparent
                    ))
                )
                .setDismissOnTouch(true)
                .setContentText("Riwayat tes yang pernah di kerjakan dapat anda lihat pada menu ini.")
                .build()
        )

        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(tv_tes_dengan_kode)
                .setMaskColour(
                    (ContextCompat.getColor(
                        requireContext(),
                        R.color.colorPrimaryTransparent
                    ))
                )
                .setDismissOnTouch(true)
                .setContentText("Lakukan pengerjaan tes dengan memasukan kode tes.")
                .build()
        )

        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(tv_undangan_tes)
                .setMaskColour(
                    (ContextCompat.getColor(
                        requireContext(),
                        R.color.colorPrimaryTransparent
                    ))
                )
                .setDismissOnTouch(true)
                .setContentText("Undangan tes perusahaan yang dikirimkan kepada anda, dapat dilihat pada menu ini.")
                .build()
        )

        sequence.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        dismissProgressDialog()
    }

    override fun onResume() {
        super.onResume()
        initData()
    }
}