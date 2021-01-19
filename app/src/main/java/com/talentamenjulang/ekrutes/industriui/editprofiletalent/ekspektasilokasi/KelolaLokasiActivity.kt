package com.talentamenjulang.ekrutes.industriui.editprofiletalent.ekspektasilokasi

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.lifecycle.Observer
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.kelola_lokasi_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class KelolaLokasiActivity : BaseActivity(){
    var idprovinsi=0
    var idkota = 0
    private val viewModel by viewModel<EditProfileTalentViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_lokasi_activity)
    }
    override fun onInit() {
        initClick()
        initViewModel()
        btn_berikutnya.setOnClickListener {
            viewModel.updateEkspektasiLokasi(idprovinsi,idkota)
        }
    }
    private fun initViewModel() {
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })
        viewModel.dataprov.observe(this, Observer {

            // Initializing a String Array
            val prov_name = ArrayList<String>()
            val prov_id = ArrayList<Int>()
            for(i in it.indices){
                prov_id.add(it[i].id!!)
                prov_name.add(it[i].value!!)
            }
            // Initializing an ArrayAdapter
            val adapter = ArrayAdapter(
                this, // Context
                android.R.layout.simple_spinner_item, // Layout
                prov_name // Array
            )

            // Set the drop down view resource
            adapter.setDropDownViewResource(android.R.layout.simple_list_item_1)

            // Finally, data bind the spinner object with dapter
            et_provinsi.adapter = adapter

            // Set an on item selected listener for spinner object
            et_provinsi.onItemSelectedListener = object: AdapterView.OnItemSelectedListener{
                override fun onItemSelected(parent:AdapterView<*>, view: View, position: Int, id: Long){
                    // Display the selected item text on text view
                    // text_view.text = "Spinner selected : ${parent.getItemAtPosition(position).toString()}"
                    idprovinsi = prov_id[position]
                    viewModel.getKota(idprovinsi)
                }

                override fun onNothingSelected(parent: AdapterView<*>){
                    // Another interface callback
                }
            }
        })
        viewModel.datakota.observe(this, Observer {

            // Initializing a String Array
            val kota_name = ArrayList<String>()
            val kota_id = ArrayList<Int>()
            for(i in it.indices){
                kota_id.add(it[i].id!!)
                kota_name.add(it[i].value!!)
            }
            // Initializing an ArrayAdapter
            val adapter = ArrayAdapter(
                this, // Context
                android.R.layout.simple_spinner_item, // Layout
                kota_name // Array
            )

            // Set the drop down view resource
            adapter.setDropDownViewResource(android.R.layout.simple_list_item_1)

            // Finally, data bind the spinner object with dapter
            et_kota.adapter = adapter

            // Set an on item selected listener for spinner object
            et_kota.onItemSelectedListener = object: AdapterView.OnItemSelectedListener{
                override fun onItemSelected(parent:AdapterView<*>, view: View, position: Int, id: Long){
                    // Display the selected item text on text view
                    // text_view.text = "Spinner selected : ${parent.getItemAtPosition(position).toString()}"
                    idkota = kota_id[position]
                }

                override fun onNothingSelected(parent: AdapterView<*>){
                    // Another interface callback
                }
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
        viewModel.getProvinsi()
    }
    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

}