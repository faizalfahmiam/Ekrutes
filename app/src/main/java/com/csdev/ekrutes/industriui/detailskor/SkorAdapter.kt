package com.csdev.ekrutes.industriui.detailskor

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Facet
import com.csdev.ekrutes.data.model.SubFacet
import kotlinx.android.synthetic.main.item_ringkasan_skor.view.*
import kotlinx.android.synthetic.main.item_sub_facet.view.*

/**
 * Created by Yudi Kurniyawan on 08/03/2021
 */
class SkorAdapter() : RecyclerView.Adapter<SkorAdapter.SubFacetViewHolder>() {

    private var listData = ArrayList<Facet>()

    fun setData(data: List<Facet>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SubFacetViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_ringkasan_skor, parent, false)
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
        fun bind(data: Facet) {
            with(itemView) {
                tv_rinkasan_nama.text = data.namaFacet1
                tv_rinkasan_skor.text = data.skor!!
                pb_skor.progress = data.skor!!.toFloat().toInt()
            }
        }
    }

}