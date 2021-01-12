package com.talentamenjulang.ekrutes.generalui.splash

import com.talentamenjulang.ekrutes.data.repository.EkrutesRepository
import com.talentamenjulang.ekrutes.utils.SingleLiveEvent
import com.talentamenjulang.ekrutes.utils.base.BaseViewModel

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
class SplashViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _token = SingleLiveEvent<String>()
    val token: SingleLiveEvent<String> get() = _token

    fun getToken() {
        _token.postValue(repository.getToken())
    }

}