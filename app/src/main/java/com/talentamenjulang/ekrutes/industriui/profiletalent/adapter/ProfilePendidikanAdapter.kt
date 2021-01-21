package com.talentamenjulang.ekrutes.industriui.profiletalent.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.PendidikanProfile
import kotlinx.android.synthetic.main.item_pendidikan.view.*

/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */
class ProfilePendidikanAdapter(
    private val onItemClicked: (pendidikan: PendidikanProfile, position: Int) -> Unit
) :
    RecyclerView.Adapter<ProfilePendidikanAdapter.PendidikanViewHolder>() {

    private var listPendidikan = ArrayList<PendidikanProfile>()

    fun setData(pendidikan: List<PendidikanProfile>?) {
        if (pendidikan == null) return
        listPendidikan.clear()
        listPendidikan.addAll(pendidikan)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PendidikanViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_profile_pendidikan, parent, false)
        return PendidikanViewHolder(view)
    }

    override fun getItemCount(): Int = listPendidikan.size

    override fun onBindViewHolder(
        holder: PendidikanViewHolder,
        position: Int
    ) {
        val data = listPendidikan[position]
        holder.bind(data, position, onItemClicked)
    }

    class PendidikanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            pendidikan: PendidikanProfile,
            position: Int,
            onItemClicked: (pendidikan: PendidikanProfile, pos: Int) -> Unit
        ) {
            with(itemView) {
                tv_hapus.visibility = View.GONE

                tv_kampus.text = pendidikan.namaInstitusi
                tv_tahunlulus.text = pendidikan.tahunKelulusan
                tv_bidang.text = pendidikan.namaProgramStudi

                cl_pendidikan.setOnClickListener {
                    onItemClicked(pendidikan, position)
                }

            }
        }
    }

}
