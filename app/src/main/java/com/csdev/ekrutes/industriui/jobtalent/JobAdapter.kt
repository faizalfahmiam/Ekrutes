package com.csdev.ekrutes.industriui.jobtalent

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Lowongan
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity
import com.csdev.ekrutes.utils.CurrencyHelper
import kotlinx.android.synthetic.main.item_lowongan.view.*


class JobAdapter(
    private val lowongan: ArrayList<Lowongan>,
    private val viewModel: JobTalentViewModel
) : RecyclerView.Adapter<JobAdapter.DataViewHolder>() {

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(low: Lowongan, viewModel: JobTalentViewModel) {
            itemView.tv_bidang.text = low.judul
            itemView.tv_perusahaan.text = low.namaPerusahaan
            itemView.tv_tanggal_post.text = low.tanggal
            val list: ArrayList<String> = ArrayList()
            for (i in low.alamat!!.indices){
                low.alamat!![i].namaKota?.let { list.add(it) }
            }
            var alamat_harapan ="-"
            if(list.size>0) alamat_harapan = list!!.joinToString(",")
            itemView.tv_penempatan.text = alamat_harapan
            if(low.visibilityGaji==1){
                itemView.tv_salary.text = CurrencyHelper.RupiahFormat(low.gajiDari.toString())+" - "+ CurrencyHelper.RupiahFormat(
                    low.gajiSampai.toString()
                )
            }
            Glide.with(itemView.civ_perusahaan.context)
                .load(low.logoPerusahaan)
                .error(R.drawable.ic_img_profil_lowongan)
                .into(itemView.civ_perusahaan)
            var isbook = low.isBookmark
            if(isbook==1){
                Glide.with(itemView.iv_bookmark.context)
                    .load(R.drawable.icon_bookmark_active)
                    .into(itemView.iv_bookmark)
            }
            itemView.iv_bookmark.setOnClickListener {
                if(isbook==0){
                    viewModel?.bookJobTalent(low.idLowongan.toString())
                    Glide.with(itemView.iv_bookmark.context)
                        .load(R.drawable.icon_bookmark_active)
                        .into(itemView.iv_bookmark)
                    isbook = 1
                }
                else{
                    viewModel?.deleteBookJobTalent(low.idLowongan.toString())
                    Glide.with(itemView.iv_bookmark.context)
                        .load(R.drawable.icon_bookmark_grey)
                        .into(itemView.iv_bookmark)
                    isbook = 0
                }
            }
            itemView.setOnClickListener {
                var con = itemView.context
                val myIntent = Intent(con, DetaiLowonganActivity::class.java)
                myIntent.putExtra("id_lowongan", low.idLowongan)
                myIntent.putExtra("is_hide", false)
                con.startActivity(myIntent)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        DataViewHolder(
            LayoutInflater.from(parent.context).inflate(
                R.layout.item_lowongan, parent,
                false
            )
        )

    override fun getItemCount(): Int = lowongan.size

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) =
        holder.bind(lowongan[position], viewModel)

    fun addData(list: List<Lowongan>) {
        lowongan.clear()
        lowongan.addAll(list)
    }

}