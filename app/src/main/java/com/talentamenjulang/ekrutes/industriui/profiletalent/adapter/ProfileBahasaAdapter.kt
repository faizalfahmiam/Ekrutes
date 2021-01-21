package com.talentamenjulang.ekrutes.industriui.profiletalent.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.BahasaProfile
import kotlinx.android.synthetic.main.item_bahasa.view.*

/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */
class ProfileBahasaAdapter(
    private val onItemClicked: (bahasa: BahasaProfile, position: Int) -> Unit
) :
    RecyclerView.Adapter<ProfileBahasaAdapter.BahasaViewHolder>() {

    private var listBahasa = ArrayList<BahasaProfile>()

    fun setData(bahasa: List<BahasaProfile>?) {
        if (bahasa == null) return
        listBahasa.clear()
        listBahasa.addAll(bahasa)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BahasaViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_bahasa, parent, false)
        return BahasaViewHolder(view)
    }

    override fun getItemCount(): Int = listBahasa.size

    override fun onBindViewHolder(
        holder: BahasaViewHolder,
        position: Int
    ) {
        val data = listBahasa[position]
        holder.bind(data, position, onItemClicked)
    }

    class BahasaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            bahasa: BahasaProfile,
            position: Int,
            onItemClicked: (bahasa: BahasaProfile, pos: Int) -> Unit
        ) {
            with(itemView) {
                tv_hapus.visibility = View.GONE

                tv_nama_bahasa.text = bahasa.namaBahasa
                pb_lisan.progress = bahasa.scoreLisan.toInt()
                pb_tulisan.progress = bahasa.scoreTulisan.toInt()
                tv_score_lisan.text = bahasa.scoreLisan
                tv_score_tulisan.text = bahasa.scoreTulisan

            }
        }
    }

}
