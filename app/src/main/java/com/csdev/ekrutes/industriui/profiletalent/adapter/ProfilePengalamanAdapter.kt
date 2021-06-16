package com.csdev.ekrutes.industriui.profiletalent.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.PengalamanProfile
import com.csdev.ekrutes.utils.CurrencyHelper.rupiahFormat
import kotlinx.android.synthetic.main.item_pengalaman.view.*

/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */
class ProfilePengalamanAdapter(
    private val onItemClicked: (pengalaman: PengalamanProfile, position: Int) -> Unit
) :
    RecyclerView.Adapter<ProfilePengalamanAdapter.PengalamanViewHolder>() {

    private var listPengalaman = ArrayList<PengalamanProfile>()

    fun setData(pengalaman: List<PengalamanProfile>?) {
        if (pengalaman == null) return
        listPengalaman.clear()
        listPengalaman.addAll(pengalaman)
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
        holder.bind(data, position, onItemClicked)
    }

    class PengalamanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            pengalaman: PengalamanProfile,
            position: Int,
            onItemClicked: (pengalaman: PengalamanProfile, pos: Int) -> Unit
        ) {
            with(itemView) {
                btn_hapus.visibility = View.GONE

                tv_nama_perusahaan.text = pengalaman.namaPerusahaan
                tv_posisi.text = pengalaman.posisiKerja

                if (pengalaman.urlLogo != null){
                    Glide.with(this)
                        .load("https://storage.googleapis.com/ekrutes-prod-static-file/media/"+pengalaman.urlLogo)
                        .into(civ_perusahaan)
                }

                if (pengalaman.nominal != null){
                    tv_gaji.text = rupiahFormat(pengalaman.nominal)
                }else{
                    tv_gaji.text = rupiahFormat("0")
                }

                tv_deskripsi.text = pengalaman.deskripsi

            }
        }
    }

}
