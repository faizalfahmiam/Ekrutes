package com.talentamenjulang.ekrutes.industriui.editprofiletalent.ekspektasilokasi

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.kelola_lokasi_activity.*

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class KelolaLokasiActivity : BaseActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kelola_lokasi_activity)
    }

    override fun onInit() {
        initClick()
        // Initializing a String Array
        val colors = arrayOf("Red","Green","Blue","Yellow","Black","Crimson","Orange")

        // Initializing an ArrayAdapter
        val adapter = ArrayAdapter(
            this, // Context
            android.R.layout.simple_spinner_item, // Layout
            colors // Array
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
                et_kota.adapter = adapter
            }

            override fun onNothingSelected(parent: AdapterView<*>){
                // Another interface callback
            }
        }

    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

}