package com.talentamenjulang.ekrutes.industriui.jobtalent

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.Lowongan
import kotlinx.android.synthetic.main.item_job.view.*

class JobAdapter(
    private val users: ArrayList<Lowongan>
) : RecyclerView.Adapter<JobAdapter.DataViewHolder>() {

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(user: Lowongan) {
            itemView.textViewUserName.text = user.judul
            itemView.textViewUserEmail.text = user.namaPerusahaan
            Glide.with(itemView.imageViewAvatar.context)
                .load(user.logoPerusahaan)
                .into(itemView.imageViewAvatar)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        DataViewHolder(
            LayoutInflater.from(parent.context).inflate(
                R.layout.item_job, parent,
                false
            )
        )

    override fun getItemCount(): Int = users.size

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) =
        holder.bind(users[position])

    fun addData(list: List<Lowongan>) {
        users.addAll(list)
    }

}