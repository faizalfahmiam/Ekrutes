package com.talentamenjulang.ekrutes.industriui.profiletalent

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.navigation.fragment.findNavController
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentActivity
import com.talentamenjulang.ekrutes.utils.base.BaseFragment
import com.talentamenjulang.ekrutes.utils.ext.startActivityWithFade
import kotlinx.android.synthetic.main.profile_talent_fragment.*

/**
 * Created by Yudi Kurniyawan on 14/01/2021
 */
class ProfileTalentFragment : BaseFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.profile_talent_fragment, container, false)

    override fun onInit() {
        handleBackPressed()
        initClick()
    }

    private fun initClick(){
        iv_back.setOnClickListener {
            findNavController().popBackStack()
        }
        iv_edit.setOnClickListener {
            startActivityWithFade(requireActivity(), EditProfileTalentActivity::class.java)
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