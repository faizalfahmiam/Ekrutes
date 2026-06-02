package com.csdev.ekrutes.industriui.detaillowongan

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.text.Html
import android.view.Gravity
import android.view.View
import android.widget.Toast
import androidx.core.text.HtmlCompat
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.csdev.ekrutes.App.Companion.context
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.FcmData
import com.csdev.ekrutes.data.model.Loker
import com.csdev.ekrutes.data.model.gallery
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.kirimlamaran.KirimiLamaranActivity
import com.csdev.ekrutes.utils.CurrencyHelper
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.google.gson.Gson
import kotlinx.android.synthetic.main.detail_lowongan_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

class DetaiLowonganActivity : BaseActivity() {
    private val viewModel by viewModel<DetailLowonganViewModel>()
    var idLowongan = 0
    private var isHide = false
    private lateinit var adapter:GalleryAdapter
    var isbook = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detail_lowongan_activity)
    }
    override fun onInit() {
        idLowongan = intent.getIntExtra("id_lowongan", 0)
        isHide = intent.getBooleanExtra("is_hide",false)

        if (idLowongan == 0) {
            val extras = intent.extras
            if (extras != null) {
                val fcmData = Gson().fromJson(extras.getString("datafcm"), FcmData::class.java)
                idLowongan = fcmData.idDetail.toInt()
            }
        }

        if (isHide){
            ll_menu_detail_lowongan.visibility = View.GONE
        }else{
            ll_menu_detail_lowongan.visibility = View.VISIBLE
        }

        iv_back.setOnClickListener { finish() }
        initViewModel()
        tv_lamar_sekarang.setOnClickListener {
            val myIntent = Intent(this, KirimiLamaranActivity::class.java)
            myIntent.putExtra("id_lowongan", idLowongan)
            startActivity(myIntent)
        }
        setupUI()
    }
    private fun setupUI() {
        rv_foto.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        adapter = GalleryAdapter(arrayListOf())
        rv_foto.adapter = adapter
    }
    private fun renderList(lowongan: List<gallery>) {
        adapter.addData(lowongan)
        adapter.notifyDataSetChanged()
    }
    private fun initViewModel() {
        viewModel.isdelBook.observe(this, Observer {
            if (it ==true) {
                isbook = 0
                tv_simpan.text =  "SIMPAN"
                tv_simpan.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0)
                tv_simpan.gravity = Gravity.CENTER
                tv_simpan.setPadding(0, 0, 0, 0);
            }
        })
        viewModel.isUpdate.observe(this, Observer {
            if (it ==true) {
                isbook =   1
                tv_simpan.text =  "DISIMPAN"
                tv_simpan.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_bookmark_green, 0, 0, 0)
                tv_simpan.setPadding(10, 0, 0, 0);
            }
        })
        viewModel.dataDetail.observe(this, Observer {
            if (it != null) {
                setData(it)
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
    private fun setData(it: Loker) {
        Glide.with(this)
            .load(it.headerPerusahaan)
            .placeholder(R.drawable.img_banner_company)
            .error(R.drawable.img_banner_company)
            .into(iv_banner)
        Glide.with(this)
            .load(it.logoPerusahaan)
            .error(R.drawable.ic_img_profil_lowongan)
            .into(civ_perusahaan)
        tv_namaperusahaan.text = it.namaPerusahaan
        tv_bidangperusahaan.text = it.bidang
        tv_posisi.text = it.judul
        tv_kota.text = it.alamat?.size.toString() +" Lokasi Penempatan"
        if(it.visibiltyGaji==1){
            tv_salary.text = "Rp "+CurrencyHelper.rupiahFormat( it.gajiDari.toString()) +" - "+ CurrencyHelper.rupiahFormat( it.gajiSampai.toString())
        }

        tv_waktu_publikasi.text = "Dupublikasi "+it.tanggal
        tv_deskripsi.loadData(it.deskripsi!!, "text/html", "UTF-8");
      //  tv_deskripsi.text = HtmlCompat.fromHtml(it.deskripsi as String, HtmlCompat.FROM_HTML_MODE_LEGACY)
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
//            tv_deskripsi.text = Html.fromHtml(it.deskripsi, Html.FROM_HTML_MODE_LEGACY)
//        } else
//            tv_deskripsi.text = Html.fromHtml(it.deskripsi)
        val arrayListPen = ArrayList<String>()
        for (i in it.pendidikan!!.indices){
            arrayListPen.add(it.pendidikan!![i].kualifikasi!!+" "+it.pendidikan!![i].namaProgramStudi!!)
        }
        tv_pendidikan.text =  arrayListPen.joinToString(",")
        tv_pengalaman.text = it.minimumPengalaman.toString()+" Tahun"
        val arrayListKeahlian = ArrayList<String>()
        for (i in it.keahlian!!.indices){
            arrayListKeahlian.add(it.keahlian!![i].namaKeahlian!!)
        }
        tv_keahlian.text=  arrayListKeahlian.joinToString(",")
        val arrayListBahasa = ArrayList<String>()
        for (i in it.bahasa!!.indices){
            arrayListBahasa.add(it.bahasa!![i].namaBahasa!!)
        }
        tv_bahasa.text=  arrayListBahasa.joinToString(",")
        tv_level.text= it.seniority
        tv_posisi_kerja.text = ""
        tv_waktukerja.text = it.workhour
        tv_pakaian.text =  it.dressCode
        tv_tipepekerjaan.text = it.tipePekerjaan
        val arrayListTunjangan = ArrayList<String>()
        for (i in it.tunjangan!!.indices){
            arrayListTunjangan.add(it.tunjangan!![i].tunjangan!!)
        }
        tv_tunjangan.text=  arrayListTunjangan.joinToString(",")
        val arrayListLokasi= ArrayList<String>()
        for (i in it.alamat!!.indices){
            arrayListLokasi.add(it.alamat!![i].namaKota!!)
        }
        tv_lokasi_penempatan.text=  arrayListLokasi.joinToString(",")
        if(it.deskripsiPerusahaan !=null){
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                tv_company_deskripsi.text = Html.fromHtml(it.deskripsiPerusahaan!!, Html.FROM_HTML_MODE_LEGACY)
            } else
                tv_company_deskripsi.text = Html.fromHtml(it.deskripsiPerusahaan!!)
        }
        tv_industri.text = it.bidang
        tv_ukuran.text = it.kapasitasPerusahaan
        tv_bahasa_digunakan.text=  arrayListBahasa.joinToString(",")
        tv_situs.text = it.situsPerusahaan
        tv_telepon.text = it.kontakPerusahaan
        tv_email.text = it.emailPerusahaan
        tv_jm_pelamar.text = it.applied.toString()+" Orang"
        it.gallery?.let { it1 -> renderList(it1) }
         isbook = it.isBookmark!!
        val idApply = it.id_apply
        tv_simpan.setOnClickListener {
            if(isbook==0){
                viewModel.bookJobTalent(idLowongan.toString())}
            else{
                viewModel.deletebookJobTalent(idLowongan.toString())
            }
        }
        if(isbook==1){
            tv_simpan.text =  "DISIMPAN"
            tv_simpan.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_bookmark_green, 0, 0, 0)
            tv_simpan.gravity =  Gravity.CENTER_VERTICAL
            tv_simpan.setPadding(10, 0, 0, 0);
        }
        if(it.isApply==1){
            tv_lamar_sekarang.text = "BATALKAN LAMARAN"
            tv_lamar_sekarang.setOnClickListener {
                viewModel.postBatalkanLamaran(idLowongan.toString())
                tv_lamar_sekarang.text = "DIBATALKAN"
                tv_lamar_sekarang.isEnabled = false
            }
        }
        if(it.isApply==2){
            tv_lamar_sekarang.text = "DIBATALKAN"
            tv_lamar_sekarang.isEnabled = false
        }
    }
    override fun onResume() {
        super.onResume()
        if(idLowongan!=0) viewModel.getDetailLowongan(idLowongan)
        else finish()
    }
}