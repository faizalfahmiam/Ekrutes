package com.csdev.ekrutes.generalui.onboarding

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.viewpager.widget.ViewPager
import com.csdev.ekrutes.App
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity
import com.csdev.ekrutes.industriui.detailpesan.DetailPesanActivity
import com.csdev.ekrutes.industriui.lupapassword.LupaPasswordActivity
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity
import com.csdev.ekrutes.industriui.registertalent.RegisterTalentActivity
import com.csdev.ekrutes.industriui.resetpas.ResetPasswordActivity
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.*
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.iid.FirebaseInstanceId
import io.reactivex.disposables.CompositeDisposable
import kotlinx.android.synthetic.main.bottom_sheet_login_education.*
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
    lateinit var bottomSheetBehaviorEducation: BottomSheetBehavior<*>
    private val compositeDisposable by lazy { CompositeDisposable() }
    private var deviceToken: String? = null

    lateinit var mGoogleSignInClient: GoogleSignInClient
    private var showpass : Boolean = false

    val Req_Code:Int=123
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.onboarding_activity)
    }

    override fun onInit() {

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()
        mGoogleSignInClient= GoogleSignIn.getClient(this, gso)
        FirebaseInstanceId.getInstance().instanceId.addOnSuccessListener { instanceIdResult ->
            deviceToken = instanceIdResult.token
        }
        ll_google_.setOnClickListener {
            signInGoogle()
        }
        ll_google.setOnClickListener {
            signInGoogle()
        }
        val uri = intent.data

        // checking if the uri is null or not.

        // checking if the uri is null or not.
        if (uri != null) {
            // if the uri is not null then we are getting the
            // path segments and storing it in list.
            val parameters = uri.pathSegments
            if(parameters.size>0 && !parameters.isNullOrEmpty()){
                // after that we are extracting string from that parameters.
                val toActivity = parameters[0]
                when (toActivity) {
                    "lowongan" -> {
                        finish()
                        val id = parameters[2]
                        val intent = Intent(this, DetaiLowonganActivity::class.java)
                        intent.putExtra("id_lowongan", id.toInt())
                        intent.putExtra("is_hide", true)
                        startActivity(intent)
                    }
                    "tes" -> {
                        finish()
                        val kode_sesi = parameters[3]
                        val intent = Intent(this, WebviewTesActivity::class.java)
                        intent.putExtra("url", uri.toString())
                        intent.putExtra("type", "kodetes")
                        startActivity(intent)
                    }
                    "content" -> {
                        finish()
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
                    "reset-password" -> {
//                        val browserIntent =
//                            Intent(Intent.ACTION_VIEW, Uri.parse( uri.toString()))
//                        startActivity(browserIntent)
//
                        Log.e("url", uri.toString());
                        val intent = Intent(this, ResetPasswordActivity::class.java)
                        intent.putExtra("url", uri.toString())
                        startActivity(intent)
                    }
                    else -> {
                        if (parameters.size>1){
                            val info = parameters[1]
                            when (info) {
                                "pesan" -> {
                                    finish()
                                    val pesan = parameters[2]
                                    val intent = Intent(this, DetailPesanActivity::class.java)
                                    intent.putExtra("idPesan", pesan)
                                    startActivity(intent)
                                }
                                "notif" -> {

                                }
                                else -> {}
                            }
                        }
                        else {
                            viewModel.getName()
                        }
                    }
                }
            }
            else {
                viewModel.getName()
            }
        }
        initViewModel()
        onBoardingSetup()
        initBottomSheet()
        initClick()
    }
    private  fun signInGoogle(){
        val signInIntent: Intent =mGoogleSignInClient.signInIntent
        startActivityForResult(signInIntent, Req_Code)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if(requestCode==Req_Code){
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                // Google Sign In was successful, authenticate with Firebase
                val account = task.getResult(ApiException::class.java)

                if (deviceToken != null) {
                    viewModel.postLoginByGoole(
                        account.displayName,
                        account.email,
                        account.idToken,
                        account.id,
                        deviceToken as String
                    )
                }else{
                    Toast.makeText(this, "Gagal masuk menggunakan google, silahkan keluar (end task aplikasi) dan masuk lagi kedalam aplikasi", Toast.LENGTH_SHORT).show()
                }

            } catch (e: ApiException) {
                // Google Sign In failed, update UI appropriately
                Log.w("teu bisa", "Google sign in failed", e)
            }
        }
    }
    private fun initViewModel() {

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })
        viewModel.name.observe(this, Observer {
            if (it.isNotEmpty()) {
                dismissProgressDialog()
                startActivityWithFade(this, MainIndustriActivity::class.java)
                finish()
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
            bottomSheetBehaviorEducation.expand(compositeDisposable)
            ll_transparant.visibility = View.VISIBLE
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
            R.drawable.img_onboarding_new,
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
        dataList.add(item3)

        return dataList
    }

    private fun onBoardingSetup() {
        val boardingItem = OnBoardingAdapter(getDataList())
        indicator.visibility = View.VISIBLE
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
                    employee.visibility = View.GONE
                    academy.visibility = View.VISIBLE
                } else {
                    academy.visibility = View.GONE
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

        bottomSheetBehaviorEducation = BottomSheetBehavior.from(cl_bottomsheet_education)
        bottomSheetBehaviorEducation.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onSlide(p0: View, p1: Float) {
            }

            @SuppressLint("SwitchIntDef")
            override fun onStateChanged(p0: View, p1: Int) {
                when (p1) {
                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        bottomSheetBehaviorEducation.hide()
                        ll_transparant.visibility = View.GONE
                    }
                }
            }

        })
        bottomSheetBehaviorEducation.hide()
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
        bottomSheetBehaviorEducation.hide()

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