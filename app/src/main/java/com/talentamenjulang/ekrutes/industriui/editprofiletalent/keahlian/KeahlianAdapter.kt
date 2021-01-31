package com.talentamenjulang.ekrutes.industriui.editprofiletalent.keahlian

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.KeahlianProfile
import com.talentamenjulang.ekrutes.data.model.KeahlianUser
import com.talentamenjulang.ekrutes.data.model.Pengalaman
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.industriui.profiletalent.adapter.ProfileKeahlianAdapter
import kotlinx.android.synthetic.main.item_bahasa.view.*
import kotlinx.android.synthetic.main.item_keahlian.view.*
import kotlinx.android.synthetic.main.item_keahlian.view.tv_hapus

class KeahlianAdapter(
    private val onItemClicked: (keahlian: KeahlianUser, position: Int) -> Unit,
    private val onDeleteClicked: (keahlian: KeahlianUser, position: Int) -> Unit
) :
    RecyclerView.Adapter<KeahlianAdapter.KeahlianViewHolder>() {

    private var listKeahlian = ArrayList<KeahlianUser>()

    fun setData(keahlian: List<KeahlianUser>?) {
        if (keahlian == null) return
        listKeahlian.clear()
        listKeahlian.addAll(keahlian)
    }

    fun deleteItem(position: Int){
        listKeahlian.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, listKeahlian.size)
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
        holder.bind(data, position, onItemClicked, onDeleteClicked)
    }

    class KeahlianViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            keahlian: KeahlianUser,
            position: Int,
            onItemClicked: (keahlian: KeahlianUser, pos: Int) -> Unit,
            onDeleteClicked: (keahlian: KeahlianUser, position: Int) -> Unit
        ) {
            with(itemView) {

                tv_keahlian.text = keahlian.namaKeahlian
                pb_keahlian.progress = keahlian.scoreKeahlian as Int
                tv_score_keahlian.text = keahlian.scoreKeahlian.toString()

                cl_keahlian.setOnClickListener {
                    onItemClicked(keahlian, position)
                }

                tv_hapus.setOnClickListener {
                    onDeleteClicked(keahlian, position)
                }

            }
        }
    }

}