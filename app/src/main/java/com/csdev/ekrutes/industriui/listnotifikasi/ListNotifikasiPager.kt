package com.csdev.ekrutes.industriui.listnotifikasi

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter
import java.util.*


/**
 * Created By Yudi kurniyawan on 5/31/21.
 */
class ListNotifikasiPager(manager: FragmentManager) : FragmentPagerAdapter(manager) {
    private val mFragmentList: MutableList<Fragment> = ArrayList()

    override fun getItem(position: Int): Fragment {
        return mFragmentList[position]
    }

    override fun getCount(): Int {
        return mFragmentList.size
    }

    fun addFragment(fragment: Fragment) {
        mFragmentList.add(fragment)
    }
}