package com.csdev.ekrutes.industriui.jobtalent

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.ListEvent
import kotlinx.android.synthetic.main.item_banner_home.view.*

/**
 * Created by Yudi Kurniyawan on 21/03/2021
 */
class EventBannerAdapter(
    private val onItemClicked: (event: ListEvent, position: Int) -> Unit
) :
    RecyclerView.Adapter<EventBannerAdapter.EventBannerViewHolder>() {

    private var listEvent = ArrayList<ListEvent>()

    fun setData(data: List<ListEvent>?) {
        if (data == null) return
        listEvent.clear()
        listEvent.addAll(data)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): EventBannerViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_banner_home, parent, false)
        return EventBannerViewHolder(view)
    }

    override fun getItemCount(): Int = listEvent.size

    override fun onBindViewHolder(
        holder: EventBannerViewHolder,
        position: Int
    ) {
        val data = listEvent[position]
        holder.bind(data, position, onItemClicked)
    }

    class EventBannerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        @SuppressLint("SetTextI18n")
        fun bind(
            event: ListEvent,
            position: Int,
            onItemClicked: (event: ListEvent, pos: Int) -> Unit
        ) {
            with(itemView) {

                Glide.with(this)
                    .load(event.gambarHeader)
                    .placeholder(R.color.colorPrimary)
                    .into(iv_banner)

                cv_banner.setOnClickListener {
                    onItemClicked(event, position)
                }
            }
        }
    }

}