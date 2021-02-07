package com.csdev.ekrutes.industriui.hometalent

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.SparseIntArray
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.navigation.fragment.findNavController
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.csdev.ekrutes.utils.base.BaseFragment
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.github.mikephil.charting.animation.Easing
import com.github.mikephil.charting.components.AxisBase
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.components.YAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.RadarData
import com.github.mikephil.charting.data.RadarDataSet
import com.github.mikephil.charting.data.RadarEntry
import com.github.mikephil.charting.formatter.IAxisValueFormatter
import com.github.mikephil.charting.formatter.IValueFormatter
import com.github.mikephil.charting.interfaces.datasets.IRadarDataSet
import com.github.mikephil.charting.utils.ViewPortHandler
import kotlinx.android.synthetic.main.home_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel


/**
 * Created by Yudi Kurniyawan on 12/01/2021
 */
class HomeTalentFragment : BaseFragment() {
    var radarData: RadarData? = null
    var radarDataSet: RadarDataSet? = null
    var radarEntries: ArrayList<RadarEntry>? = null

    private val scores = SparseIntArray(5)
    private val entries: ArrayList<RadarEntry> = ArrayList()
    private val dataSets: ArrayList<IRadarDataSet> = ArrayList()
    private val factors = SparseIntArray(5)
    private val viewModel by viewModel<HomeTalentViewModel>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.home_talent_fragment, container, false)

    override fun onInit() {
        factors.append(1, R.string.nama_1)
        factors.append(2, R.string.nama_1)
        factors.append(3, R.string.nama_1)
        factors.append(4, R.string.nama_1)
        factors.append(5, R.string.nama_1)
        initRadar()
        initdataR()
        initData()
        initViewModel()
        initLocalBroadcast()
        initClick()
    }
    fun initRadar(){
        val xAxis: XAxis = mChart.xAxis
        xAxis.xOffset = 0f
        xAxis.yOffset = 0f
        xAxis.textSize = 8f
        xAxis.valueFormatter = object : IAxisValueFormatter {
            private val mFactors = arrayOf(
                getString(factors[1]), getString(factors[2]),
                getString(factors[3]), getString(factors[4]), getString(factors[5])
            )

            override fun getFormattedValue(value: Float, axis: AxisBase): String {
                return mFactors[value.toInt() % mFactors.size]
            }

            val decimalDigits: Int
                get() = 0
        }

        val yAxis: YAxis = mChart.yAxis
        yAxis.axisMinimum = 0f
        yAxis.axisMaximum = 50f
        yAxis.textSize = 9f
        yAxis.setLabelCount(5, false)
        yAxis.setDrawLabels(false)
        mChart.webColorInner = resources.getColor(R.color.colorTextDisabled)
        mChart.webColor = resources.getColor(R.color.colorTextDisabled)
        mChart.legend.isEnabled = false
        mChart.description.isEnabled = false
        mChart.animateXY(
            1400, 1400,
            Easing.EasingOption.EaseInOutQuad,
            Easing.EasingOption.EaseInOutQuad
        )
    }
    fun initdataR(){
        scores.clear()
        scores.append(1, 18)
        scores.append(2, 26)
        scores.append(3, 35)
        scores.append(4, 40)
        scores.append(5, 48)

        drawChart()
    }
    private fun drawChart() {
        entries.clear()
        for (i in 1..5) {
            entries.add(RadarEntry(scores[i].toFloat()))
        }
        val dataSet = RadarDataSet(entries, "")
        dataSet.color = R.color.colorPrimary
        dataSet.setDrawFilled(true)
        dataSets.add(dataSet)
        val data = RadarData(dataSets)
        data.setValueTextSize(8f)
        data.setValueFormatter { value, entry, dataSetIndex, viewPortHandler ->
            value.toString().toString()
        }
        mChart.data = data
        mChart.invalidate()
    }
    @SuppressLint("SetTextI18n")
    private fun initViewModel() {

        viewModel.homeData.observe(this, Observer {
            if (it != null) {
                tv_nama.text = it.nama
                tv_bidang.text = it.pengalaman
                tv_jumlah_lamaran.text = it.jumlahLamaran.toString()
                tv_jumlah_bookmark.text = it.jumlahBookmark.toString()
                tv_jumlah_profile.text = it.persentase.toString() + "%"
                if (it.jadwalUndanganTerdekat?.isNotEmpty() as Boolean) {
                    tv_belum_ada_wawancara.text = it.jadwalUndanganTerdekat
                } else {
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
    }

    private fun initClick() {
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
                initData()
            }
        }

    }

}