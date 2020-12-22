package com.talentamenjulang.ekrutes.utils.base

import android.os.Bundle
import android.view.View
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.talentamenjulang.ekrutes.utils.base.BaseActivity

/**
 * Created by Yudi Kurniyawan on 03/11/2020
 */
abstract class BaseSheetDialogFragment: BottomSheetDialogFragment() {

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
