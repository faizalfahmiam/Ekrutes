package com.csdev.ekrutes.industriui.testtalent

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
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Skor
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.historytes.HistoryTesActivity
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
import kotlinx.android.synthetic.main.bottom_sheet_ikuti_tes.cl_bottomsheet_testerbuka
import kotlinx.android.synthetic.main.bottom_sheet_lakukan_tes.*
import kotlinx.android.synthetic.main.test_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel
import uk.co.deanwild.materialshowcaseview.MaterialShowcaseSequence
import uk.co.deanwild.materialshowcaseview.MaterialShowcaseView
import uk.co.deanwild.materialshowcaseview.ShowcaseConfig

/**
 * Created by Yudi Kurniyawan on 12/01/2021
 */
class TestTalentFragment : BaseFragment() {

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
        initLocalBroadcast()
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

        viewModel.networkStateTes.observe(this, Observer {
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
                    ll_transparant.visibility = View.GONE
                    bottomSheetBehaviorTesTerbuka.hide()
                    pv_kodetes.text = null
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
        viewModel.getSkorBasicTest()
    }

    private fun initClick() {
        ll_transparant.setOnClickListener {
            ll_transparant.visibility = View.GONE
            if (bottomSheetBehaviorTesTerbuka.isExpand()){
                bottomSheetBehaviorTesTerbuka.hide()
            }else if (bottomSheetBehaviorLakukanTes.isExpand()){
                bottomSheetBehaviorLakukanTes.hide()
            }

        }

        efab_ikuti_test.setOnClickListener {
            ll_transparant.visibility = View.VISIBLE
            bottomSheetBehaviorLakukanTes.expand(compositeDisposable)
        }

        cv_tes_terbuka.setOnClickListener {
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

        cv_history_test.setOnClickListener {
            val intent = Intent(activity, HistoryTesActivity::class.java)
            startActivity(intent)
        }

        cv_undangan_test.setOnClickListener {
            val intent = Intent(activity, UndanganTesActivity::class.java)
            startActivity(intent)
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
                .setContentText("Lakukan pengerjaan tes (Basic Tes) terlebih dahulu yang ada di dalam fitur ini untuk melengkapi data melamar.")
                .build()
        )

        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(horizontal_sv)
                .setMaskColour(
                    (ContextCompat.getColor(
                        requireContext(),
                        R.color.colorPrimaryTransparent
                    ))
                )
                .setDismissOnTouch(true)
                .setContentText("Hasil tes yang telah anda kerjakan dapat di lihat pada menu ini")
                .withRectangleShape()
                .build()
        )

        sequence.addSequenceItem(
            MaterialShowcaseView.Builder(activity)
                .setTarget(cv_history_test)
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
                .setTarget(cv_undangan_test)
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

    private fun initLocalBroadcast() {
        context?.let {
            LocalBroadcastManager.getInstance(it).registerReceiver(
                mMessageReceiver,
                IntentFilter("testtalent")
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

    override fun onDestroy() {
        super.onDestroy()
        dismissProgressDialog()
    }

    override fun onResume() {
        super.onResume()
        initData()
    }
}