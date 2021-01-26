package com.talentamenjulang.ekrutes.industriui.editprofiletalent.pengalaman

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.BahasaUser
import com.talentamenjulang.ekrutes.data.model.Pengalaman
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.utils.CurrencyHelper
import com.talentamenjulang.ekrutes.utils.CurrencyHelper.RupiahFormat
import kotlinx.android.synthetic.main.item_bahasa.view.*
import kotlinx.android.synthetic.main.item_pengalaman.view.*

class PengalamanAdapter(
    private val bahasanya: ArrayList<Pengalaman>,
    private val viewModel: EditProfileTalentViewModel,
    private val isDelete: Boolean
) : RecyclerView.Adapter<PengalamanAdapter.DataViewHolder>() {

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(pengalaman: Pengalaman, viewModel: EditProfileTalentViewModel, isDelete: Boolean) {
            itemView.tv_nama_perusahaan.text = pengalaman.namaPerusahaan
            itemView.tv_posisi.text = pengalaman.posisiKerja
            itemView.tv_gaji.text = RupiahFormat(pengalaman.nominal as String)
            itemView.tv_deskripsi.text = pengalaman.deskripsi

            itemView.tv_lamabekerja.text = pengalaman.mulaiBekerja+"-"+pengalaman.akhirBekerja

            if (!isDelete){
                itemView.btn_hapus.visibility = View.GONE
            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        DataViewHolder(
            LayoutInflater.from(parent.context).inflate(
                R.layout.item_pengalaman, parent,
                false
            )
        )

    override fun getItemCount(): Int = bahasanya.size

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) =
        holder.bind(bahasanya[position],viewModel, isDelete)

    fun addData(list: List<Pengalaman>) {
        bahasanya.clear()
        bahasanya.addAll(list)
    }

}