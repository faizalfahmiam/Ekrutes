package com.csdev.ekrutes.industriui.mainindustri

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Bundle
import android.transition.AutoTransition
import android.transition.TransitionManager
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.webkit.WebView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.lifecycle.Observer
import com.bumptech.glide.Glide
import com.csdev.ekrutes.App.Companion.context
import com.csdev.ekrutes.BuildConfig
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.Adds
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel
import com.csdev.ekrutes.industriui.detailadds.DetailAddsActivity
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity
import com.csdev.ekrutes.industriui.detailpesan.DetailPesanActivity
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentActivity
import com.csdev.ekrutes.industriui.hometalent.HomeTalentFragment
import com.csdev.ekrutes.industriui.listnotifikasi.ListNotifikasiActivity
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import com.csdev.ekrutes.utils.Helper.getCurrentDate
import com.csdev.ekrutes.utils.Helper.logout
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.*
import com.google.firebase.messaging.FirebaseMessaging
import com.smarteist.autoimageslider.IndicatorView.animation.type.IndicatorAnimationType
import com.smarteist.autoimageslider.SliderAnimations
import kotlinx.android.synthetic.main.main_industri_activity.*
import kotlinx.android.synthetic.main.popup_iklan.*
import kotlinx.android.synthetic.main.side_menu_talent.*
import org.koin.androidx.viewmodel.ext.android.viewModel
import uk.co.deanwild.materialshowcaseview.MaterialShowcaseSequence


/**
 * Created by Yudi Kurniyawan on 22/12/2020
 */
class MainIndustriActivity : BaseActivity() {

