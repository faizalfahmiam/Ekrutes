package com.csdev.ekrutes.industriui.lowonganevent

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.LowonganEvent
import kotlinx.android.synthetic.main.item_lowongan_event.view.*

/**
 * Created by Yudi Kurniyawan on 22/03/2021
 */
class LowonganEventAdapter(
    private val onItemClicked: (data: LowonganEvent, position: Int) -> Unit
) :
    RecyclerView.Adapter<LowonganEventAdapter.LowonganEventViewHolder>() {

    private var listData = ArrayList<LowonganEvent>()

    fun setData(data: List<LowonganEvent>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LowonganEventViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_lowongan_event, parent, false)
        return LowonganEventViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: LowonganEventViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, position, onItemClicked)
    }

    class LowonganEventViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            data: LowonganEvent,
            position: Int,
            onItemClicked: (data: LowonganEvent, pos: Int) -> Unit
        ) {
            with(itemView) {
                Glide.with(context)
                    .load(data.logoPerusahaan)
                    .placeholder(R.drawable.ic_img_profil_lowongan)
                    .into(civ_perusahaan)
                tv_namalowongan.text = data.judul

                if (data.lokasiLowongan != null){
                    if (data.lokasiLowongan?.isNotEmpty() as Boolean){
                        tv_lokasilowongan.text = data.lokasiLowongan
                    }else{
                        tv_lokasilowongan.text = "-"
                    }
                }else{
                    tv_lokasilowongan.text = "-"
                }

                cl_lowongan_event.setOnClickListener {
                    onItemClicked(data, position)
                }
            }
        }
    }

}
