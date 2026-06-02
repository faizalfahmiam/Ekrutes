package com.csdev.ekrutes.industriui.detaillowongan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.gallery
import kotlinx.android.synthetic.main.item_galeri.view.*


class GalleryAdapter(
    private val lowongan: ArrayList<gallery>
) : RecyclerView.Adapter<GalleryAdapter.DataViewHolder>() {

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(low: gallery) {
            itemView.tv_des.text = low.deskripsi
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        DataViewHolder(
            LayoutInflater.from(parent.context).inflate(
                R.layout.item_galeri, parent,
                false
            )
        )

    override fun getItemCount(): Int = lowongan.size

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) =
        holder.bind(lowongan[position])

    fun addData(list: List<gallery>) {
        lowongan.clear()
        lowongan.addAll(list)
    }

}