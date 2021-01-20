package com.talentamenjulang.ekrutes.industriui.editprofiletalent.pengalaman

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.BahasaUser
import com.talentamenjulang.ekrutes.data.model.Pengalaman
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import kotlinx.android.synthetic.main.item_bahasa.view.*
import kotlinx.android.synthetic.main.item_pengalaman.view.*

class PengalamanAdapter(
    private val bahasanya: ArrayList<Pengalaman>,
    private val viewModel: EditProfileTalentViewModel
) : RecyclerView.Adapter<PengalamanAdapter.DataViewHolder>() {

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(pengalaman: Pengalaman, viewModel: EditProfileTalentViewModel) {
            itemView.tv_nama_perusahaan.text = pengalaman.namaPerusahaan
            itemView.tv_posisi.text = pengalaman.jabatanStruktural
            itemView.tv_gaji.text = pengalaman.nominal
            itemView.tv_deskripsi.text = pengalaman.deskripsi
            itemView.tv_lamabekerja.text = pengalaman.mulaiBekerja+"-"+pengalaman.akhirBekerja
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
        holder.bind(bahasanya[position],viewModel)

    fun addData(list: List<Pengalaman>) {
        bahasanya.clear()
        bahasanya.addAll(list)
    }

}