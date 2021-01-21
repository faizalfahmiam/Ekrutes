package com.talentamenjulang.ekrutes.industriui.profiletalent.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.KeahlianProfile
import kotlinx.android.synthetic.main.item_keahlian.view.*

/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */
class ProfileKeahlianAdapter(
    private val onItemClicked: (keahlian: KeahlianProfile, position: Int) -> Unit
) :
    RecyclerView.Adapter<ProfileKeahlianAdapter.KeahlianViewHolder>() {

    private var listKeahlian = ArrayList<KeahlianProfile>()

    fun setData(keahlian: List<KeahlianProfile>?) {
        if (keahlian == null) return
        listKeahlian.clear()
        listKeahlian.addAll(keahlian)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): KeahlianViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_keahlian, parent, false)
        return KeahlianViewHolder(view)
    }

    override fun getItemCount(): Int = listKeahlian.size

    override fun onBindViewHolder(
        holder: KeahlianViewHolder,
        position: Int
    ) {
        val data = listKeahlian[position]
        holder.bind(data, position, onItemClicked)
    }

    class KeahlianViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            keahlian: KeahlianProfile,
            position: Int,
            onItemClicked: (keahlian: KeahlianProfile, pos: Int) -> Unit
        ) {
            with(itemView) {
                tv_hapus.visibility = View.GONE

                tv_keahlian.text = keahlian.namaKeahlian
                pb_keahlian.progress = keahlian.scoreKeahlian.toInt()
                tv_score_keahlian.text = keahlian.scoreKeahlian

            }
        }
    }

}
