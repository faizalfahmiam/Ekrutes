package com.csdev.ekrutes.industriui.detailevent

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.PerusahaanEvent
import kotlinx.android.synthetic.main.item_perusahaan_event.view.*

/**
 * Created by Yudi Kurniyawan on 21/03/2021
 */
class PerusahaanEventAdapter(
    private val onItemClicked: (data: PerusahaanEvent, position: Int) -> Unit
) :
    RecyclerView.Adapter<PerusahaanEventAdapter.PerusahaanEventViewHolder>() {

    private var listData = ArrayList<PerusahaanEvent>()

    fun setData(data: List<PerusahaanEvent>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PerusahaanEventViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_perusahaan_event, parent, false)
        return PerusahaanEventViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: PerusahaanEventViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, position, onItemClicked)
    }

    class PerusahaanEventViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            data: PerusahaanEvent,
            position: Int,
            onItemClicked: (data: PerusahaanEvent, pos: Int) -> Unit
        ) {
            with(itemView) {
                Glide.with(context)
                    .load(data.urlLogo)
                    .placeholder(R.drawable.ic_img_profil_lowongan)
                    .into(civ_perusahaan)
                tv_namaperusahaan.text = data.namaPerusahaan
                tv_bidangperusahaan.text = data.bidangIndustri
                cl_perusahaan_event.setOnClickListener {
                    onItemClicked(data, position)
                }
            }
        }
    }

}
