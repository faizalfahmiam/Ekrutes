package com.csdev.ekrutes.industriui.detailadds

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.core.text.HtmlCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Adds
import com.csdev.ekrutes.utils.base.BaseActivity
import kotlinx.android.synthetic.main.detail_adds_activity.*
import kotlinx.android.synthetic.main.item_adds.view.*


/**
 * Created By Yudi kurniyawan on 8/20/21.
 */
class DetailAddsActivity : BaseActivity() {

    private var adds: Adds? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detail_adds_activity)
    }

    override fun onInit() {
        initClick()
        initIntent()
    }

    private fun initClick(){
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun initIntent(){
        adds = intent.getParcelableExtra("adds")
        if (adds != null){
            Glide.with(this)
                .load(adds?.gambar)
                .placeholder(R.color.colorPrimary)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(iv_header_adds)

            tv_deskripsi_adds.text = adds?.deskripsi?.let { HtmlCompat.fromHtml(
                it,
                HtmlCompat.FROM_HTML_MODE_LEGACY
            ) }
            tv_url_link.text = "Klik :"+adds?.url
            tv_url_link.setOnClickListener {
                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(adds?.url))
                startActivity(browserIntent)
            }
        }
    }

}