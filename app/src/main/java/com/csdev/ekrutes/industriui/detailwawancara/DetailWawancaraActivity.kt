package com.csdev.ekrutes.industriui.detailwawancara

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat
import androidx.core.text.HtmlCompat
import androidx.lifecycle.Observer
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.DetailWawancara
import com.csdev.ekrutes.data.model.FcmData
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.utils.Helper.generateBulan
import com.csdev.ekrutes.utils.Helper.generateStatusWawancara
import com.csdev.ekrutes.utils.Helper.showDatePicker
import com.csdev.ekrutes.utils.Helper.showTimePicker
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.*
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import kotlinx.android.synthetic.main.bottom_sheet_ganti_jadwal.*
import kotlinx.android.synthetic.main.bottom_sheet_tanggapi.*
import kotlinx.android.synthetic.main.bottom_sheet_tolak.*
import kotlinx.android.synthetic.main.detail_wawancara_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 26/01/2021
 */
class DetailWawancaraActivity : BaseActivity() {

    private val viewModel by viewModel<DetailWawancaraViewModel>()
    private val compositeDisposable by lazy { CompositeDisposable() }
    private lateinit var bottomSheetTanggapiBehavior: BottomSheetBehavior<*>
    private lateinit var bottomSheetTolakBehavior: BottomSheetBehavior<*>
    private lateinit var bottomSheetRescheduleBehavior: BottomSheetBehavior<*>

