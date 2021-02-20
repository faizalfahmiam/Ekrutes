package com.csdev.ekrutes.generalui.onboarding

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.viewpager.widget.ViewPager
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.lupapassword.LupaPasswordActivity
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.csdev.ekrutes.industriui.registertalent.RegisterTalentActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.*
import com.google.firebase.iid.FirebaseInstanceId
import io.reactivex.disposables.CompositeDisposable
import kotlinx.android.synthetic.main.bottom_sheet_login_talent.*
import kotlinx.android.synthetic.main.onboarding_activity.*
import org.koin.androidx.viewmodel.ext.android.viewModel
import java.util.*

/**
 * Created by Yudi Kurniyawan on 22/12/2020
 */
class OnBoardingActivity : BaseActivity() {

    private val viewModel by viewModel<OnBoardingViewModel>()
    lateinit var bottomSheetBehavior: BottomSheetBehavior<*>
    private val compositeDisposable by lazy { CompositeDisposable() }
    private var deviceToken: String? = null

    private var showpass : Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.onboarding_activity)
    }

    override fun onInit() {

        FirebaseInstanceId.getInstance().instanceId.addOnSuccessListener { instanceIdResult ->
            deviceToken = instanceIdResult.token
        }

        initViewModel()
        onBoardingSetup()
        initBottomSheet()
        initClick()
    }

    private fun initViewModel() {

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(this, getString(R.string.str_menuunggu))
                }
                NetworkState.SUCCESS -> {
                    dismissProgressDialog()
                    startActivityWithFade(this, MainIndustriActivity::class.java)
                    finish()
                }
                NetworkState.FAILED -> {
                    dismissProgressDialog()
                    et_password.setText("")
                }
                NetworkState.ERROR -> {
                    dismissProgressDialog()
                    et_password.setText("")
                }
                else -> {

                }
            }
        })

    }

    @SuppressLint("ClickableViewAccessibility")
    private fun initClick() {
        btn_login_talent.setOnClickListener {
            bottomSheetBehavior.expand(compositeDisposable)
            ll_transparant.visibility = View.VISIBLE
        }
        btn_login_employee.setOnClickListener {
            bottomSheetBehavior.expand(compositeDisposable)
        }
        btn_login.setOnClickListener {
            bottomSheetBehavior.expand(compositeDisposable)
        }
        btn_buatakun_talent.setOnClickListener {
            val intent = Intent(this, RegisterTalentActivity::class.java)
            startActivity(intent)
        }
        btn_masuk.setOnClickListener {
            postLoginTalent()
        }

        ll_transparant.setOnClickListener {
            cekState()
        }

        tv_lupapass.setOnClickListener {
            bottomSheetBehavior.hide()
            ll_transparant.visibility = View.GONE
            val intent = Intent(this, LupaPasswordActivity::class.java)
            startActivity(intent)
        }

        et_password.setOnTouchListener { _, motionEvent ->
            val drawableRight = 2
            if(motionEvent.action == MotionEvent.ACTION_UP) {
                if((motionEvent.rawX +et_password.paddingRight) >= (et_password.right - et_password.compoundDrawables[drawableRight].bounds.width())) {
                    if (showpass){
                        showpass = false
                        et_password.transformationMethod = PasswordTransformationMethod()
                    }else{
                        showpass = true
                        et_password.transformationMethod = null
                    }
                    return@setOnTouchListener true
                }
            }

            return@setOnTouchListener false
        }

}

    private fun getDataList(): ArrayList<OnboardingModel> {
        val dataList = ArrayList<OnboardingModel>()
        val item1 = OnboardingModel(
            R.drawable.img_onboard_talent,
            "Ekrutes For Talent",
            "Portal lowongan pekerjaan yang menghubungkan para kandidat dengan perusahaan sesuai bakat, minat, dan kebutuhan."
        )
        val item2 = OnboardingModel(
            R.drawable.img_onboard_company,
            "Ekrutes For Company",
            "Memudahkan perusahaan membentuk tim impian dengan menyesuaikan potensi para karyawan sesuai fungsi dan jabatan."
        )
        val item3 = OnboardingModel(
            R.drawable.img_onboard_education,
            "Ekrutes For Academy",
            "Menilai bakat dan minat siswa agar dapat memaksimalkan potensinya, serta melakukan penyesuaian gaya mengajar para guru."
        )

        dataList.add(item1)
        //dataList.add(item2)
        //ataList.add(item3)

        return dataList
    }

    private fun onBoardingSetup() {
        val boardingItem = OnBoardingAdapter(getDataList())
        indicator.visibility = View.GONE
        boardingPager.adapter = boardingItem
        indicator.setViewPager(boardingPager)
        boardingPager.addOnPageChangeListener(object : ViewPager.OnPageChangeListener {

            override fun onPageScrollStateChanged(state: Int) {
            }

            override fun onPageScrolled(
                position: Int,
                positionOffset: Float,
                positionOffsetPixels: Int
            ) {

            }

            override fun onPageSelected(position: Int) {
                if (position == 0) {
                    academy.visibility = View.GONE
                    company.visibility = View.VISIBLE
                    employee.visibility = View.GONE
                } else if (position == 1) {
                    company.visibility = View.GONE
                    employee.visibility = View.VISIBLE
                    academy.visibility = View.GONE
                } else {
                    academy.visibility = View.VISIBLE
                    company.visibility = View.GONE
                    employee.visibility = View.GONE
                }
            }

        })
    }

    private fun initBottomSheet() {
        bottomSheetBehavior = BottomSheetBehavior.from(cl_bottomsheet)
        bottomSheetBehavior.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onSlide(p0: View, p1: Float) {
            }

            @SuppressLint("SwitchIntDef")
            override fun onStateChanged(p0: View, p1: Int) {
                when (p1) {
                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        bottomSheetBehavior.hide()
                        ll_transparant.visibility = View.GONE
                    }
                }
            }

        })
        bottomSheetBehavior.hide()
    }

    private fun postLoginTalent() {
        val email = et_email.text.toString()
        val password = et_password.text.toString()

        if (email.isEmpty()) {
            Toast.makeText(this, "Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Password tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (deviceToken != null) {
            viewModel.postLoginTalent(email, password, deviceToken as String)
        }else{
            Toast.makeText(this, "Login gagal silahkan keluar dan masuk lagi kedalam aplikasi", Toast.LENGTH_SHORT).show()
        }

    }

    private fun cekState() {
        bottomSheetBehavior.hide()
        ll_transparant.visibility = View.GONE
    }

    override fun onBackPressed() {
        if (ll_transparant.visibility == View.VISIBLE) {
            cekState()
            return
        }
        super.onBackPressed()
    }

}