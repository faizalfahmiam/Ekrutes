package com.csdev.ekrutes.industriui.listnotifikasi

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.ListNotif
import com.csdev.ekrutes.utils.Helper.generateBulan
import kotlinx.android.synthetic.main.item_notifikasi.view.*

/**
 * Created by Yudi Kurniyawan on 24/03/2021
 */
class ListNotifikasiAdapter(
    private val onItemClicked: (data: ListNotif, position: Int) -> Unit
) :
    RecyclerView.Adapter<ListNotifikasiAdapter.ListNotifikasiViewHolder>() {

    private var listData = ArrayList<ListNotif>()

    fun setData(data: List<ListNotif>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ListNotifikasiViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_notifikasi, parent, false)
        return ListNotifikasiViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: ListNotifikasiViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, position, onItemClicked)
    }

    class ListNotifikasiViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @Suppress("DEPRECATION")
        @SuppressLint("SetTextI18n")
        fun bind(
            data: ListNotif,
            position: Int,
            onItemClicked: (data: ListNotif, pos: Int) -> Unit
        ) {
            with(itemView) {
                tv_judul.text = data.judul
                tv_pesan.text = data.deskripsi

                if (data.createdAt != null) {
                    val splitWaktu = data.createdAt.split(" ")
                    val splitTanggal = splitWaktu[0].split("-")
                    tv_tanggal.text = splitTanggal[2] + " " + generateBulan(splitTanggal[1])
                }

                if (data.isRead != "1") {
                    civ_badge_notif.visibility = View.VISIBLE
                    tv_judul.setTextAppearance(context, R.style.baijamJureeBoldSmall)
                    tv_pesan.setTextAppearance(context, R.style.baijamJureeBoldExtraSmall)
                } else {
                    civ_badge_notif.visibility = View.GONE
                    tv_judul.setTextAppearance(context, R.style.baijamJureeSmall)
                    tv_pesan.setTextAppearance(context, R.style.baijamJureeExtraSmall)
                }

                cl_notifikasi.setOnClickListener {
                    onItemClicked(data, position)
                }
            }
        }
    }

}