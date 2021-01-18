package com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.bahasa

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.Observer
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.Lowongan
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.jobtalent.JobAdapter
import com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.kelola_bahasa_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel


class AddBahasaTalentActivity: BaseActivity(){

    private val viewModel by viewModel<EditProfileTalentViewModel>()
    var idBahasaRef = 0
    var lisan = 0
    var tulisan = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_bahasa_activity)
    }

    override fun onInit() {
        val toolbar: Toolbar = findViewById<View>(R.id.toolbar)  as Toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        initViewModel()
        sb_level_lisan.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {

            override fun onProgressChanged(seekBar: SeekBar, i: Int, b: Boolean) {
                lisan = i
                tv_level_lisan.text = i.toString()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar) {
            }
        })
        sb_level_tulisan.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {

            override fun onProgressChanged(seekBar: SeekBar, i: Int, b: Boolean) {
                tulisan =  i
                tv_level_tulisan.text = i.toString()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar) {
            }
        })
        btn_berikutnya.setOnClickListener {
            viewModel.addBahasaTalent(idBahasaRef,tulisan,lisan)
            finish()
        }
    }

    private fun initViewModel() {
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.dataBahasa.observe(this, Observer {
            val strbahasa: MutableList<String> = ArrayList()
            val strIdRef: MutableList<Int> = ArrayList()
            var dat = it
            for (i  in it.indices){
                strbahasa.add(it[i].namaBahasa!!)
                strIdRef.add(it[i].idBahasaRef!!)
            }
            val adapter: ArrayAdapter<String> =
                ArrayAdapter<String>(this, android.R.layout.select_dialog_item, strbahasa)
            val et_bahasa = findViewById<View>(R.id.et_bahasa) as AutoCompleteTextView
            et_bahasa.threshold = 1
            et_bahasa.setAdapter(adapter)
            et_bahasa.setOnItemClickListener { adapterView, view, position, l ->
                val lang = dat.find { it -> it.namaBahasa!! == adapterView.getItemAtPosition(position) }
                idBahasaRef =lang?.idBahasaRef!!
                Toast.makeText(this,idBahasaRef.toString(),Toast.LENGTH_LONG).show()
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
        viewModel.getBahasa()
    }
}