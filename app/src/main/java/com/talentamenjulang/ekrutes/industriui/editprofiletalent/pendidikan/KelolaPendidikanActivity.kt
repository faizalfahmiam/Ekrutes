package com.talentamenjulang.ekrutes.industriui.editprofiletalent.pendidikan

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.generalui.list.ListActivity
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.whiteelephant.monthpicker.MonthPickerDialog
import kotlinx.android.synthetic.main.kelola_pendidikan_activity.*
import java.util.*


/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class KelolaPendidikanActivity : BaseActivity() {

    private val codeJenjang = 100
    private val codeProgramStudi = 101

    private var idProgramStudi = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_pendidikan_activity)
    }

    override fun onInit() {
        initClick()
    }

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

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == codeProgramStudi) {
                idProgramStudi = data?.getIntExtra("id", 0) as Int
                et_program_studi.setText(data.getStringExtra("text"))
            }
            if (requestCode == codeJenjang) {
                et_jenjang_pendidikan.setText(data?.getStringExtra("text"))
            }
        }
    }
}