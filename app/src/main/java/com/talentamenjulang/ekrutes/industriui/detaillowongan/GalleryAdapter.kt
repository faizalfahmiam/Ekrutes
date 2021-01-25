package com.talentamenjulang.ekrutes.industriui.detaillowongan

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.Lowongan
import com.talentamenjulang.ekrutes.data.model.gallery
import com.talentamenjulang.ekrutes.industriui.detaillowongan.DetaiLowonganActivity
import com.talentamenjulang.ekrutes.utils.CurrencyHelper
import kotlinx.android.synthetic.main.item_galeri.view.*
import kotlinx.android.synthetic.main.item_lowongan.view.*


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