package com.csdev.ekrutes.industriui.editprofiletalent.pengalaman

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Pengalaman
import com.csdev.ekrutes.utils.CurrencyHelper
import kotlinx.android.synthetic.main.item_pengalaman.view.*

/**
 * Created by Yudi Kurniyawan on 31/01/2021
 */
class PengalamanAdapter(
    private val onItemClicked: (pengalaman: Pengalaman, position: Int) -> Unit,
    private val onDeleteClicked: (pengalaman: Pengalaman, position: Int) -> Unit
) :
    RecyclerView.Adapter<PengalamanAdapter.PengalamanViewHolder>() {

    private var listPengalaman = ArrayList<Pengalaman>()

    fun setData(pengalaman: List<Pengalaman>?) {
        if (pengalaman == null) return
        listPengalaman.clear()
        listPengalaman.addAll(pengalaman)
    }

    fun deleteItem(position: Int){
        listPengalaman.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, listPengalaman.size)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PengalamanViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_pengalaman, parent, false)
        return PengalamanViewHolder(view)
    }

    override fun getItemCount(): Int = listPengalaman.size

    override fun onBindViewHolder(
        holder: PengalamanViewHolder,
        position: Int
    ) {
        val data = listPengalaman[position]
        holder.bind(data, position, onItemClicked, onDeleteClicked)
    }

    class PengalamanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            pengalaman: Pengalaman,
            position: Int,
            onItemClicked: (pengalaman: Pengalaman, pos: Int) -> Unit, onDeleteClicked: (pengalaman: Pengalaman, pos: Int) -> Unit) {
            with(itemView) {

                tv_nama_perusahaan.text = pengalaman.namaPerusahaan

                if (pengalaman.urlLogo != null){
                    Glide.with(this)
                        .load(pengalaman.urlLogo)
                        .into(civ_perusahaan)
                }

                if (pengalaman.idPosisi == 0){
                    tv_posisi.text = pengalaman.customJabatan
                }else{
                    tv_posisi.text = pengalaman.posisiKerja
                }

                if (pengalaman.nominal != null){
                    tv_gaji.text = CurrencyHelper.rupiahFormat(pengalaman.nominal as String)
                }else{
                    tv_gaji.text = CurrencyHelper.rupiahFormat("0")
                }

                tv_deskripsi.text = pengalaman.deskripsi
                cl_pengalaman.setOnClickListener {
                    onItemClicked(pengalaman, position)
                }
                btn_hapus.setOnClickListener {
                    onDeleteClicked(pengalaman, position)
                }

            }
        }
    }

}
