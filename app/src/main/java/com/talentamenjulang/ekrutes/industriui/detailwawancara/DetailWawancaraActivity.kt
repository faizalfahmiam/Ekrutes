package com.talentamenjulang.ekrutes.industriui.detailwawancara

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat
import androidx.core.text.HtmlCompat
import androidx.lifecycle.Observer
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.DetailWawancara
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.utils.Helper.generateBulan
import com.talentamenjulang.ekrutes.utils.Helper.generateStatusWawancara
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.detail_wawancara_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 26/01/2021
 */
class DetailWawancaraActivity : BaseActivity() {

    private val viewModel by viewModel<DetailWawancaraViewModel>()
    private lateinit var idUndangan: String
    private var statusUndangan: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detail_wawancara_activity)
    }

    override fun onInit() {
        initIntent()
        initClick()
        initViewModel()
    }

    private fun initIntent() {
        idUndangan = intent.getStringExtra("idUndangan") as String
        statusUndangan = intent.getStringExtra("statusUndangan") as String
    }

    private fun initData() {
        viewModel.getDetailWawancara(idUndangan)
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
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

    @SuppressLint("SetTextI18n")
    private fun initView(data: DetailWawancara) {

        if (statusUndangan != null) {
            cl_status.visibility = View.VISIBLE
            btn_tanggapi.visibility = View.GONE
            tv_status.text = generateStatusWawancara(statusUndangan as String)

            when (statusUndangan) {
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
        tv_namaperusahaan.text = data.namaPerusahaan
        tv_kontak.text = "${data.kontak} (${data.namaPic})"
        tv_alamat.text = data.alamat
        tv_kontent.text = HtmlCompat.fromHtml(data.deskripsi, HtmlCompat.FROM_HTML_MODE_LEGACY)

    }

    override fun onResume() {
        super.onResume()
        initData()
    }
}