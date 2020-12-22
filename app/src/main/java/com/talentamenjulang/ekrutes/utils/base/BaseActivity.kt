package com.talentamenjulang.ekrutes.utils.base

import android.content.Context
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import androidx.appcompat.app.AppCompatActivity

/**
 * Created by Yudi Kurniyawan on 27/09/2020
 */
abstract class BaseActivity : AppCompatActivity() {

    /*fun onUnexpectedError() {
        toast("Error")
    }*/

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return super.onSupportNavigateUp()
    }

    override fun setContentView(layoutResID: Int) {
        super.setContentView(layoutResID)
        onInit()
    }

    protected abstract fun onInit()

    fun hideSoftKeyboard() {
        this.window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN)
        val view = this.currentFocus
        if (view != null) {
            val imm = this.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }
}
