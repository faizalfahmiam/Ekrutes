package com.csdev.ekrutes.industriui.undangantes

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.UndanganTes
import com.csdev.ekrutes.utils.Helper.generateBulan
import kotlinx.android.synthetic.main.item_undangan_tes.view.*


/**
 * Created By Yudi kurniyawan on 08/02/21.
 */
class UndanganTestAdapter(
    private val onItemClicked: (undanganTes: UndanganTes, position: Int) -> Unit
) :
    RecyclerView.Adapter<UndanganTestAdapter.UndanganTestViewHolder>() {

    private var listTes = ArrayList<UndanganTes>()

    fun setData(tes: List<UndanganTes>?) {
        if (tes == null) return
        listTes.clear()
        listTes.addAll(tes)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UndanganTestViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_undangan_tes, parent, false)
        return UndanganTestViewHolder(view)
    }

    override fun getItemCount(): Int = listTes.size

    override fun onBindViewHolder(
        holder: UndanganTestViewHolder,
        position: Int
    ) {
        val data = listTes[position]
        holder.bind(data, position, onItemClicked)
    }

    class UndanganTestViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            undanganTes: UndanganTes,
            position: Int,
            onItemClicked: (undanganTes: UndanganTes, pos: Int) -> Unit
        ) {
            with(itemView) {
                tv_judul_undangan_tes.text = undanganTes.judul
                tv_instans_undang_tes.text = undanganTes.namaPerusahaan

                val waktuSplit = undanganTes.waktuDiundang.split(" ")
                val tglSplit = waktuSplit[0].split("-")
                val bulan = generateBulan(tglSplit[1])

                tv_tanggal_undangan_tes.text = tglSplit[2] + " $bulan"


                cl_undangan_tes.setOnClickListener {
                    if (undanganTes.statusTes == "1") {
                        Toast.makeText(context, "Undangan tes sudah selesai", Toast.LENGTH_SHORT).show()
                    } else {
                        onItemClicked(undanganTes, position)
                    }
                }
            }
        }

    }
}
