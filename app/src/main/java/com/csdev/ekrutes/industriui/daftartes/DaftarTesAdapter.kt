package com.csdev.ekrutes.industriui.daftartes

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.BahasaProfile
import com.csdev.ekrutes.data.model.BasicTes
import com.csdev.ekrutes.industriui.profiletalent.adapter.ProfileBahasaAdapter
import kotlinx.android.synthetic.main.item_bahasa.view.*
import kotlinx.android.synthetic.main.item_daftar_tes.view.*


/**
 * Created By Yudi kurniyawan on 06/02/21.
 */
class DaftarTesAdapter(
    private val onItemClicked: (basicTes: BasicTes, position: Int) -> Unit
) :
    RecyclerView.Adapter<DaftarTesAdapter.DaftarTesViewHolder>() {

    private var listTes = ArrayList<BasicTes>()

    fun setData(tes: List<BasicTes>?) {
        if (tes == null) return
        listTes.clear()
        listTes.addAll(tes)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DaftarTesViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_daftar_tes, parent, false)
        return DaftarTesViewHolder(view)
    }

    override fun getItemCount(): Int = listTes.size

    override fun onBindViewHolder(
        holder: DaftarTesViewHolder,
        position: Int
    ) {
        val data = listTes[position]
        holder.bind(data, position, onItemClicked)
    }

    class DaftarTesViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            basicTes: BasicTes,
            position: Int,
            onItemClicked: (basicTes: BasicTes, pos: Int) -> Unit
        ) {
            with(itemView) {
                tv_test.text = basicTes.nama
                cl_daftar_test.setOnClickListener {
                    onItemClicked(basicTes, position)
                }
            }
        }
    }

}
