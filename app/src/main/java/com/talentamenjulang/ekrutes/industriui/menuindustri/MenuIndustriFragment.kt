package com.talentamenjulang.ekrutes.industriui.menuindustri

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.industriui.hometalent.HomeTalentFragment
import com.talentamenjulang.ekrutes.industriui.jobtalent.JobTalentFragment
import com.talentamenjulang.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.talentamenjulang.ekrutes.industriui.testtalent.TestTalentFragment
import com.talentamenjulang.ekrutes.utils.base.BaseFragment
import kotlinx.android.synthetic.main.menu_industri_fragment.*

/**
 * Created by Yudi Kurniyawan on 22/12/2020
 */
class MenuIndustriFragment : BaseFragment() {

    private lateinit var adapterTalent: MenuIndustriPagerAdapter
    private lateinit var fragmentListTalent: ArrayList<Fragment>
    private var pos = 1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.menu_industri_fragment, container, false)

    override fun onInit() {

        when(pos){
            0 -> (activity as MainIndustriActivity).refreshJobTalent()
            1 -> (activity as MainIndustriActivity).refreshHomeTalent()
            2 -> (activity as MainIndustriActivity).refreshTestTalent()
        }

        initViewPagerTalent()
        initClick()
    }

    private fun initViewPagerTalent() {
        fragmentListTalent = arrayListOf(
            JobTalentFragment(),
            HomeTalentFragment(),
            TestTalentFragment()
        )

        adapterTalent = MenuIndustriPagerAdapter(
            fragmentListTalent,
            requireActivity().supportFragmentManager,
            lifecycle
        )

        vp_main_industri.adapter = adapterTalent
        vp_main_industri.isUserInputEnabled = false
        vp_main_industri.setCurrentItem(1, false)

    }

    private fun initClick() {
        cl_job.setOnClickListener {
            pos = 0
            (activity as MainIndustriActivity).refreshJobTalent()
            vp_main_industri.setCurrentItem(0, false)
            initButton(btnJob = true, btnHome = false, btnTest = false)
        }

        cl_home.setOnClickListener {
            pos = 1
            (activity as MainIndustriActivity).refreshHomeTalent()
            vp_main_industri.setCurrentItem(1, false)
            initButton(btnJob = false, btnHome = true, btnTest = false)
        }

        cl_test.setOnClickListener {
            pos = 2
            (activity as MainIndustriActivity).refreshTestTalent()
            vp_main_industri.setCurrentItem(2, false)
            initButton(btnJob = false, btnHome = false, btnTest = true)
        }
    }

    private fun initButton(btnJob: Boolean, btnHome: Boolean, btnTest: Boolean) {
        when {
            btnHome -> {
                cl_item_home.background =
                    ContextCompat.getDrawable(context as Context, R.drawable.bg_rounded_menu)
                cl_item_job.background = null
                cl_item_test.background = null
            }
            btnJob -> {
                cl_item_home.background = null
                cl_item_job.background =
                    ContextCompat.getDrawable(context as Context, R.drawable.bg_rounded_menu)
                cl_item_test.background = null
            }
            btnTest -> {
                cl_item_home.background = null
                cl_item_job.background = null
                cl_item_test.background =
                    ContextCompat.getDrawable(context as Context, R.drawable.bg_rounded_menu)
            }
        }

    }


}