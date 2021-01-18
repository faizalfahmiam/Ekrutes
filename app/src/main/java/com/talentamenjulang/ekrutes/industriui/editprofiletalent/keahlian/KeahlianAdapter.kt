package com.talentamenjulang.ekrutes.industriui.editprofiletalent.keahlian

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.KeahlianUser
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import kotlinx.android.synthetic.main.item_bahasa.view.*
import kotlinx.android.synthetic.main.item_keahlian.view.*
import kotlinx.android.synthetic.main.item_keahlian.view.tv_hapus

class KeahlianAdapter(
    private val keahliannya: ArrayList<KeahlianUser>,
    private val viewModel: EditProfileTalentViewModel
) : RecyclerView.Adapter<KeahlianAdapter.DataViewHolder>() {

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(keahlian: KeahlianUser, viewModel: EditProfileTalentViewModel) {
            itemView.tv_keahlian.text = keahlian.namaKeahlian
            itemView.pb_keahlian.progress = keahlian.scoreKeahlian!!
            itemView.tv_score_keahlian.text = keahlian.scoreKeahlian!!.toString()
            itemView.tv_hapus.setOnClickListener {
                viewModel.deleteKeahlianTalent(keahlian.idUserKeahlian)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        DataViewHolder(
            LayoutInflater.from(parent.context).inflate(
                R.layout.item_keahlian, parent,
                false
            )
        )

    override fun getItemCount(): Int = keahliannya.size

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) =
        holder.bind(keahliannya[position],viewModel)

    fun addData(list: List<KeahlianUser>) {
        keahliannya.clear()
        keahliannya.addAll(list)
    }

}