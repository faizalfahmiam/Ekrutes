package com.csdev.ekrutes.industriui.hometalent

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Artikel
import kotlinx.android.synthetic.main.item_artikel.view.*

/**
 * Created by Yudi Kurniyawan on 07/07/2021
 */
class ArtikelAdapter(
    private val onItemClicked: (data: Artikel, position: Int) -> Unit
) :
    RecyclerView.Adapter<ArtikelAdapter.ArtikelViewHolder>() {

    private var listData = ArrayList<Artikel>()

    fun setData(data: List<Artikel>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ArtikelViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_artikel, parent, false)
        return ArtikelViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: ArtikelViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, position, onItemClicked)
    }

    class ArtikelViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @Suppress("DEPRECATION")
        @SuppressLint("SetTextI18n")
        fun bind(
            data: Artikel,
            position: Int,
            onItemClicked: (data: Artikel, pos: Int) -> Unit
        ) {
            with(itemView) {
                tv_judul_artikel.text = data.title

                if (!data.date.isNullOrEmpty() && !data.author.isNullOrEmpty()) {
                    tv_tanggal_artikel.text = "${data.date} oleh ${data.author}"
                }else if (!data.date.isNullOrEmpty() && data.author.isNullOrEmpty()){
                    tv_tanggal_artikel.text = "${data.date}"
                }

                if (!data.urlThumnail.isNullOrEmpty()) {
                    Glide.with(context)
                        .load(data.urlThumnail)
                        .into(iv_konten_artikel)
                }

                cl_artikel.setOnClickListener {
                    onItemClicked(data, position)
                }
            }
        }
    }

}