package com.csdev.ekrutes.industriui.testtalent.adapter

import android.annotation.SuppressLint
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Facet
import com.csdev.ekrutes.industriui.detailskor.DetailSkorActivity
import kotlinx.android.synthetic.main.item_facet.view.*

/**
 * Created by Yudi Kurniyawan on 08/03/2021
 */
class FacetAdapter : RecyclerView.Adapter<FacetAdapter.FacetViewHolder>() {

    private var listData = ArrayList<Facet>()

    fun setData(data: List<Facet>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FacetViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_facet, parent, false)
        return FacetViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: FacetViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data)
    }

    class FacetViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(data: Facet) {
            with(itemView) {

                tv_facet.text = data.namaFacet1
                val skorDouble = data.skor?.toDouble()
                val skorInt = skorDouble?.toInt()

                tv_score_facet.text = "${skorInt.toString()} / " + data.bobotMaksimum.toString()
                pb_facet.max = data.bobotMaksimum ?: 0

                if (skorInt != null) {
                    pb_facet.progress = skorInt
                }

                cl_facet.setOnClickListener {
                    val intent = Intent(context, DetailSkorActivity::class.java)
                    intent.putExtra("facet", data)
                    context.startActivity(intent)
                }

            }
        }

    }

}