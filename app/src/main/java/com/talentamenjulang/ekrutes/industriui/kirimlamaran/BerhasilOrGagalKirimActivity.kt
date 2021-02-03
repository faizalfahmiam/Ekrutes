package com.talentamenjulang.ekrutes.industriui.kirimlamaran

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.activity_berhasil_or_gagal_kirim.*

class BerhasilOrGagalKirimActivity : AppCompatActivity() {
    var status = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_berhasil_or_gagal_kirim)
        status = intent.getBooleanExtra("status", true)
        if(!status){
            Glide.with(this)
                .load(R.drawable.img_lamaran_gagal)
                .into(iv_berhasil)
            Glide.with(this)
                .load(R.drawable.icon_failed_circle)
                .into(iv_done)
            tv_txterkirim.text = "Lamaran belum terkirim"
            btn_selesai.text = "Kirim Ulang"
            tv_txdes.text = "Pastikan sambungan internet berfungsi dengan normal, atau lowongan tidak kedaluarsa."

        }
        btn_selesai.setOnClickListener {
            startActivityWithFade(this, MainIndustriActivity::class.java)
            finish()
        }
    }
}