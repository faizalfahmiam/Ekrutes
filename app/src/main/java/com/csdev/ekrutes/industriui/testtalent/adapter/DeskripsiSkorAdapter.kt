package com.csdev.ekrutes.industriui.testtalent.adapter

import android.annotation.SuppressLint
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Skor
import com.csdev.ekrutes.data.model.Skors
import com.csdev.ekrutes.industriui.detailskor.DetailSkorActivity
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import kotlinx.android.synthetic.main.item__deskripsi_skor.view.*
import kotlinx.android.synthetic.main.item_skor.view.*
import kotlinx.android.synthetic.main.item_skor.view.civ_skor

/**
 * Created by Yudi Kurniyawan on 08/03/2021
 */
class DeskripsiSkorAdapter() : RecyclerView.Adapter<DeskripsiSkorAdapter.SkorViewHolder>() {

    private var listData = ArrayList<Skors>()
    private var facetAdapter: FacetAdapter = FacetAdapter()

    fun setData(data: List<Skors>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SkorViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item__deskripsi_skor, parent, false)
        return SkorViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: SkorViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, facetAdapter, position)
    }

    class SkorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            data: Skors,
            facetAdapter: FacetAdapter,
            position: Int
        ) {
            with(itemView) {

                tv_nama_kategori.text = data.namaKategori
                Glide.with(this)
                    .load(data.urlIcon)
                    .error(R.drawable.work_aptitude_rev)
                    .placeholder(R.drawable.work_aptitude_rev)
                    .into(iv_kategori)

                if (!data.deskripsi.isNullOrEmpty()) {
                    val des = data.deskripsi!!.joinToString(prefix = "", postfix = "")
                    val strDes = des.replace("gtnama", "Anda")
                    tv_narasi.text = strDes
                    bt_lihat_tes.visibility = View.VISIBLE
                }
                if (!data.hasil.isNullOrEmpty()) {
                    tv_narasi.text = data.hasil
                    bt_lihat_tes.visibility = View.VISIBLE
                }
                bt_lihat_tes.setOnClickListener {
                    val intent = Intent(context, DetailSkorActivity::class.java)
                    intent.putExtra("id_sesi_user", data.idSesiUser.toString())
                    intent.putExtra("id_kategori", data.idKategori.toString())
                    context.startActivity(intent)
                }
                ambil_tes.setOnClickListener {
                    val intent = Intent(context, WebviewTesActivity::class.java)
                    intent.putExtra("url", data.url)
                    intent.putExtra("idSesi", data.idSesi.toString())
                    context.startActivity(intent)
                }
                if(!data.waktuPengerjaan.isNullOrEmpty()){
                    tv_waktu_pengerjaan.text = data.waktuPengerjaan
                }

                if (data.idSesiUser==null) {
                    ambil_tes.visibility = View.VISIBLE
                    bt_lihat_tes.visibility = View.GONE
                    tv_dikerjakan.visibility = View.GONE
                }
            }
        }
    }
}

