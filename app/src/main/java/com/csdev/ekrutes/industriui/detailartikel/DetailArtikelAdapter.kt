package com.csdev.ekrutes.industriui.detailartikel

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Artikel
import com.csdev.ekrutes.data.model.ArtikelTerkait
import kotlinx.android.synthetic.main.item_artikel_terkait.view.*

/**
 * Created by Yudi Kurniyawan on 07/07/2021
 */
class DetailArtikelAdapter(
    private val onItemClicked: (data: ArtikelTerkait, position: Int) -> Unit
) :
    RecyclerView.Adapter<DetailArtikelAdapter.DetailArtikelViewHolder>() {

    private var listData = ArrayList<ArtikelTerkait>()

    fun setData(data: List<ArtikelTerkait>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DetailArtikelViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_artikel_terkait, parent, false)
        return DetailArtikelViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: DetailArtikelViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, position, onItemClicked)
    }

    class DetailArtikelViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @Suppress("DEPRECATION")
        @SuppressLint("SetTextI18n")
        fun bind(
            data: ArtikelTerkait,
            position: Int,
            onItemClicked: (data: ArtikelTerkait, pos: Int) -> Unit
        ) {
            with(itemView) {
                tv_judul_artikel_terkait.text = data.title
                if (!data.urlThumnail.isNullOrEmpty()) {
                    Glide.with(context)
                        .load(data.urlThumnail)
                        .into(iv_artikel_terkait)
                }

                cl_artikel_terkait.setOnClickListener {
                    onItemClicked(data, position)
                }
            }
        }
    }

}