package com.talentamenjulang.ekrutes.industriui.lamarantalent

import android.annotation.SuppressLint
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.ListLamaran
import com.talentamenjulang.ekrutes.industriui.detaillowongan.DetaiLowonganActivity
import com.talentamenjulang.ekrutes.utils.Helper.generateStatusLamaran
import kotlinx.android.synthetic.main.item_lamaran.view.*


/**
 * Created by Yudi Kurniyawan on 22/01/2021
 */
class LamaranAdapter(
    private val onItemClicked: (lamaran: ListLamaran, position: Int) -> Unit
) :
    RecyclerView.Adapter<LamaranAdapter.LamaranViewHolder>() {

    private var listLamaran = ArrayList<ListLamaran>()

    fun setData(lamaran: List<ListLamaran>?) {
        if (lamaran == null) return
        listLamaran.clear()
        listLamaran.addAll(lamaran)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LamaranViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_lamaran, parent, false)
        return LamaranViewHolder(view)
    }

    override fun getItemCount(): Int = listLamaran.size

    override fun onBindViewHolder(
        holder: LamaranViewHolder,
        position: Int
    ) {
        val data = listLamaran[position]
        holder.bind(data, position, onItemClicked)
    }

    class LamaranViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n", "UseCompatLoadingForDrawables")
        fun bind(
            lamaran: ListLamaran,
            position: Int,
            onItemClicked: (lamaran: ListLamaran, pos: Int) -> Unit
        ) {
            with(itemView) {

                val splitTanggal = lamaran.tglApply.split(" ")

                tv_bidang.text = lamaran.judulLowongan
                tv_perusahaan.text = lamaran.namaPerusahaan
                tv_status_lamaran.text = generateStatusLamaran(lamaran.statusLamaran)
                tv_jumlah_pelamar.text = "${lamaran.applied} Kandidat"
                tv_tanggal_post.text = splitTanggal[0]+" "+splitTanggal[1]

                if (lamaran.statusLamaran == "1"){
                    btn_batalkan_lamaran.visibility = View.VISIBLE
                }else{
                    btn_batalkan_lamaran.visibility = View.GONE
                }

                when(lamaran.statusLamaran){
                    "-1" -> {
                        val img = AppCompatResources.getDrawable(context, R.drawable.icon_lamaran_ditolak)
                        tv_status_lamaran.setCompoundDrawablesWithIntrinsicBounds(
                            img,
                            null,
                            null,
                            null
                        )
                    }
                    "0" -> {
                        val img = AppCompatResources.getDrawable(context, R.drawable.icon_lamaran_dibatalkan)
                        tv_status_lamaran.setCompoundDrawablesWithIntrinsicBounds(
                            img,
                            null,
                            null,
                            null
                        )
                    }
                    "1" -> {
                        val img = AppCompatResources.getDrawable(context, R.drawable.icon_lamaran_terkirim)
                        tv_status_lamaran.setCompoundDrawablesWithIntrinsicBounds(
                            img,
                            null,
                            null,
                            null
                        )
                    }
                    "2" -> {
                        val img = AppCompatResources.getDrawable(context, R.drawable.icon_lamaran_ditandai)
                        tv_status_lamaran.setCompoundDrawablesWithIntrinsicBounds(
                            img,
                            null,
                            null,
                            null
                        )
                    }
                    "3" -> {
                        val img = AppCompatResources.getDrawable(context, R.drawable.icon_diundang_wawancara)
                        tv_status_lamaran.setCompoundDrawablesWithIntrinsicBounds(
                            img,
                            null,
                            null,
                            null
                        )
                    }
                    "4" -> {
                        val img = AppCompatResources.getDrawable(context, R.drawable.icon_undangan_test)
                        tv_status_lamaran.setCompoundDrawablesWithIntrinsicBounds(
                            img,
                            null,
                            null,
                            null
                        )
                    }
                    else -> {
                        val img = AppCompatResources.getDrawable(context, R.drawable.icon_direkrut)
                        tv_status_lamaran.setCompoundDrawablesWithIntrinsicBounds(
                            img,
                            null,
                            null,
                            null
                        )
                    }
                }

                setOnClickListener {
                    val intent = Intent(context, DetaiLowonganActivity::class.java)
                    intent.putExtra("id_lowongan", lamaran.idLowongan.toInt())
                    intent.putExtra("is_hide", true)
                    context.startActivity(intent)
                }
                
                btn_batalkan_lamaran.setOnClickListener {
                    onItemClicked(lamaran, position)
                }

            }
        }
    }

}
