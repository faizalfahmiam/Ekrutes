package com.talentamenjulang.ekrutes.industriui.lamarantalent

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.navigation.fragment.findNavController
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.utils.base.BaseFragment
import kotlinx.android.synthetic.main.lamaran_talent_fragment.*


/**
 * Created by Yudi Kurniyawan on 14/01/2021
 */
class LamaranTalentFragment : BaseFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.lamaran_talent_fragment, container, false)

    override fun onInit() {
        handleBackPressed()
        initToolbarClick()
    }

    private fun initToolbarClick(){
        toolbar.setNavigationOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun handleBackPressed() {
        val onBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                findNavController().popBackStack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(this, onBackPressedCallback)
    }

    override fun onResume() {
        super.onResume()
        handleBackPressed()
    }

}