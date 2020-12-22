package com.talentamenjulang.ekrutes.generalui.splash

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.generalui.onboarding.OnboardingActivity
import com.talentamenjulang.ekrutes.utils.base.BaseActivity

class SplashActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.splash_activity)
    }

    override fun onInit() {
        Handler().postDelayed({
            val intent = Intent(this, OnboardingActivity::class.java)
            startActivity(intent)
            finish()
        }, 1500)
    }

}