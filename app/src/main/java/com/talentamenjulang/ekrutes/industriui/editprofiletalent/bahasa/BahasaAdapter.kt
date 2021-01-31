package com.talentamenjulang.ekrutes.industriui.editprofiletalent.bahasa

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.BahasaProfile
import com.talentamenjulang.ekrutes.data.model.BahasaUser
import com.talentamenjulang.ekrutes.data.model.KeahlianUser
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.industriui.profiletalent.adapter.ProfileBahasaAdapter
import kotlinx.android.synthetic.main.item_bahasa.view.*

class BahasaAdapter(
    private val onItemClicked: (bahasa: BahasaUser, position: Int) -> Unit,
    private val onDeleteClicked: (bahasa: BahasaUser, position: Int) -> Unit
) :
    RecyclerView.Adapter<BahasaAdapter.BahasaViewHolder>() {

    private var listBahasa = ArrayList<BahasaUser>()

    fun setData(bahasa: List<BahasaUser>?) {
        if (bahasa == null) return
        listBahasa.clear()
        listBahasa.addAll(bahasa)
    }

    fun deleteItem(position: Int){
        listBahasa.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, listBahasa.size)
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
        holder.bind(data, position, onItemClicked, onDeleteClicked)
    }

    class BahasaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            bahasa: BahasaUser,
            position: Int,
            onItemClicked: (bahasa: BahasaUser, pos: Int) -> Unit,
            onDeleteClicked: (bahasa: BahasaUser, position: Int) -> Unit
        ) {
            with(itemView) {
                tv_nama_bahasa.text = bahasa.namaBahasa
                pb_lisan.progress = bahasa.scoreLisan as Int
                pb_tulisan.progress = bahasa.scoreTulisan as Int
                tv_score_lisan.text = bahasa.scoreLisan.toString()
                tv_score_tulisan.text = bahasa.scoreTulisan.toString()

                cl_bahasa.setOnClickListener {
                    onItemClicked(bahasa, position)
                }

                tv_hapus.setOnClickListener {
                    onDeleteClicked(bahasa, position)
                }

            }
        }
    }

}
