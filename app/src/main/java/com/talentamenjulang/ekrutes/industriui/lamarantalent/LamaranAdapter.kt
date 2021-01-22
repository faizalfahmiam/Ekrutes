package com.talentamenjulang.ekrutes.industriui.lamarantalent

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.ListLamaran

/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */
class LamaranAdapter(
    private val onItemClicked: (lamaran: ListLamaran, position: Int) -> Unit
) :
    RecyclerView.Adapter<LamaranAdapter.LamaranViewHolder>() {

    private var listLamaran = ArrayList<ListLamaran>()

    fun setData(lamaran: List<ListLamaran>?) {
        if (lamaran == null) return
        listLamaran.clear()
        listLamaran.addAll(lamaran)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LamaranViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_lamaran, parent, false)
        return LamaranViewHolder(view)
    }

    override fun getItemCount(): Int = listLamaran.size

    override fun onBindViewHolder(
        holder: LamaranViewHolder,
        position: Int
    ) {
        val data = listLamaran[position]
        holder.bind(data, position, onItemClicked)
    }

    class LamaranViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            lamaran: ListLamaran,
            position: Int,
            onItemClicked: (lamaran: ListLamaran, pos: Int) -> Unit
        ) {
            with(itemView) {

                itemView.setOnClickListener {
                    onItemClicked(lamaran, position)
                }

            }
        }
    }

}