    private val viewModel by viewModel<OnBoardingViewModel>()
    private var messageVersion = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_industri_activity)
    }

    override fun onInit() {

        FirebaseMessaging.getInstance().subscribeToTopic("talent")
            .addOnSuccessListener {
                logi("Sukses hit topic fcm talent")
            }

        val uri = intent.data

        // checking if the uri is null or not.

        // checking if the uri is null or not.
        if (uri != null) {
            // if the uri is not null then we are getting the
            // path segments and storing it in list.
            val parameters = uri.pathSegments

            // after that we are extracting string from that parameters.
            val toActivity = parameters[0]
            when (toActivity) {
                "lowongan" -> {
                    val id = parameters[2]
                    val intent = Intent(context, DetaiLowonganActivity::class.java)
                    intent.putExtra("id_lowongan", id.toInt())
                    intent.putExtra("is_hide", true)
                    startActivity(intent)
                }
                "content" -> {
                    val info = parameters[1]
                    when (info) {
                        "youtube" -> {
                            val valueurl = parameters[2]
                            val url = "https://www.youtube.com/watch?v=$valueurl"
                            val i = Intent(Intent.ACTION_VIEW)
                            i.data = Uri.parse(url)
                            startActivity(i)
                        }
                        "instagram" -> {
                            val valueurl = parameters[2]
                            val url = "https://www.instagram.com/p/$valueurl"
                            val i = Intent(Intent.ACTION_VIEW)
                            i.data = Uri.parse(url)
                            startActivity(i)
                        }
                        "blog" -> {
                            val valueurl = parameters[2]
                            val url = "http://blog.ekrutes.id/$valueurl"
                            val i = Intent(Intent.ACTION_VIEW)
                            i.data = Uri.parse(url)
                            startActivity(i)
                        }
                    }
                }
                else -> {
                    val info = parameters[1]
                    when (info) {
                        "pesan" -> {
                            val pesan = parameters[2]
                            val intent = Intent(this, DetailPesanActivity::class.java)
                            intent.putExtra("idPesan", pesan)
                            startActivity(intent)
                        }
                        "notif" -> {

                        }
                    }
                }
            }
            }
        initViewModel()
        handleBackPressed()
        initClick()
    }

    private fun initData(){
        val version = BuildConfig.VERSION_CODE
        viewModel.postCekVersion(version)
        viewModel.getTotalNotif()
        viewModel.getName()
        viewModel.getFoto()
    }

    fun getTotalNotif(){
        viewModel.getTotalNotif()
    }

    private fun initViewModel(){
        viewModel.name.observe(this, Observer {
            if (it != null) {
                if (it.isNotEmpty()) {
                    tv_nama.text = it
                }
            }
        })

        viewModel.foto.observe(this, Observer {
            if (it != null) {
                if (it.isNotEmpty()) {
                    Glide.with(this).load(it).into(cv_user)
                }
            }
        })

        viewModel.totalNotif.observe(this, Observer {
            if (it != null) {
                if (it.jumlahNotif > 0) {
                    civ_badge2.visibility = View.VISIBLE
                } else {
                    civ_badge2.visibility = View.GONE
                }
            }
        })

        viewModel.messageVersion.observe(this, Observer {
            if (it != null) {
                if (it.isNotEmpty()) {
                    messageVersion = it
                }
            }
        })


        viewModel.dataVersion.observe(this, Observer {
            if (it != null) {
                cekStatusVersion(it.codeUpdate)
            }
        })

        viewModel.dataAdds.observe(this, {
            if (it != null) {
                if (it.isNotEmpty()) {
                    viewModel.setDateAdds(getCurrentDate())
                    showAdds(it)
                }
            }
        })

        viewModel.dateAdds.observe(this, {
            if (it.isNullOrEmpty()) {
                viewModel.getAdds()
            } else {
                if (!it.equals(getCurrentDate())) {
                    viewModel.getAdds()
                }
            }
        })

    }

    private fun cekStatusVersion(codeUpdate: Int){
        when(codeUpdate){
            0 -> {
                val builder = AlertDialog.Builder(this)
                builder.setMessage(messageVersion)
                builder.setPositiveButton("Perbaharui") { _, _ ->
                    try {
                        startActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("market://details?id=$packageName")
                            )
                        )
                    } catch (e: ActivityNotFoundException) {
                        startActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
                            )
                        )
                    }
                }

                builder.setCancelable(false)
                builder.show()
            }

            1 -> {
                val builder = AlertDialog.Builder(this)
                builder.setMessage(messageVersion)
                builder.setPositiveButton("Perbaharui") { _, _ ->
                    try {
                        startActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("market://details?id=$packageName")
                            )
                        )
                    } catch (e: ActivityNotFoundException) {
                        startActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
                            )
                        )
                    }
                }
                builder.setNegativeButton("Abaikan") { dialog, _ ->
                    dialog.dismiss()
                    val sequence = MaterialShowcaseSequence(this, HomeTalentFragment.showcaseId)
                    if (sequence.hasFired()) {
                        viewModel.getDateAdds()
                    }
                }

                builder.setCancelable(true)
                builder.show()
            }

            else -> {
                val sequence = MaterialShowcaseSequence(this, HomeTalentFragment.showcaseId)
                if (sequence.hasFired()) {
                    viewModel.getDateAdds()
                }

            }
        }
    }

    fun initMenuTalent() {
        if (cl_menu_talent.visibility == View.VISIBLE) {
            TransitionManager.beginDelayedTransition(cl_menu_talent, AutoTransition())
            TransitionManager.beginDelayedTransition(ll_transparant, AutoTransition())
            ll_transparant.visibility = View.GONE
            cl_menu_talent.visibility = View.GONE
        } else {
            TransitionManager.beginDelayedTransition(cl_menu_talent, AutoTransition())
            TransitionManager.beginDelayedTransition(ll_transparant, AutoTransition())
            ll_transparant.visibility = View.VISIBLE
            cl_menu_talent.visibility = View.VISIBLE
        }
    }

    private fun initClick() {
        tv_versi.text = BuildConfig.VERSION_NAME

        ll_transparant.setOnClickListener {
            if (cl_menu_talent.visibility == View.VISIBLE) {
                TransitionManager.beginDelayedTransition(cl_menu_talent, AutoTransition())
                TransitionManager.beginDelayedTransition(ll_transparant, AutoTransition())
                ll_transparant.visibility = View.GONE
                cl_menu_talent.visibility = View.GONE
            }
        }

        tv_editprofile.setOnClickListener {
            startActivityWithFade(this, EditProfileTalentActivity::class.java)
        }

        cl_notifikasi.setOnClickListener {
            val intent = Intent(this, ListNotifikasiActivity::class.java)
            startActivity(intent)
        }

        cl_pointsaya.setOnClickListener {
            Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()
        }

        cl_pengaturan.setOnClickListener {
            Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()
        }

        cl_undang.setOnClickListener {
            Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()
        }

        cl_bantuan.setOnClickListener {
            val msg = "Hallo admin Ekrutes, saya butuh bantuannya/saya ada masukan dan saran..."
            val url = "https://wa.me/628113210999?text=$msg"
            val i = Intent(Intent.ACTION_VIEW)
            i.data = Uri.parse(url)
            startActivity(i)
        }

        cl_infoapp.setOnClickListener {
            //Toast.makeText(this, "Versi "+BuildConfig.VERSION_NAME, Toast.LENGTH_SHORT).show()
        }

        cl_keluar.setOnClickListener {
            logout(this, true)
        }
    }

    private fun handleBackPressed() {
        val onBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                doExitApp(this@MainIndustriActivity)
            }
        }
        onBackPressedDispatcher.addCallback(this, onBackPressedCallback)
    }

    override fun onResume() {
        super.onResume()
        initData()
    }

    private fun showAdds(data: List<Adds>) {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(true)
        dialog.setContentView(R.layout.popup_iklan)
        dialog.window?.apply {
            setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            setLayout(
                WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.WRAP_CONTENT
            )
        }

        val addsAdapter = AddsAdapter(onItemClicked = { data, _ ->
            val intent = Intent(this, DetailAddsActivity::class.java)
            intent.putExtra("adds", data)
            startActivity(intent)
        })

        addsAdapter.setData(data)
        dialog.iv_iklan.setSliderAdapter(addsAdapter)
        dialog.iv_iklan.setIndicatorAnimation(IndicatorAnimationType.WORM)
        dialog.iv_iklan.setSliderTransformAnimation(SliderAnimations.SIMPLETRANSFORMATION)
        dialog.iv_iklan.startAutoCycle()

        dialog.tv_close.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun showDialog() {
        val dialog = Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.custom_layout_privacy)
        val yesBtn = dialog.findViewById(R.id.tv_ok) as TextView
        val wv_privacy = dialog.findViewById(R.id.wv_privacy) as WebView
        val url = "ekrutes.id/how-to.html"
        initWebview(wv_privacy, url)
        yesBtn.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()

    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun initWebview(wv_privacy: WebView, url: String){
        wv_privacy.settings.loadsImagesAutomatically = true
        wv_privacy.settings.domStorageEnabled = true
        wv_privacy.settings.setSupportZoom(true)
        wv_privacy.setInitialScale(1)
        wv_privacy.settings.loadWithOverviewMode = true
        wv_privacy.settings.useWideViewPort = true
        wv_privacy.settings.builtInZoomControls = true
        wv_privacy.settings.displayZoomControls = false
        wv_privacy.scrollBarStyle = View.SCROLLBARS_INSIDE_OVERLAY
        wv_privacy.settings.javaScriptEnabled = true
        wv_privacy.settings.javaScriptCanOpenWindowsAutomatically = true
        wv_privacy.loadUrl("https://ekrutes.id/how-to.html?device=mobile")
        wv_privacy.addJavascriptInterface(
            WebviewTesActivity.JavaScriptInterface(this),
            "WebviewInterface"
        )
    }

}