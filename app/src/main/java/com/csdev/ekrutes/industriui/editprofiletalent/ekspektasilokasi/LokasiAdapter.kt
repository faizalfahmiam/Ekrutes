package com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.lokasiHarapan
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import kotlinx.android.synthetic.main.item_lokasi.view.*

class LokasiAdapter(
    private val bahasanya: ArrayList<lokasiHarapan>,
    private val viewModel: EditProfileTalentViewModel
) : RecyclerView.Adapter<LokasiAdapter.DataViewHolder>() {

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(lokasi: lokasiHarapan, viewModel: EditProfileTalentViewModel) {
            val str = lokasi.namaKota+","+lokasi.namaProvinsi
            itemView.tv_nama.text = str
            itemView.iv_hapus.setOnClickListener {
                viewModel.deletLokasiHarapan(lokasi.idUserLokasiHarapan)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        DataViewHolder(
            LayoutInflater.from(parent.context).inflate(
                R.layout.item_lokasi, parent,
                false
            )
        )

    override fun getItemCount(): Int = bahasanya.size

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) =
        holder.bind(bahasanya[position],viewModel)

    fun addData(list: List<lokasiHarapan>) {
        bahasanya.clear()
        bahasanya.addAll(list)
    }

}