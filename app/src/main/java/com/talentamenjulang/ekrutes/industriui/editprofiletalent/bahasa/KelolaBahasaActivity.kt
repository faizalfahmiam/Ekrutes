package com.talentamenjulang.ekrutes.industriui.editprofiletalent.bahasa

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.SeekBar
import android.widget.Toast
import androidx.lifecycle.Observer
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.BahasaUser
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.generalui.list.ListActivity
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.kelola_bahasa_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 * ffam
 */
class KelolaBahasaActivity : BaseActivity(){
    private val viewModel by viewModel<EditProfileTalentViewModel>()
    var idBahasaRef = 0
    var idUserBahasa = 0
    var lisan = 0
    var tulisan = 0

    private var codeBahasa = 401
    private var isUpdate = false
    private var bahasa: BahasaUser? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_bahasa_activity)
    }

    override fun onInit() {
        initViewModel()
        initIntent()
        initUpdate()
        initClick()
        initSeekbar()
    }

    private fun initIntent() {
        isUpdate = intent.getBooleanExtra("is_update", false)
    }

    private fun initUpdate() {
        if (isUpdate) {
            bahasa = intent.getParcelableExtra("bahasa")
            if (bahasa != null){
                idUserBahasa = bahasa?.idUserBahasa as Int
                idBahasaRef = bahasa?.idBahasaRef as Int
                lisan = bahasa?.scoreLisan as Int
                tulisan = bahasa?.scoreTulisan as Int

                et_bahasa.setText(bahasa?.namaBahasa)
                et_bahasa.isEnabled = false

                sb_level_lisan.progress = bahasa?.scoreLisan as Int
                sb_level_tulisan.progress = bahasa?.scoreTulisan as Int
                tv_level_lisan.text = bahasa?.scoreLisan.toString()
                tv_level_tulisan.text = bahasa?.scoreTulisan.toString()
            }
        }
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

    private fun initSeekbar(){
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
    }

    @SuppressLint("SetTextI18n")
    private fun initClick(){

        toolbar.setNavigationOnClickListener {
            finish()
        }

        et_bahasa.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "bahasa")
            intent.putExtra("search", 0)
            startActivityForResult(intent, codeBahasa)
        }

        btn_berikutnya.setOnClickListener {
            addBahasa()
        }

        if (isUpdate){
            btn_berikutnya.text = "Perbaharui"
        }

    }

    private fun addBahasa(){

        if (!isUpdate){
            if (idBahasaRef == 0){
                Toast.makeText(this, "Bahasa tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return
            }
            viewModel.addBahasaTalent(idBahasaRef,tulisan,lisan)
        }else{
            viewModel.updateBahasaTalent(idUserBahasa.toString(), lisan.toString(), tulisan.toString())
        }

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == codeBahasa) {
                idBahasaRef = data?.getIntExtra("id", 0) as Int
                et_bahasa.setText(data.getStringExtra("text"))
            }
        }
    }

}