    private var idUndangan: String? = null
    private var statusUndangan: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detail_wawancara_activity)
    }

    override fun onInit() {
        initIntent()
        initBottomSheet()
        initClick()
        initViewModel()
    }

    private fun initIntent() {
        idUndangan = intent.getStringExtra("idUndangan")
        if (idUndangan == null) {
            val extras = intent.extras
            if (extras != null) {
                val fcmData = Gson().fromJson(extras.getString("datafcm"), FcmData::class.java)
                idUndangan = fcmData.idDetail
            }
        }
    }

    private fun initData() {
        viewModel.getDetailWawancara(idUndangan as String)
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }

        btn_tanggapi.setOnClickListener {
            bottomSheetTanggapiBehavior.expand(compositeDisposable)
            ll_transparant.visibility = View.VISIBLE
        }

        btn_hadiri.setOnClickListener {
            ll_transparant.visibility = View.GONE
            postKirimTanggapan("hadiri")
            bottomSheetTanggapiBehavior.hide()
        }

        btn_tolak.setOnClickListener {
            bottomSheetTolakBehavior.expand(compositeDisposable)
            ll_transparant.visibility = View.VISIBLE
            bottomSheetTanggapiBehavior.hide()
        }

        btn_gantijadwal.setOnClickListener {
            bottomSheetRescheduleBehavior.expand(compositeDisposable)
            ll_transparant.visibility = View.VISIBLE
            bottomSheetTanggapiBehavior.hide()
        }

        et_tanggal.setOnClickListener {
            showDatePicker(this, et_tanggal)
        }

        et_waktu.setOnClickListener {
            showTimePicker(this, et_waktu)
        }

        btn_kirimtanggapan_reschedule.setOnClickListener {
            postKirimTanggapan("reschedule")
        }

        btn_kirimtanggapan_tolak.setOnClickListener {
            postKirimTanggapan("tolak")
        }

        ll_transparant.setOnClickListener {
            cekState()
        }

    }

    private fun postKirimTanggapan(tanggapan : String){
        val statusUndangan : String
        when (tanggapan) {
            "hadiri" -> {
                statusUndangan = "1"
                viewModel.postResponseWawancara(idUndangan as String, statusUndangan, "-", "-")
            }
            "tolak" -> {
                statusUndangan = "-1"
                val deskripsi = et_deskripsi_tolak.text.toString().trim()
                if (deskripsi.isEmpty()){
                    viewModel.postResponseWawancara(idUndangan as String, statusUndangan, "-", "-")
                }else{
                    viewModel.postResponseWawancara(idUndangan as String, statusUndangan, deskripsi, "-")
                }
            }
            "reschedule" -> {
                statusUndangan = "2"
                val deskripsi = et_deskripsi_reschedule.text.toString().trim()
                val tanggal = et_tanggal.text.toString().trim()
                val waktu = et_waktu.text.toString().trim()

                if (tanggal.isEmpty()){
                    Toast.makeText(this, "Tanggal tidak boleh kosong", Toast.LENGTH_SHORT).show()
                    return
                }

                if (waktu.isEmpty()){
                    Toast.makeText(this, "Tanggal tidak boleh kosong", Toast.LENGTH_SHORT).show()
                    return
                }

                val reschedule = "$tanggal $waktu:00"

                if (deskripsi.isEmpty()){
                    viewModel.postResponseWawancara(idUndangan as String, statusUndangan, "-", reschedule)
                }else{
                    viewModel.postResponseWawancara(idUndangan as String, statusUndangan, deskripsi, reschedule)
                }
            }
        }
    }

    private fun initViewModel() {
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.dataDetailWawancara.observe(this, Observer {
            initView(it)
        })

        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(this, getString(R.string.str_menuunggu))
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
        viewModel.networkStateRespon.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(this, getString(R.string.str_menuunggu))
                }
                NetworkState.SUCCESS -> {
                    dismissProgressDialog()
                    finish()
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

    private fun initBottomSheet() {
        bottomSheetTanggapiBehavior = BottomSheetBehavior.from(cl_bottomsheet_tanggapi)
        bottomSheetTanggapiBehavior.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onSlide(p0: View, p1: Float) {
            }

            @SuppressLint("SwitchIntDef")
            override fun onStateChanged(p0: View, p1: Int) {
                when (p1) {
                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        bottomSheetTanggapiBehavior.hide()
                        ll_transparant.visibility = View.GONE
                    }
                }
            }

        })
        bottomSheetTanggapiBehavior.hide()

        bottomSheetTolakBehavior = BottomSheetBehavior.from(cl_bottomsheet_tolak)
        bottomSheetTolakBehavior.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onSlide(p0: View, p1: Float) {
            }

            @SuppressLint("SwitchIntDef")
            override fun onStateChanged(p0: View, p1: Int) {
                when (p1) {
                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        bottomSheetTolakBehavior.hide()
                        ll_transparant.visibility = View.GONE
                    }
                }
            }

        })
        bottomSheetTolakBehavior.hide()

        bottomSheetRescheduleBehavior = BottomSheetBehavior.from(cl_bottomsheet_reschedule)
        bottomSheetRescheduleBehavior.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onSlide(p0: View, p1: Float) {
            }

            @SuppressLint("SwitchIntDef")
            override fun onStateChanged(p0: View, p1: Int) {
                when (p1) {
                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        bottomSheetRescheduleBehavior.hide()
                        ll_transparant.visibility = View.GONE
                    }
                }
            }

        })
        bottomSheetRescheduleBehavior.hide()
    }

    @SuppressLint("SetTextI18n")
    private fun initView(data: DetailWawancara) {
        statusUndangan = data.statusUndangan

        if (statusUndangan != null) {
            cl_status.visibility = View.VISIBLE
            btn_tanggapi.visibility = View.GONE
            tv_status.text = generateStatusWawancara(statusUndangan as String)

            when (statusUndangan) {
                "0" -> {
                    cl_status.visibility = View.GONE
                    btn_tanggapi.visibility = View.VISIBLE
                }
                "-1" -> {
                    val img = AppCompatResources.getDrawable(this, R.drawable.icon_lamaran_ditolak)
                    tv_status.setCompoundDrawablesWithIntrinsicBounds(
                        img,
                        null,
                        null,
                        null
                    )
                    cl_status.setBackgroundResource(R.drawable.bg_rounded_tolak)
                    tv_status.setTextColor(ContextCompat.getColor(this, R.color.colorLineDanger))
                }
                "1" -> {
                    val img =
                        AppCompatResources.getDrawable(this, R.drawable.icon_check_circle_green)
                    tv_status.setCompoundDrawablesWithIntrinsicBounds(
                        img,
                        null,
                        null,
                        null
                    )
                    cl_status.setBackgroundResource(R.drawable.bg_rounded_sukses)
                    tv_status.setTextColor(ContextCompat.getColor(this, R.color.colorLineSukses))
                }
                else -> {
                    val img = AppCompatResources.getDrawable(this, R.drawable.icon_ganti_jadwal)
                    tv_status.setCompoundDrawablesWithIntrinsicBounds(
                        img,
                        null,
                        null,
                        null
                    )
                    cl_status.setBackgroundResource(R.drawable.bg_rounded_warning)
                    tv_status.setTextColor(ContextCompat.getColor(this, R.color.colorLineWarning))
                }
            }
        }else{
            cl_status.visibility = View.GONE
            btn_tanggapi.visibility = View.VISIBLE
        }

        val splitspasiMulai = data.waktuMulai.split(" ")
        val splitwaktuMulai = splitspasiMulai[0].split("-")
        val splitjamMulai = splitspasiMulai[1].split(":")
        val bulan = generateBulan(splitwaktuMulai[1])

        tv_tanggal.text = splitwaktuMulai[2]+" $bulan "+splitwaktuMulai[0]+", "+splitjamMulai[0]+":"+splitjamMulai[1]
        tv_bidangperusahaan.text = data.judulLowongan
        tv_namaperusahaan.text = data.namaPerusahaan
        tv_kontak.text = "${data.kontak} (${data.namaPic})"
        tv_alamat.text = data.alamat
        tv_kontent.text = HtmlCompat.fromHtml(data.deskripsi, HtmlCompat.FROM_HTML_MODE_LEGACY)

    }

    private fun cekState(){
        if (bottomSheetTolakBehavior.isHidden() && bottomSheetRescheduleBehavior.isHidden()){
            bottomSheetTanggapiBehavior.hide()
            ll_transparant.visibility = View.GONE
        }
        else if (bottomSheetTanggapiBehavior.isHidden() && bottomSheetRescheduleBehavior.isHidden()){
            bottomSheetTolakBehavior.hide()
            ll_transparant.visibility = View.GONE
        }
        else if (bottomSheetTanggapiBehavior.isHidden() && bottomSheetTolakBehavior.isHidden()){
            bottomSheetRescheduleBehavior.hide()
            ll_transparant.visibility = View.GONE
        }
    }

    override fun onResume() {
        super.onResume()
        initData()
    }

    override fun onBackPressed() {
        if (ll_transparant.visibility == View.VISIBLE) {
            cekState()
            return
        }
        super.onBackPressed()
    }
}