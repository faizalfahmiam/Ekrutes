package com.csdev.ekrutes.generalui.list

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.*
import com.csdev.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.kelola_pendidikan_activity.toolbar
import kotlinx.android.synthetic.main.list_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel
import java.util.*
import kotlin.collections.ArrayList

/**
 * Created by Yudi Kurniyawan on 18/01/2021
 */
class ListActivity : BaseActivity() {

    private val viewModel by viewModel<ListViewModel>()
    private lateinit var listAdapter: ListAdapter

    val listData: ArrayList<ListData> = ArrayList()

    private lateinit var type: String
    private var search: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.list_activity)
    }

    override fun onInit() {
        initViewModel()
        initIntent()
        initData()
        initView()
        initClick()
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun initIntent() {
        type = intent.getStringExtra("type") as String
        search = intent.getIntExtra("search", 0)
    }

    private fun initView() {
        if (search == 1) {
            et_search.visibility = View.GONE
        }
    }

    private fun initData() {
        when (type) {
            "programstudi" -> viewModel.getProgramStudi()
            "levelstruktural" -> viewModel.getLevelStruktural()
            "posisi" -> viewModel.getPosisi("")
            "jenjangpendidikan" -> initAdapterJenjangPendidikan()
            "jeniskelamin" -> initAdapterJenisKelamin()
            "provinsi" -> viewModel.getProvinsi()
            "kota" -> initIntentGetKota()
            "kecamatan" -> initIntentGetKecamatan()
            "keahlian" -> viewModel.getKeahlian()
            "bahasa" -> viewModel.getBahasa()
        }
    }

    private fun initViewModel() {
        viewModel.dataProgramStudi.observe(this, Observer {
            if (it.isNotEmpty()) {
                initAdapterProgramStudi(it)
            }
        })

        viewModel.dataLevelStruktural.observe(this, Observer {
            if (it.isNotEmpty()) {
                initAdapterLevelStruktural(it)
            }
        })

        viewModel.dataPosisi.observe(this, Observer {
            if (it.isNotEmpty()) {
                initAdapterPosisi(it)
            }
        })

        viewModel.dataProvinsi.observe(this, Observer {
            if (it.isNotEmpty()) {
                initAdapterReg(it)
            }
        })

        viewModel.dataKota.observe(this, Observer {
            if (it.isNotEmpty()) {
                initAdapterReg(it)
            }
        })

        viewModel.dataKec.observe(this, Observer {
            if (it.isNotEmpty()) {
                initAdapterReg(it)
            }
        })

        viewModel.dataKeahlian.observe(this, Observer {
            if (it.isNotEmpty()) {
                initAdapterKeahlian(it)
            }
        })

        viewModel.dataBahasa.observe(this, Observer {
            if (it.isNotEmpty()) {
                initAdapterBahasa(it)
            }
        })
    }

    private fun initAdapterProgramStudi(data: List<ProgramStudi>) {
        listAdapter = ListAdapter(onItemClicked = { text, id ->
            val intent = Intent()
            intent.putExtra("text", text)
            intent.putExtra("id", id.toInt())
            setResult(RESULT_OK, intent)
            finish()
        })

        for (i in data.indices) {
            val datas = ListData(data[i].idProgramStudi, data[i].namaProgramStudi, false)
            listData.add(datas)
        }

        listAdapter.setData(listData)

        rv_search.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = listAdapter
        }

        et_search.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val listDataSearch: ArrayList<ListData> = ArrayList()

                if (listData.isNotEmpty()) {

                    for (i in listData.indices) {
                        if (listData[i].text?.toLowerCase(Locale.getDefault())
                                ?.contains(s.toString()) as Boolean
                        ) {
                            listDataSearch.add(listData[i])
                        }
                    }

                    listAdapter.setData(listDataSearch)

                    rv_search.apply {
                        layoutManager = LinearLayoutManager(context)
                        setHasFixedSize(true)
                        adapter = listAdapter
                    }
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

            }
        })

    }

    private fun initAdapterLevelStruktural(data: List<LevelStruktural>) {
        listAdapter = ListAdapter(onItemClicked = { text, id ->
            val intent = Intent()
            intent.putExtra("text", text)
            intent.putExtra("id", id.toInt())
            setResult(RESULT_OK, intent)
            finish()
        })

        for (i in data.indices) {
            val datas = ListData(data[i].idLevel, data[i].namaLevel, false)
            listData.add(datas)
        }

        listAdapter.setData(listData)

        rv_search.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = listAdapter
        }

        et_search.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val listDataSearch: ArrayList<ListData> = ArrayList()

                if (listData.isNotEmpty()) {

                    for (i in listData.indices) {
                        if (listData[i].text?.toLowerCase(Locale.getDefault())
                                ?.contains(s.toString()) as Boolean
                        ) {
                            listDataSearch.add(listData[i])
                        }
                    }

                    listAdapter.setData(listDataSearch)

                    rv_search.apply {
                        layoutManager = LinearLayoutManager(context)
                        setHasFixedSize(true)
                        adapter = listAdapter
                    }
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

            }
        })

    }

    private fun initAdapterPosisi(data: List<Posisi>) {
        listAdapter = ListAdapter(onItemClicked = { text, id ->
            val intent = Intent()
            intent.putExtra("text", text)
            intent.putExtra("id", id.toInt())
            setResult(RESULT_OK, intent)
            finish()
        })

        for (i in data.indices) {
            val datas = ListData(data[i].idPosisi, data[i].posisi, false)
            listData.add(datas)
        }

        listAdapter.setData(listData)

        rv_search.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = listAdapter
        }

        et_search.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val listDataSearch: ArrayList<ListData> = ArrayList()

                if (listData.isNotEmpty()) {

                    for (i in listData.indices) {
                        if (listData[i].text?.toLowerCase(Locale.getDefault())
                                ?.contains(s.toString()) as Boolean
                        ) {
                            listDataSearch.add(listData[i])
                        }
                    }

                    listAdapter.setData(listDataSearch)

                    rv_search.apply {
                        layoutManager = LinearLayoutManager(context)
                        setHasFixedSize(true)
                        adapter = listAdapter
                    }
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

            }
        })

    }

    private fun initAdapterJenjangPendidikan() {
        listAdapter = ListAdapter(onItemClicked = { text, id ->
            val intent = Intent()
            intent.putExtra("text", text)
            intent.putExtra("id", id)
            setResult(RESULT_OK, intent)
            finish()
        })

        val data1 = ListData("1", "SD", false)
        val data2 = ListData("2", "SMP / SLTP", false)
        val data3 = ListData("3", "SMA / SMK / SLTA / SMEA / MA", false)
        val data4 = ListData("4", "Diploma (1 / 2 / 3)", false)
        val data5 = ListData("5", "Sarjana (S1 / D4)", false)
        val data6 = ListData("6", "Master (S2)", false)
        val data7 = ListData("7", "Doktoral (S3)", false)

        listData.add(data1)
        listData.add(data2)
        listData.add(data3)
        listData.add(data4)
        listData.add(data5)
        listData.add(data6)
        listData.add(data7)

        listAdapter.setData(listData)

        rv_search.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = listAdapter
        }
    }

    private fun initAdapterJenisKelamin() {
        listAdapter = ListAdapter(onItemClicked = { text, id ->
            val intent = Intent()
            intent.putExtra("text", text)
            intent.putExtra("id", id.toInt())
            setResult(RESULT_OK, intent)
            finish()
        })

        val data1 = ListData("1", "Pria", false)
        val data2 = ListData("2", "Wanita", false)

        listData.add(data1)
        listData.add(data2)

        listAdapter.setData(listData)

        rv_search.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = listAdapter
        }
    }

    private fun initAdapterReg(data: List<ProvKot>) {
        listAdapter = ListAdapter(onItemClicked = { text, id ->
            val intent = Intent()
            intent.putExtra("text", text)
            intent.putExtra("id", id.toInt())
            setResult(RESULT_OK, intent)
            finish()
        })

        for (i in data.indices) {
            val datas = ListData(data[i].id.toString(), data[i].value, false)
            listData.add(datas)
        }

        listAdapter.setData(listData)

        rv_search.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = listAdapter
        }

        et_search.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val listDataSearch: ArrayList<ListData> = ArrayList()

                if (listData.isNotEmpty()) {

                    for (i in listData.indices) {
                        if (listData[i].text?.toLowerCase(Locale.getDefault())
                                ?.contains(s.toString()) as Boolean
                        ) {
                            listDataSearch.add(listData[i])
                        }
                    }

                    listAdapter.setData(listDataSearch)

                    rv_search.apply {
                        layoutManager = LinearLayoutManager(context)
                        setHasFixedSize(true)
                        adapter = listAdapter
                    }
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

            }
        })

    }

    private fun initAdapterKeahlian(data: List<Keahlian>) {
        listAdapter = ListAdapter(onItemClicked = { text, id ->
            val intent = Intent()
            intent.putExtra("text", text)
            intent.putExtra("id", id.toInt())
            setResult(RESULT_OK, intent)
            finish()
        })

        for (i in data.indices) {
            val datas = ListData(data[i].idKeahlianRef.toString(), data[i].namaKeahlian, false)
            listData.add(datas)
        }

        listAdapter.setData(listData)

        rv_search.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = listAdapter
        }

        et_search.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val listDataSearch: ArrayList<ListData> = ArrayList()

                if (listData.isNotEmpty()) {

                    for (i in listData.indices) {
                        if (listData[i].text?.toLowerCase(Locale.getDefault())
                                ?.contains(s.toString()) as Boolean
                        ) {
                            listDataSearch.add(listData[i])
                        }
                    }

                    listAdapter.setData(listDataSearch)

                    rv_search.apply {
                        layoutManager = LinearLayoutManager(context)
                        setHasFixedSize(true)
                        adapter = listAdapter
                    }
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

            }
        })

    }

    private fun initAdapterBahasa(data: List<Bahasa>) {
        listAdapter = ListAdapter(onItemClicked = { text, id ->
            val intent = Intent()
            intent.putExtra("text", text)
            intent.putExtra("id", id.toInt())
            setResult(RESULT_OK, intent)
            finish()
        })

        for (i in data.indices) {
            val datas = ListData(data[i].idBahasaRef.toString(), data[i].namaBahasa, false)
            listData.add(datas)
        }

        listAdapter.setData(listData)

        rv_search.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
            adapter = listAdapter
        }

        et_search.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val listDataSearch: ArrayList<ListData> = ArrayList()

                if (listData.isNotEmpty()) {

                    for (i in listData.indices) {
                        if (listData[i].text?.toLowerCase(Locale.getDefault())
                                ?.contains(s.toString()) as Boolean
                        ) {
                            listDataSearch.add(listData[i])
                        }
                    }

                    listAdapter.setData(listDataSearch)

                    rv_search.apply {
                        layoutManager = LinearLayoutManager(context)
                        setHasFixedSize(true)
                        adapter = listAdapter
                    }
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

            }
        })

    }

    private fun initIntentGetKota(){
        val idProvinsi = intent.getIntExtra("id_provinsi", 0)
        viewModel.getKota(idProvinsi)
    }

    private fun initIntentGetKecamatan(){
        val idKota = intent.getIntExtra("id_kota", 0)
        viewModel.getKecamatan(idKota)
    }


}