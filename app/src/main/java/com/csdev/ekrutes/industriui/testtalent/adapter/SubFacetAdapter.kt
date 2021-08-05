package com.csdev.ekrutes.industriui.testtalent.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Facet
import com.csdev.ekrutes.data.model.SubFacet
import kotlinx.android.synthetic.main.item_sub_facet.view.*

/**
 * Created by Yudi Kurniyawan on 08/03/2021
 */
class SubFacetAdapter() : RecyclerView.Adapter<SubFacetAdapter.SubFacetViewHolder>() {

    private var listData = ArrayList<SubFacet>()

    fun setData(data: List<SubFacet>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SubFacetViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_sub_facet, parent, false)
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
        fun bind(data: SubFacet) {
            with(itemView) {
                tv_subfacet.text = data.namaSubFacet2
                tv_deskripsi.text = data.deskripsi
            }
        }
    }

}