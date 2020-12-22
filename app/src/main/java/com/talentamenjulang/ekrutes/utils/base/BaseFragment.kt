package com.talentamenjulang.ekrutes.utils.base

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.talentamenjulang.ekrutes.utils.base.BaseActivity

/**
 * Created by Yudi Kurniyawan on 27/09/2020
 */
abstract class BaseFragment: Fragment() {

    private fun getBaseActivity() = activity as BaseActivity

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        onInit()
    }

    /*fun onUnexpectedError() {
        getBaseActivity().onUnexpectedError()
    }*/

    abstract fun onInit()
}
