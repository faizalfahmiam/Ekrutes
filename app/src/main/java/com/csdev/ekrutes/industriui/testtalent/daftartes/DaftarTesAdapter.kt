package com.csdev.ekrutes.industriui.testtalent.daftartes

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.BasicTes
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
                Glide.with(context).load(basicTes.urlIcon).into(civ_tes)

                if (basicTes.statusTest == "0") {
                    cl_daftar_test.setOnClickListener {
                        onItemClicked(basicTes, position)
                    }
                }else{
                    tv_test.setTextColor(
                        ContextCompat.getColor(context,R.color.colorTextDisabled))
                    iv_icontes.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.icon_check_circle_green))
                }
            }
        }
    }

}
