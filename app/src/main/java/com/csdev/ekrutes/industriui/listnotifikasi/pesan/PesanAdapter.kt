package com.csdev.ekrutes.industriui.listnotifikasi.pesan

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Pesan
import kotlinx.android.synthetic.main.item_pesan.view.*

/**
 * Created by Yudi Kurniyawan on 31/05/2021
 */
class PesanAdapter(
    private val onItemClicked: (data: Pesan, position: Int) -> Unit
) :
    RecyclerView.Adapter<PesanAdapter.PesanViewHolder>() {

    private var listData = ArrayList<Pesan>()

    fun setData(data: List<Pesan>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PesanViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_pesan, parent, false)
        return PesanViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: PesanViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, position, onItemClicked)
    }

    class PesanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @Suppress("DEPRECATION")
        @SuppressLint("SetTextI18n")
        fun bind(
            data: Pesan,
            position: Int,
            onItemClicked: (data: Pesan, pos: Int) -> Unit
        ) {
            with(itemView) {
                tv_judul.text = data.judul
                tv_deskripsi.text = HtmlCompat.fromHtml(data.deskripsi, HtmlCompat.FROM_HTML_MODE_LEGACY)
                tv_tanggal.text = data.createdAt

                if (!data.gambar.isNullOrEmpty()) {
                    cv_pesan.visibility = View.VISIBLE
                    Glide.with(context)
                        .load(data.gambar)
                        .into(iv_pesan)
                } else {
                    cv_pesan.visibility = View.GONE
                }

                cl_pesan.setOnClickListener {
                    onItemClicked(data, position)
                }
            }
        }
    }

}