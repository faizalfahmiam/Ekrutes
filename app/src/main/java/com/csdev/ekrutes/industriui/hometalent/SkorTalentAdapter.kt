package com.csdev.ekrutes.industriui.hometalent

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Facet
import com.csdev.ekrutes.data.model.Skor
import com.github.mikephil.charting.animation.Easing
import com.github.mikephil.charting.charts.RadarChart
import com.github.mikephil.charting.components.AxisBase
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.components.YAxis
import com.github.mikephil.charting.data.RadarData
import com.github.mikephil.charting.data.RadarDataSet
import com.github.mikephil.charting.data.RadarEntry
import com.github.mikephil.charting.formatter.IAxisValueFormatter
import com.github.mikephil.charting.interfaces.datasets.IRadarDataSet
import kotlinx.android.synthetic.main.item_skor_talent.view.*

class SkorTalentAdapter(
    private val data: ArrayList<Skor>,
    private val context:Context
) : RecyclerView.Adapter<SkorTalentAdapter.DataViewHolder>() {
    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val scores :ArrayList<Float> = ArrayList()
        private val entries: ArrayList<RadarEntry> = ArrayList()
        private val dataSets: ArrayList<IRadarDataSet> = ArrayList()
        private var con:Context ?=null
        fun bind(skor: Skor, context: Context) {
            con = context
            if(skor.facet!!.size>0){
                initRadar(itemView.mChart,skor.facet)
                initdataR(itemView.mChart,skor.facet)
            }
            itemView.tv_judul_tes.text = skor.namaKategori
            Glide.with(context)
                .load(skor.urlIcon)
                .error(R.drawable.work_aptitude_rev)
                .placeholder(R.drawable.work_aptitude_rev)
                .into(itemView.iv_icon)
            itemView.setOnClickListener {
            }
        }
        fun initdataR(mChart: RadarChart, facet: List<Facet>?){
            scores.clear()
            for (i in facet!!.indices){
                scores.add(facet[i].skor!!.toFloat())
            }
            drawChart(mChart)
        }
        fun initRadar(mChart: RadarChart, facet: List<Facet>?){
            val nama_facet: ArrayList<String> = ArrayList()
            val skor_: ArrayList<Float> = ArrayList()
            for (i in facet!!.indices){
                skor_.add( facet[i].skor!!.toFloat())
                if(!facet[i].namaFacet2.isNullOrEmpty()){
                    nama_facet.add( facet[i].namaFacet2.toString())
                }
                else{
                    nama_facet.add( facet[i].namaFacet1.toString())
                }
            }
            val maxskor = skor_.max()
            val xAxis: XAxis = mChart.xAxis
            xAxis.xOffset = 0f
            xAxis.yOffset = 0f
            xAxis.textSize = 8f
            xAxis.valueFormatter = object : IAxisValueFormatter {
                private val mFactors = nama_facet
                override fun getFormattedValue(value: Float, axis: AxisBase): String {
                    return mFactors[value.toInt() % mFactors.size]
                }

                val decimalDigits: Int
                    get() = 0
            }

            val yAxis: YAxis = mChart.yAxis
            yAxis.axisMinimum = 0f
            yAxis.axisMaximum = maxskor!!
            yAxis.textSize = 9f
            yAxis.setLabelCount(facet!!.size, false)
            yAxis.setDrawLabels(false)
            mChart.webColorInner = con!!.resources.getColor(R.color.colorTextDisabled)
            mChart.webColor = con!!.resources.getColor(R.color.colorTextDisabled)
            mChart.legend.isEnabled = false
            mChart.description.isEnabled = false
            mChart.animateXY(
                1400, 1400,
                Easing.EasingOption.EaseInOutQuad,
                Easing.EasingOption.EaseInOutQuad
            )
        }
        private fun drawChart(mChart:RadarChart) {
            entries.clear()
            for (i in scores.indices) {
                entries.add(RadarEntry(scores[i]))
            }
            val dataSet = RadarDataSet(entries, "")
            dataSet.setColor(R.color.colorPrimary,80)
            dataSet.fillAlpha = 80
            dataSet.lineWidth = 1f
            dataSet.setDrawHighlightIndicators(false)
            dataSet.isDrawHighlightCircleEnabled = false
            dataSet.setDrawFilled(true)
            dataSets.add(dataSet)
            val data = RadarData(dataSets)
            data.setDrawValues(false)
            data.setValueTextSize(8f)
            data.setValueFormatter { value, entry, dataSetIndex, viewPortHandler ->
                value.toString()
            }
            mChart!!.data = data
            mChart!!.invalidate()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        DataViewHolder(
            LayoutInflater.from(parent.context).inflate(
                R.layout.item_skor_talent, parent,
                false
            )
        )

    override fun getItemCount(): Int = data.size

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) =
        holder.bind(data[position], context)

    fun addData(list: List<Skor>) {
        data.clear()
        data.addAll(list)
    }

}