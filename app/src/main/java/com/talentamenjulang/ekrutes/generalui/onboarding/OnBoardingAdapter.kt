package com.talentamenjulang.ekrutes.generalui.onboarding

/**
 * Created by Yudi Kurniyawan on 22/12/2020
 */

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.viewpager.widget.PagerAdapter
import com.squareup.picasso.Picasso
import com.talentamenjulang.ekrutes.R
import kotlinx.android.synthetic.main.item_onboarding.view.*

class OnBoardingAdapter(private val pagerList: List<OnboardingModel>): PagerAdapter() {

    override fun isViewFromObject(view: View, `object`: Any): Boolean {
        return view == `object`
    }

    override fun getCount(): Int {
        return pagerList.size
    }

    override fun destroyItem(container: ViewGroup, position: Int, `object`: Any) {
        container.removeView(`object` as View)
    }

    override fun instantiateItem(container: ViewGroup, position: Int): Any {
        val view = LayoutInflater.from(container.context).inflate(R.layout.item_onboarding, container, false)
        val boardingItem = pagerList[position]
        view.apply {
            tv_judulonboarding.text = boardingItem.textTitle
            tv_desconboarding.text = boardingItem.textDes
            Picasso.get()
                .load(boardingItem.imgSource)
                .into(iv_imgonboarding)
        }
        container.addView(view, 0)
        return view
    }
}