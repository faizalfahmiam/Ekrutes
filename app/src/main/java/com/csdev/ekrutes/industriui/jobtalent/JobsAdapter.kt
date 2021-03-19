package com.csdev.ekrutes.industriui.jobtalent

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Lowongan
import com.csdev.ekrutes.utils.CurrencyHelper
import kotlinx.android.synthetic.main.item_lowongan.view.*


/**
 * Created By Yudi kurniyawan on 3/19/21.
 */
class JobsAdapter(
    private val onItemClicked: (lowongan: Lowongan, position: Int) -> Unit,
    private val onFavoriteClicked: (lowongan: Lowongan, bookmark: Boolean) -> Unit
) :
    RecyclerView.Adapter<JobsAdapter.JobsViewHolder>() {

    private var listLowongan = ArrayList<Lowongan>()

    fun setData(lowongan: List<Lowongan>?) {
        if (lowongan == null) return
        listLowongan.clear()
        listLowongan.addAll(lowongan)
    }

    fun insertNewData(lowongan: List<Lowongan>?) {
        if (lowongan == null) return
        listLowongan.addAll(lowongan)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): JobsViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_lowongan, parent, false)
        return JobsViewHolder(view)
    }

    override fun getItemCount(): Int = listLowongan.size

    override fun onBindViewHolder(
        holder: JobsViewHolder,
        position: Int
    ) {
        val data = listLowongan[position]
        holder.bind(data, position, onItemClicked, onFavoriteClicked)
    }

    class JobsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            lowongan: Lowongan,
            position: Int,
            onItemClicked: (lowongan: Lowongan, pos: Int) -> Unit,
            onFavoriteClicked: (lowongan: Lowongan, bookmark: Boolean) -> Unit
        ) {
            with(itemView) {

                Glide.with(context)
                    .load(lowongan.logoPerusahaan)
                    .error(R.drawable.ic_img_profil_lowongan)
                    .into(civ_perusahaan)

                tv_bidang.text = lowongan.judul
                tv_perusahaan.text = lowongan.namaPerusahaan
                tv_tanggal_post.text = lowongan.tanggal

                val listAlamat: ArrayList<String> = ArrayList()
                if (lowongan.alamat != null){
                    for (i in lowongan.alamat!!.indices){
                        lowongan.alamat!![i].namaKota?.let { listAlamat.add(it) }
                    }
                    var alamat = "-"

                    if(listAlamat.size > 0 ){
                        alamat = listAlamat.joinToString(",")
                    }

                    tv_penempatan.text = alamat

                }

                if(lowongan.visibilityGaji == 1){
                    if (lowongan.gajiDari != null && lowongan.gajiSampai != null){
                        tv_salary.text = CurrencyHelper.RupiahFormat(lowongan.gajiDari.toString())+" - "+ CurrencyHelper.RupiahFormat(
                            lowongan.gajiSampai.toString()
                        )
                        tv_salary.visibility = View.VISIBLE
                    }else{
                        tv_salary.visibility = View.INVISIBLE
                    }
                }else{
                    tv_salary.visibility = View.INVISIBLE
                }

                if(lowongan.isBookmark == 1){
                    Glide.with(context)
                        .load(R.drawable.icon_bookmark_active)
                        .into(iv_bookmark)
                }else{
                    Glide.with(context)
                        .load(R.drawable.icon_bookmark_grey)
                        .into(iv_bookmark)
                }

                iv_bookmark.setOnClickListener {
                    if (lowongan.isBookmark == 1){

                        lowongan.isBookmark = 0
                        Glide.with(context)
                            .load(R.drawable.icon_bookmark_grey)
                            .into(iv_bookmark)
                        onFavoriteClicked(lowongan, false)

                    }else{

                        lowongan.isBookmark = 1
                        Glide.with(context)
                            .load(R.drawable.icon_bookmark_active)
                            .into(iv_bookmark)
                        onFavoriteClicked(lowongan, true)

                    }
                }

                cl_lowongan.setOnClickListener {
                    onItemClicked(lowongan, position)
                }

            }
        }
    }

}