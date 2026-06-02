package com.csdev.ekrutes.industriui.detailskor

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Deskripsi__1
import com.csdev.ekrutes.data.model.SubFacet
import kotlinx.android.synthetic.main.item_rincian_narasi.view.*
import kotlinx.android.synthetic.main.item_sub_facet.view.*

/**
 * Created by Yudi Kurniyawan on 08/03/2021
 */
class NarasiAdapter() : RecyclerView.Adapter<NarasiAdapter.SubFacetViewHolder>() {

    private var listData = ArrayList<Deskripsi__1>()

    fun setData(data: List<Deskripsi__1>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SubFacetViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_rincian_narasi, parent, false)
        return SubFacetViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: SubFacetViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data)
    }

    class SubFacetViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(data: Deskripsi__1) {
            with(itemView) {
                var namaf =""
                if(!data.namaFacet1.isNullOrEmpty()){
                    namaf = data.namaFacet1!!
                }else{
                    namaf = data.namaFacet2!!
                }
                tv_rincian_kategori.text = namaf
                var des = data.deksripsi!!.joinToString(",","","")
                tv_rincian_narasi.text = des!!.replace("gtnama", "Anda")
            }
        }
    }

}