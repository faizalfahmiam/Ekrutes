package com.csdev.ekrutes.industriui.hometalent.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Skor
import kotlinx.android.synthetic.main.item_skor.view.*

/**
 * Created by Yudi Kurniyawan on 08/03/2021
 */
class SkorAdapter() : RecyclerView.Adapter<SkorAdapter.SkorViewHolder>() {

    private var listData = ArrayList<Skor>()
    private var facetAdapter : FacetAdapter = FacetAdapter()

    fun setData(data: List<Skor>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SkorViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_skor, parent, false)
        return SkorViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: SkorViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, facetAdapter)
    }

    class SkorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(data: Skor, facetAdapter: FacetAdapter) {
            with(itemView) {

                Glide.with(this)
                    .load(data.urlIcon)
                    .error(R.drawable.work_aptitude_rev)
                    .placeholder(R.drawable.work_aptitude_rev)
                    .into(civ_skor)
                tv_skor.text = data.namaKategori

                if (data.facet!!.isNotEmpty()) {
                    facetAdapter.setData(data.facet)
                    rv_skor.apply {
                        layoutManager = LinearLayoutManager(context)
                        setHasFixedSize(true)
                        adapter = facetAdapter
                    }
                    rv_skor.visibility = View.VISIBLE
                    cl_nodata.visibility = View.GONE
                }else{
                    rv_skor.visibility = View.GONE
                    cl_nodata.visibility = View.VISIBLE
                }

            }
        }
    }

}