package com.csdev.ekrutes.industriui.menuindustri

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.csdev.ekrutes.R
import com.csdev.ekrutes.industriui.hometalent.HomeTalentFragment
import com.csdev.ekrutes.industriui.jobtalent.JobTalentFragment
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.csdev.ekrutes.industriui.testtalent.NewTestTalentFragment
import com.csdev.ekrutes.industriui.testtalent.TestTalentFragment
import com.csdev.ekrutes.utils.base.BaseFragment
import kotlinx.android.synthetic.main.menu_industri_fragment.*

/**
 * Created by Yudi Kurniyawan on 22/12/2020
 */
class MenuIndustriFragment : BaseFragment() {

    private lateinit var adapterTalent: MenuIndustriPagerAdapter
    private lateinit var fragmentListTalent: ArrayList<Fragment>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.menu_industri_fragment, container, false)

    override fun onInit() {
        initViewPagerTalent()
        initClick()
    }

    private fun initViewPagerTalent() {
        fragmentListTalent = arrayListOf(
            JobTalentFragment(),
            HomeTalentFragment(),
            NewTestTalentFragment()
        )

        adapterTalent = MenuIndustriPagerAdapter(
            fragmentListTalent,
            childFragmentManager,
            lifecycle
        )

        vp_main_industri.adapter = adapterTalent
        vp_main_industri.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageScrollStateChanged(state: Int) {}

            override fun onPageScrolled(
                position: Int,
                positionOffset: Float,
                positionOffsetPixels: Int
            ) {}

            override fun onPageSelected(position: Int) {
                initButton(position)
            }

        })

        vp_main_industri.setCurrentItem(1, false)
        initButton(1)
    }

    private fun initClick() {
        cl_job.setOnClickListener {
            vp_main_industri.currentItem = 0
        }

        cl_home.setOnClickListener {
            vp_main_industri.currentItem = 1
        }

        cl_test.setOnClickListener {
            vp_main_industri.currentItem = 2
        }
    }

    private fun initButton(position : Int) {
        when(position){
            0 -> {
                cl_item_home.background = null
                cl_item_job.background =
                    ContextCompat.getDrawable(context as Context, R.drawable.bg_rounded_menu)
                cl_item_test.background = null
            }
            1 -> {
                cl_item_home.background =
                    ContextCompat.getDrawable(context as Context, R.drawable.bg_rounded_menu)
                cl_item_job.background = null
                cl_item_test.background = null
            }
            2 -> {
                cl_item_home.background = null
                cl_item_job.background = null
                cl_item_test.background =
                    ContextCompat.getDrawable(context as Context, R.drawable.bg_rounded_menu)
            }
        }

    }


}