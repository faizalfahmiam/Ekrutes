package com.talentamenjulang.ekrutes.industriui.editprofiletalent.keahlian

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.SeekBar
import android.widget.Toast
import androidx.lifecycle.Observer
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.kelola_bahasa_activity.*
import kotlinx.android.synthetic.main.kelola_keahlian_activity.*
import kotlinx.android.synthetic.main.kelola_keahlian_activity.btn_berikutnya
import kotlinx.android.synthetic.main.kelola_keahlian_activity.toolbar
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 * ffam
 */
class KelolaKeahlianActivity : BaseActivity(){
    private val viewModel by viewModel<EditProfileTalentViewModel>()
    var idKeahlianRef = 0
    var Skor = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_keahlian_activity)
    }

    override fun onInit() {
        initClick()
        initViewModel()
        sb_level.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {

            override fun onProgressChanged(seekBar: SeekBar, i: Int, b: Boolean) {
                Skor = i
                tv_level.text = i.toString()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar) {
            }
        })
        btn_berikutnya.setOnClickListener {
            viewModel.addKeahlianTalent(idKeahlianRef,Skor)
            finish()
        }
    }

    private fun initViewModel() {
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.datakeahlian.observe(this, Observer {
            val strbahasa: MutableList<String> = ArrayList()
            val strIdRef: MutableList<Int> = ArrayList()
            var dat = it
            for (i  in it.indices){
                strbahasa.add(it[i].namaKeahlian!!)
                strIdRef.add(it[i].idKeahlianRef!!)
            }
            val adapter: ArrayAdapter<String> =
                ArrayAdapter<String>(this, android.R.layout.select_dialog_item, strbahasa)
            val et_bahasa = findViewById<View>(R.id.et_keahlian) as AutoCompleteTextView
            et_bahasa.threshold = 1
            et_bahasa.setAdapter(adapter)
            et_bahasa.setOnItemClickListener { adapterView, view, position, l ->
                val lang = dat.find { it -> it.namaKeahlian!! == adapterView.getItemAtPosition(position) }
                idKeahlianRef =lang?.idKeahlianRef!!
            }
        })
        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(
                        this,
                        getString(R.string.str_menuunggu)
                    )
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
        viewModel.getKeahlian()
    }
    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

}