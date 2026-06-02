package com.csdev.ekrutes.generalui.splash

import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
class SplashViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _token = SingleLiveEvent<String>()
    val token: SingleLiveEvent<String> get() = _token

    private var _isCompany = SingleLiveEvent<Boolean>()
    val isCompany: SingleLiveEvent<Boolean> get() = _isCompany

    fun getToken() {
        _token.postValue(repository.getToken())
    }

    fun getIsCompany() {
        _isCompany.postValue(repository.getIsCompany())
    }

}