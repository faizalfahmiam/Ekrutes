package com.csdev.ekrutes.industriui.listnotifikasi

import android.os.Bundle
import android.widget.Toast
import androidx.viewpager.widget.ViewPager.OnPageChangeListener
import com.csdev.ekrutes.R
import com.csdev.ekrutes.industriui.listnotifikasi.notif.NotifFragment
import com.csdev.ekrutes.industriui.listnotifikasi.pesan.PesanFragment
import com.csdev.ekrutes.utils.base.BaseActivity
import com.google.android.material.tabs.TabLayout
import kotlinx.android.synthetic.main.list_notifikasi_activity.*

/**
 * Created by Yudi Kurniyawan on 24/03/2021
 */
class ListNotifikasiActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.list_notifikasi_activity)
    }

    override fun onInit() {
        initClick()
        setupViewPager()
    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupViewPager() {
        val adapter = ListNotifikasiPager(supportFragmentManager)
        adapter.addFragment(NotifFragment())
        adapter.addFragment(PesanFragment())
        vp_notifikasi.adapter = adapter

        tl_notif.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {

            override fun onTabSelected(tab: TabLayout.Tab?) {
                // Handle tab select
                when (tab?.position) {
                    0 -> {
                        adapter.getItem(0)
                        vp_notifikasi.currentItem = 0
                    }
                    1 -> {
                        adapter.getItem(1)
                        vp_notifikasi.currentItem = 1
                    }
                }
            }

            override fun onTabReselected(tab: TabLayout.Tab?) {
                // Handle tab reselect
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {
                // Handle tab unselect
            }
        })

        tl_notif.getTabAt(0)?.select()

        vp_notifikasi.addOnPageChangeListener(object : OnPageChangeListener{
            override fun onPageScrollStateChanged(state: Int) {}

            override fun onPageScrolled(
                position: Int,
                positionOffset: Float,
                positionOffsetPixels: Int
            ) {}

            override fun onPageSelected(position: Int) {
                if (position == 0){
                    tl_notif.getTabAt(0)?.select()
                    adapter.getItem(0)
                    vp_notifikasi.currentItem = 0
                }else{
                    tl_notif.getTabAt(1)?.select()
                    adapter.getItem(1)
                    vp_notifikasi.currentItem = 1
                }
            }

        })
    }

}