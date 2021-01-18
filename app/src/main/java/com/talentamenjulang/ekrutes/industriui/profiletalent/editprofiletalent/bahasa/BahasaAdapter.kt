package com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.bahasa

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.BahasaUser
import com.talentamenjulang.ekrutes.industriui.profiletalent.editprofiletalent.EditProfileTalentViewModel
import kotlinx.android.synthetic.main.item_bahasa.view.*

class BahasaAdapter(
    private val bahasanya: ArrayList<BahasaUser>,
    private val viewModel: EditProfileTalentViewModel
) : RecyclerView.Adapter<BahasaAdapter.DataViewHolder>() {

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(bahasa: BahasaUser, viewModel: EditProfileTalentViewModel) {
            itemView.tv_nama_bahasa.text = bahasa.namaBahasa
            itemView.pb_lisan.progress = bahasa.scoreLisan!!
            itemView.pb_tulisan.progress = bahasa.scoreTulisan!!
            itemView.tv_score_lisan.text = bahasa.scoreLisan!!.toString()
            itemView.tv_score_tulisan.text = bahasa.scoreTulisan!!.toString()
            itemView.tv_hapus.setOnClickListener {
                viewModel.deleteBahasaTalent(bahasa.idUserBahasa)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        DataViewHolder(
            LayoutInflater.from(parent.context).inflate(
                R.layout.item_bahasa, parent,
                false
            )
        )

    override fun getItemCount(): Int = bahasanya.size

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) =
        holder.bind(bahasanya[position],viewModel)

    fun addData(list: List<BahasaUser>) {
        bahasanya.clear()
        bahasanya.addAll(list)
    }

}