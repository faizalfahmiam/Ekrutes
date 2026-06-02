package com.csdev.ekrutes.industriui.wawancaratalent

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.ListWawancara
import com.csdev.ekrutes.utils.Helper.generateBulan
import com.csdev.ekrutes.utils.Helper.generateStatusWawancara
import kotlinx.android.synthetic.main.item_wawancara.view.*

/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */
class WawancaraAdapter(
    private val onItemClicked: (wawancara: ListWawancara, position: Int) -> Unit
) :
    RecyclerView.Adapter<WawancaraAdapter.WawancaraViewHolder>() {

    private var listWawancara = ArrayList<ListWawancara>()

    fun setData(wawancara: List<ListWawancara>?) {
        if (wawancara == null) return
        listWawancara.clear()
        listWawancara.addAll(wawancara)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WawancaraViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_wawancara, parent, false)
        return WawancaraViewHolder(view)
    }

    override fun getItemCount(): Int = listWawancara.size

    override fun onBindViewHolder(
        holder: WawancaraViewHolder,
        position: Int
    ) {
        val data = listWawancara[position]
        holder.bind(data, position, onItemClicked)
    }

    class WawancaraViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            wawancara: ListWawancara,
            position: Int,
            onItemClicked: (wawancara: ListWawancara, pos: Int) -> Unit
        ) {
            with(itemView) {
                tv_perusahaan.text = wawancara.namaPerusahaan
                tv_lowongan.text = wawancara.judulLowongan
                val statusUndangan = wawancara.statusUndangan

                if (statusUndangan != null){
                    cl_status.visibility = View.VISIBLE
                    tv_status.text = generateStatusWawancara(statusUndangan)

                    when(statusUndangan){
                        "0" -> {
                            cl_status.visibility = View.GONE
                        }
                        "-1" -> {
                            cl_status.setBackgroundResource(R.drawable.bg_rounded_tolak)
                            tv_status.setTextColor(ContextCompat.getColor(context, R.color.colorLineDanger))
                        }
                        "1" -> {
                            cl_status.setBackgroundResource(R.drawable.bg_rounded_sukses)
                            tv_status.setTextColor(ContextCompat.getColor(context, R.color.colorLineSukses))
                        }
                        else -> {
                            cl_status.setBackgroundResource(R.drawable.bg_rounded_warning)
                            tv_status.setTextColor(ContextCompat.getColor(context, R.color.colorLineWarning))
                        }
                    }

                }else{
                    cl_status.visibility = View.INVISIBLE
                }

                val splitspasiMulai = wawancara.waktuMulai.split(" ")
                val splitwaktuMulai = splitspasiMulai[0].split("-")
                val splitjamMulai = splitspasiMulai[1].split(":")

                val splitspasiCreated = wawancara.timestamp.split(" ")
                val splitwaktuCreated = splitspasiCreated[0].split("-")

                tv_tanggal.text = splitwaktuMulai[2]
                tv_bulan.text = generateBulan(splitwaktuMulai[1])
                tv_bulan.isAllCaps = true
                tv_waktu.text = splitjamMulai[0] + ":" + splitjamMulai[1]

                tv_tanggal_post.text =
                    splitwaktuCreated[2] + " " + generateBulan(splitwaktuCreated[1])
                tv_tanggal_post.isAllCaps = false

                if (wawancara.isRead == "0"){
                    civ_badge.visibility = View.VISIBLE
                }else{
                    civ_badge.visibility = View.GONE
                }

                itemView.setOnClickListener {
                    onItemClicked(wawancara, position)
                }

            }
        }
    }

}
