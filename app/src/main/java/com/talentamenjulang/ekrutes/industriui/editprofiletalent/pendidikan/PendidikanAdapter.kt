package com.talentamenjulang.ekrutes.industriui.editprofiletalent.pendidikan

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.Pendidikan
import kotlinx.android.synthetic.main.item_pendidikan.view.*

/**
 * Created by Yudi Kurniyawan on 19/01/2021
 */
class PendidikanAdapter(private val onItemClicked: (pendidikan: Pendidikan, position: Int) -> Unit, private val onDeleteClicked: (pendidikan: Pendidikan, position: Int) -> Unit) :
    RecyclerView.Adapter<PendidikanAdapter.PendidikanViewHolder>() {

    private var listPendidikan = ArrayList<Pendidikan>()
    private var isHapus = false

    fun setData(pendidikan: List<Pendidikan>?, hapus : Boolean) {
        if (pendidikan == null) return
        listPendidikan.clear()
        listPendidikan.addAll(pendidikan)
        isHapus = hapus
    }

    fun deleteItem(position: Int){
        listPendidikan.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, listPendidikan.size)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PendidikanViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_pendidikan, parent, false)
        return PendidikanViewHolder(view)
    }

    override fun getItemCount(): Int = listPendidikan.size

    override fun onBindViewHolder(
        holder: PendidikanViewHolder,
        position: Int
    ) {
        val data = listPendidikan[position]
        holder.bind(data, position, onItemClicked, onDeleteClicked, isHapus)
    }

    class PendidikanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(pendidikan: Pendidikan, position: Int, onItemClicked: (pendidikan: Pendidikan, pos: Int) -> Unit, onDeleteClicked: (pendidikan: Pendidikan, pos: Int) -> Unit, isHapus : Boolean) {
            with(itemView) {

                if (isHapus){
                    tv_hapus.visibility = View.VISIBLE
                }else{
                    tv_hapus.visibility = View.GONE
                }

                tv_kampus.text = pendidikan.namaInstitusi
                tv_tahunlulus.text = pendidikan.tahunKelulusan
                tv_bidang.text = pendidikan.namaProgramstudi

                cl_pendidikan.setOnClickListener {
                    onItemClicked(pendidikan, position)
                }

                tv_hapus.setOnClickListener {
                    onDeleteClicked(pendidikan, position)
                }

            }
        }
    }

}
