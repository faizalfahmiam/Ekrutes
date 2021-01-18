package com.talentamenjulang.ekrutes.generalui.list

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.ListData
import kotlinx.android.synthetic.main.item_list.view.*

/**
 * Created by Yudi Kurniyawan on 18/01/2021
 */
class ListAdapter(private val onItemClicked: (text: String, id: String) -> Unit) :
    RecyclerView.Adapter<ListAdapter.DataViewHolder>() {

    private var listData = ArrayList<ListData>()

    fun setData(data: List<ListData>?) {
        if (data == null) return
        listData.clear()
        listData.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DataViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_list, parent, false)
        return DataViewHolder(view)
    }

    override fun getItemCount(): Int = listData.size

    override fun onBindViewHolder(
        holder: DataViewHolder,
        position: Int
    ) {
        val data = listData[position]
        holder.bind(data, onItemClicked)
    }

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(data: ListData , onItemClicked: (text: String, id: String) -> Unit) {
            with(itemView) {

                if (data.text != null){
                    tv_nama.text = data.text
                }

                if (data.ischecked) {
                    iv_check.visibility = View.VISIBLE
                }else{
                    iv_check.visibility = View.GONE
                }

                setOnClickListener {

                    onItemClicked(data.text as String , data.id)
                }

            }
        }
    }

}