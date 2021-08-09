package com.csdev.ekrutes.industriui.detailskor

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Facet
import com.csdev.ekrutes.data.model.Skor
import com.csdev.ekrutes.data.model.SubFacet
import com.csdev.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.detail_skor_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel


/**
 * Created By Yudi kurniyawan on 8/6/21.
 */
class DetailSkorActivity : BaseActivity() {

    private val viewModel by viewModel<DetailSkorViewModel>()
    private var skor: Skor? = null
    private var facet: Facet? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detail_skor_activity)
    }

    override fun onInit() {
        initClick()
        initIntent()
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initIntent() {
        skor = intent.getParcelableExtra("skor")
        facet = intent.getParcelableExtra("facet")

        if (skor != null) {

            tv_facet.text = skor?.namaKategori
            val skorDouble = skor?.skor
            val skorInt = skorDouble?.toInt()

            tv_score_facet.text = skorInt.toString() + " / 100"

            pb_facet.max = 100
            pb_facet.progress = skorInt ?: 0

            if (skorInt != null) {
                pb_facet.progress = skorInt
            }

            if (!skor?.deskripsi.isNullOrEmpty()) {
                tv_deskripsi_facet.visibility = View.VISIBLE
                tv_deskripsi_facet.text = skor?.deskripsi
            }

        }

        if (facet != null) {

            tv_facet.text = facet?.namaFacet1
            val skorDouble = facet?.skor?.toDouble()
            val skorInt = skorDouble?.toInt()

            tv_score_facet.text = skorInt.toString() + " / 100"

            pb_facet.max = 100
            pb_facet.progress = skorInt ?: 0

            if (skorInt != null) {
                pb_facet.progress = skorInt
            }

            if (!facet?.deskripsi.isNullOrEmpty()) {
                tv_deskripsi_facet.visibility = View.VISIBLE
                tv_deskripsi_facet.text = facet?.deskripsi
            }

            val subFacet = facet?.subFacet

            if (subFacet != null) {
                if (subFacet.isNotEmpty()) {
                    val subFacetAdapter = SubFacetAdapter()
                    subFacetAdapter.setData(facet?.subFacet)
                    rv_subfacet.apply {
                        layoutManager = LinearLayoutManager(context)
                        setHasFixedSize(true)
                        adapter = subFacetAdapter
                    }
                    rv_subfacet.visibility = View.VISIBLE
                } else {
                    rv_subfacet.visibility = View.GONE
                }
            }

        }
    }

}