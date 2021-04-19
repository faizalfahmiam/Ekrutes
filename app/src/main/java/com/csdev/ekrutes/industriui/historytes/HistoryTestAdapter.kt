package com.csdev.ekrutes.industriui.historytes

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.HistoryTes
import com.csdev.ekrutes.utils.Helper.generateBulan
import kotlinx.android.synthetic.main.item_history.view.*

/**
 * Created by Yudi Kurniyawan on 09/02/2021
 */
class HistoryTestAdapter() : RecyclerView.Adapter<HistoryTestAdapter.HistoryTestViewHolder>() {

    private var listTes = ArrayList<HistoryTes>()

    fun setData(tes: List<HistoryTes>?) {
        if (tes == null) return
        listTes.clear()
        listTes.addAll(tes)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HistoryTestViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_history, parent, false)
        return HistoryTestViewHolder(view)
    }

    override fun getItemCount(): Int = listTes.size

    override fun onBindViewHolder(
        holder: HistoryTestViewHolder,
        position: Int
    ) {
        val data = listTes[position]
        holder.bind(data)
    }

    class HistoryTestViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            historyTes: HistoryTes
        ) {
            with(itemView) {
                tv_judul_tes.text = historyTes.judul

                val splitWaktu = historyTes.waktuSelesaiDikerjakan.split(" ")
                val splitTanggal = splitWaktu[0].split("-")

                tv_tanggal_dikerjakan.text = splitTanggal[2]+" "+generateBulan(splitTanggal[1])+" "+splitTanggal[0]

            }
        }

    }
}
