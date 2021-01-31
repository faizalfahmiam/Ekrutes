package com.talentamenjulang.ekrutes.industriui.editprofiletalent.keahlian

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.SeekBar
import android.widget.Toast
import androidx.lifecycle.Observer
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.KeahlianUser
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.generalui.list.ListActivity
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.kelola_keahlian_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 * ffam
 */
class KelolaKeahlianActivity : BaseActivity() {
    private val viewModel by viewModel<EditProfileTalentViewModel>()

    private var codeKeahlian = 301

    private var idKeahlianRef = 0
    private var idUserKeahlian = 0
    private var score = 0

    private var isUpdate = false
    private var keahlian: KeahlianUser? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_keahlian_activity)
    }

    override fun onInit() {
        initIntent()
        initUpdate()
        initViewModel()
        initSeekbar()
        initClick()
    }

    private fun initIntent() {
        isUpdate = intent.getBooleanExtra("is_update", false)
    }

    private fun initUpdate() {
        if (isUpdate) {
            keahlian = intent.getParcelableExtra("keahlian")
            if (keahlian != null){
                idUserKeahlian = keahlian?.idUserKeahlian as Int
                idKeahlianRef = keahlian?.idKeahlianRef as Int
                et_keahlian.setText(keahlian?.namaKeahlian)
                tv_level.text = keahlian?.scoreKeahlian.toString()

                score = keahlian?.scoreKeahlian as Int
                sb_level.progress = keahlian?.scoreKeahlian as Int
            }
        }
    }

    private fun initSeekbar() {
        sb_level.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {

            override fun onProgressChanged(seekBar: SeekBar, i: Int, b: Boolean) {
                score = i
                tv_level.text = i.toString()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar) {
            }
        })
    }

    private fun initViewModel() {
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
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
    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }

        btn_berikutnya.setOnClickListener {
            addScore()
        }

        et_keahlian.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "keahlian")
            intent.putExtra("search", 0)
            startActivityForResult(intent, codeKeahlian)
        }

        if (isUpdate){
            btn_berikutnya.text = "Perbaharui"
        }
    }

    private fun addScore() {
        if (!isUpdate){
            if (idKeahlianRef == 0) {
                Toast.makeText(this, "Keahlian tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return
            }

            viewModel.addKeahlianTalent(idKeahlianRef, score)
        }else{
            viewModel.updateKeahlianTalent(idUserKeahlian.toString(), idKeahlianRef.toString(), score.toString())
        }

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == codeKeahlian) {
                idKeahlianRef = data?.getIntExtra("id", 0) as Int
                et_keahlian.setText(data.getStringExtra("text"))
            }
        }
    }

}