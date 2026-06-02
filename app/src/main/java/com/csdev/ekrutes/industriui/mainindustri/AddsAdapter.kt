package com.csdev.ekrutes.industriui.mainindustri

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Adds
import com.smarteist.autoimageslider.SliderViewAdapter
import kotlinx.android.synthetic.main.item_adds.view.*

/**
 * Created by Yudi Kurniyawan on 19/08/2021
 */
class AddsAdapter(
    private val onItemClicked: (data: Adds, position: Int) -> Unit) :
    SliderViewAdapter<AddsAdapter.SliderAdapterVH>() {

    private var listData = ArrayList<Adds>()

    fun setData(data: List<Adds>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    @SuppressLint("InflateParams")
    override fun onCreateViewHolder(parent: ViewGroup?): SliderAdapterVH {
        val inflate: View = LayoutInflater.from(parent?.context).inflate(R.layout.item_adds, null)
        return SliderAdapterVH(inflate)
    }

    override fun onBindViewHolder(
        holder: SliderAdapterVH,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, position, onItemClicked)
    }

    class SliderAdapterVH(itemView: View) : SliderViewAdapter.ViewHolder(itemView) {
        @Suppress("DEPRECATION")
        @SuppressLint("SetTextI18n")
        fun bind(
            data: Adds,
            position: Int,
            onItemClicked: (data: Adds, pos: Int) -> Unit
        ) {
            with(itemView) {
                Glide.with(this)
                    .load(data.gambar)
                    .placeholder(R.color.colorPrimary)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(thumb)

                thumb.setOnClickListener {
                    onItemClicked(data, position)
                }
            }
        }
    }
    override fun getCount(): Int  = listData.size

}