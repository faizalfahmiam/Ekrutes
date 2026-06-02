package com.csdev.ekrutes.industriui.listevent

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.ListEvent
import kotlinx.android.synthetic.main.item_event.view.*

/**
 * Created by Yudi Kurniyawan on 22/03/2021
 */
class ListEventAdapter(
    private val onItemClicked: (data: ListEvent, position: Int) -> Unit
) :
    RecyclerView.Adapter<ListEventAdapter.ListEventViewHolder>() {

    private var listData = ArrayList<ListEvent>()

    fun setData(data: List<ListEvent>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ListEventViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_event, parent, false)
        return ListEventViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: ListEventViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, position, onItemClicked)
    }

    class ListEventViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            data: ListEvent,
            position: Int,
            onItemClicked: (data: ListEvent, pos: Int) -> Unit
        ) {
            with(itemView) {

                Glide.with(context)
                    .load(data.gambarHeader)
                    .placeholder(R.color.colorPrimary)
                    .into(iv_event)

                tv_nama_event.text = data.judul
                tv_waktu_event.text = "${data.waktuBuka} - ${data.waktuTutup}"

                val listKota: ArrayList<String> = ArrayList()
                if (data.kotaEvent != null){
                    for (i in data.kotaEvent!!.indices){
                        data.kotaEvent!![i].namaKota.let {
                            if (it != null) {
                                listKota.add(it)
                            }
                        }
                    }
                    var alamat = "-"

                    if(listKota.size > 0 ){
                        alamat = listKota.joinToString("\n")
                    }

                    tv_lokasi_event.text = alamat

                }

                cl_event.setOnClickListener {
                    onItemClicked(data, position)
                }
            }
        }
    }

}
