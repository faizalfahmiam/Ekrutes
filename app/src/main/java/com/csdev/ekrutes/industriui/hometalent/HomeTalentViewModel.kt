package com.csdev.ekrutes.industriui.hometalent

import com.csdev.ekrutes.data.model.Home
import com.csdev.ekrutes.data.model.TotalNotif
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject

class HomeTalentViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _homeData = SingleLiveEvent<Home>()
    val homeData: SingleLiveEvent<Home> get() = _homeData

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var _isExpired = SingleLiveEvent<Boolean>()
    val isExpired: SingleLiveEvent<Boolean> get() = _isExpired

    private var _totalNotif = SingleLiveEvent<TotalNotif>()
    val totalNotif: SingleLiveEvent<TotalNotif> get() = _totalNotif

    fun getHomeTalent() {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getHomeTalent(bearer),
            io = {
                if (it.status) {
                    _homeData.postValue(it.data)
                    _networkStateIndustri.postValue(NetworkState.SUCCESS)
                } else {
                    _message.postValue(it.message)
                    _networkStateIndustri.postValue(NetworkState.FAILED)
                }
            },
            error = { _, code, http ->
                _networkStateIndustri.postValue(NetworkState.ERROR)
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
                }
                if (code == 401) {
                    /*val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)*/
                    _isExpired.postValue(true)
                }
            }
        )
    }

    fun getTotalNotif() {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getTotalNotif(bearer),
            io = {
                if (it.status) {
                    _totalNotif.postValue(it.data)
                    _networkStateIndustri.postValue(NetworkState.SUCCESS)
                } else {
                    _message.postValue(it.message)
                    _networkStateIndustri.postValue(NetworkState.FAILED)
                }
            },
            error = { _, code, http ->
                _networkStateIndustri.postValue(NetworkState.ERROR)
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
                }
            }
        )
    }

}