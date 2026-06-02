package com.csdev.ekrutes.industriui.hometalent

import com.csdev.ekrutes.data.model.Artikel
import com.csdev.ekrutes.data.model.DataArtikel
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

    private var _dataArtikel = SingleLiveEvent<DataArtikel>()
    val dataArtikel: SingleLiveEvent<DataArtikel> get() = _dataArtikel

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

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
            }
        )
    }

    fun getArtikel(perPage: Int, page: Int) {
        val bearer = "Bearer "+repository.getToken()
        compositeDisposable.route(repository.getListArtikel(bearer, perPage, page),
            io = {
                if (it.status) {
                    _dataArtikel.postValue(it.data)
                } else {
                    _message.postValue(it.message)
                }
            },
            error = { _, code, http ->
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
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