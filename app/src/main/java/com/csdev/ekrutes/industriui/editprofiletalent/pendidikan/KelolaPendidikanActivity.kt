package com.csdev.ekrutes.industriui.editprofiletalent.pendidikan

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Pendidikan
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.generalui.list.ListActivity
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.csdev.ekrutes.utils.ValidationHelper.isValidNumberDot
import com.csdev.ekrutes.utils.ValidationHelper.isValidNumberLetterSpaceDot
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.whiteelephant.monthpicker.MonthPickerDialog
import kotlinx.android.synthetic.main.kelola_pendidikan_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel
import java.util.*


/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class KelolaPendidikanActivity : BaseActivity() {

    private val viewModel by viewModel<EditProfileTalentViewModel>()

    private val codeJenjang = 100
    private val codeProgramStudi = 101

    private var idProgramStudi = 0
    private var idJenjang = 0

    private var isUpdate = false
    private var pendidikan: Pendidikan? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_pendidikan_activity)
    }

    override fun onInit() {
        initIntent()
        iniViewModel()
        initClick()
        initUpdate()
    }

    private fun initIntent() {
        isUpdate = intent.getBooleanExtra("is_update", false)
    }

    private fun initUpdate() {
        if (isUpdate) {
            pendidikan = intent.getParcelableExtra("pendidikan")
            if (pendidikan != null) {
                idProgramStudi = pendidikan?.idProgramStudiRef?.toInt() as Int
                et_nama_instansi.setText(pendidikan?.namaInstitusi)

                if (pendidikan?.namaProgramstudi == null){
                    et_program_studi.setText(" ")
                }else{
                    et_program_studi.setText(pendidikan?.namaProgramstudi)
                }

                et_kelulusan.setText(pendidikan?.tahunKelulusan)

                val jenjang = pendidikan?.jenjangPendidikan?.label
                val id = pendidikan?.jenjangPendidikan?.value

                if (id != null) {
                    idJenjang = id.toInt()
                }

                et_jenjang_pendidikan.setText(jenjang)

                if (id != "1" && id != "2" && jenjang != "3") {
                    header3.visibility = View.VISIBLE
                    et_program_studi.visibility = View.VISIBLE
                    header5.visibility = View.VISIBLE
                    et_ipk.visibility = View.VISIBLE

                    if (pendidikan?.ipkDiperoleh != null) {
                        et_ipk.setText(pendidikan?.ipkDiperoleh)
                    }

                } else {
                    header3.visibility = View.GONE
                    et_program_studi.visibility = View.GONE
                    header5.visibility = View.GONE
                    et_ipk.visibility = View.GONE
                }

            }
        }
    }

    private fun iniViewModel() {

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(this, getString(R.string.str_menuunggu))
                }
                NetworkState.SUCCESS -> {
                    finish()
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

    @SuppressLint("SetTextI18n")
    private fun initClick() {

        toolbar.setNavigationOnClickListener {
            finish()
        }

        et_jenjang_pendidikan.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "jenjangpendidikan")
            intent.putExtra("search", 1)
            startActivityForResult(intent, codeJenjang)
        }

        et_program_studi.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "programstudi")
            intent.putExtra("search", 0)
            startActivityForResult(intent, codeProgramStudi)
        }

        et_kelulusan.setOnClickListener {
            initYearPicker()
        }

        btn_tambahkan.setOnClickListener {
            addPendidikan()
        }

        if (isUpdate) {
            btn_tambahkan.text = "Perbaharui"
        }
    }

    private fun initYearPicker() {
        val today = Calendar.getInstance()
        var choosenYear = today.get(Calendar.YEAR)

        val builder = MonthPickerDialog.Builder(
            this,
            { _, selectedYear ->
                et_kelulusan.setText(selectedYear.toString())
                choosenYear = selectedYear
            }, choosenYear, 0
        )

        builder.showYearOnly()
            .setYearRange(1950, 2030)
            .setTitle("Tahun Kelulusan")
            .build()
            .show()
    }

    private fun addPendidikan() {
        val instansi = et_nama_instansi.text.toString().trim()
        val jenjang = idJenjang.toString()
        val programstudi = et_program_studi.text.toString().trim()
        val tahunlulus = et_kelulusan.text.toString().trim()
        val ipk = et_ipk.text.toString().trim()

        if (instansi.isEmpty()) {
            Toast.makeText(this, "Nama instansi tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isValidNumberLetterSpaceDot(instansi)){
            Toast.makeText(this, "Instansi hanya boleh mengandung huruf, angka, spasi dan titik", Toast.LENGTH_SHORT).show()
            return
        }

        if (jenjang.isEmpty()) {
            Toast.makeText(this, "Jenjang pendidikan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (tahunlulus.isEmpty()) {
            Toast.makeText(this, "Tahun kelulusan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isUpdate){
            if (jenjang != "1" && jenjang != "2" && jenjang != "3") {

                if (programstudi.isEmpty()) {
                    Toast.makeText(this, "Program studi tidak boleh kosong", Toast.LENGTH_SHORT).show()
                    return
                }

                if (ipk.isEmpty()) {
                    Toast.makeText(this, "IPK tidak boleh kosong", Toast.LENGTH_SHORT).show()
                    return
                }

                if (!isValidNumberDot(ipk)){
                    Toast.makeText(this, "IPK hanya boleh menggunakan angka dan titik/koma ", Toast.LENGTH_SHORT).show()
                    return
                }

                viewModel.addPendidikan(idProgramStudi.toString(), instansi, jenjang,
                    "$tahunlulus-01", ipk)

            } else {

                viewModel.addPendidikan("0", instansi, jenjang, "$tahunlulus-01", "0")

            }

        }else{

            if (jenjang != "1" && jenjang != "2" && jenjang != "3") {

                if (programstudi.isEmpty()) {
                    Toast.makeText(this, "Program studi tidak boleh kosong", Toast.LENGTH_SHORT).show()
                    return
                }

                if (ipk.isEmpty()) {
                    Toast.makeText(this, "IPK tidak boleh kosong", Toast.LENGTH_SHORT).show()
                    return
                }

                if (!isValidNumberDot(ipk)){
                    Toast.makeText(this, "IPK hanya boleh menggunakan angka dan titik/koma ", Toast.LENGTH_SHORT).show()
                    return
                }

                viewModel.updatePendidikanTalent(pendidikan?.idUserPendidikan as String, idProgramStudi.toString(), instansi, jenjang, "$tahunlulus-01", ipk)

            } else {

                viewModel.updatePendidikanTalent(pendidikan?.idUserPendidikan as String,"0", instansi, jenjang, "$tahunlulus-01", "0")

            }

        }

    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == codeProgramStudi) {
                idProgramStudi = data?.getIntExtra("id", 0) as Int
                et_program_studi.setText(data.getStringExtra("text"))
            }
            if (requestCode == codeJenjang) {

                val jenjang = data?.getStringExtra("text")
                idJenjang = data?.getStringExtra("id")!!.toInt()

                et_jenjang_pendidikan.setText(jenjang)

                if (idJenjang != 1 && idJenjang != 2 && idJenjang != 3) {
                    header3.visibility = View.VISIBLE
                    et_program_studi.visibility = View.VISIBLE
                    header5.visibility = View.VISIBLE
                    et_ipk.visibility = View.VISIBLE
                } else {
                    header3.visibility = View.GONE
                    et_program_studi.visibility = View.GONE
                    header5.visibility = View.GONE
                    et_ipk.visibility = View.GONE
                }

            }
        }
    }
}