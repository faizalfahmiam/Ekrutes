package com.csdev.ekrutes.industriui.testtalent.adapter

import android.annotation.SuppressLint
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Skor
import com.csdev.ekrutes.industriui.detailskor.DetailSkorActivity
import kotlinx.android.synthetic.main.item_skor.view.*

/**
 * Created by Yudi Kurniyawan on 08/03/2021
 */
class SkorAdapter() : RecyclerView.Adapter<SkorAdapter.SkorViewHolder>() {

    private var listData = ArrayList<Skor>()
    private var facetAdapter : FacetAdapter = FacetAdapter()

    fun setData(data: List<Skor>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SkorViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_skor, parent, false)
        return SkorViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: SkorViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, facetAdapter, position)
    }

    class SkorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(data: Skor,
                 facetAdapter: FacetAdapter,
                 position: Int) {
            with(itemView) {

                Glide.with(this)
                    .load(data.urlIcon)
                    .error(R.drawable.work_aptitude_rev)
                    .placeholder(R.drawable.work_aptitude_rev)
                    .into(civ_skor)
                tv_skor.text = data.namaKategori

                if (data.facet.isNotEmpty()) {
                    facetAdapter.setData(data.facet)
                    rv_skor.apply {
                        layoutManager = LinearLayoutManager(context)
                        setHasFixedSize(true)
                        adapter = facetAdapter
                    }
                    rv_skor.visibility = View.VISIBLE
                    cl_nodata.visibility = View.GONE
                    cl_kategori.visibility = View.GONE
                }else{
                    val skor = data.skor?.toInt()

                    if (skor == 0){
                        cl_kategori.visibility = View.GONE
                        cl_nodata.visibility = View.VISIBLE
                        rv_skor.visibility = View.GONE
                    }else{

                        if (data.hasil != null){
                            tv_kategori.text = "Hasil : ${data.hasil}"
                        }else{
                            tv_kategori.text = "Hasil"
                        }

                        tv_score_kategori.text = skor.toString() + " / 100"

                        pb_kategori.max = 100
                        pb_kategori.progress = skor ?: 0

                        cl_kategori.visibility = View.VISIBLE
                        cl_nodata.visibility = View.GONE
                        rv_skor.visibility = View.GONE

                        cl_kategori.setOnClickListener {
                            val intent = Intent(context, DetailSkorActivity::class.java)
                            intent.putExtra("skor", data)
                            context.startActivity(intent)
                        }
                    }
                }


            }
        }
    }

}