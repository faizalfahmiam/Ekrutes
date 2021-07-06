package com.csdev.ekrutes.industriui.detaillowongan

import com.csdev.ekrutes.data.model.Loker
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject

class DetailLowonganViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _homeData = SingleLiveEvent<Loker>()
    val dataDetail: SingleLiveEvent<Loker> get() = _homeData

    private var _isUpdate = SingleLiveEvent<Boolean>()
    val isUpdate: SingleLiveEvent<Boolean> get() = _isUpdate

    private var _isdelBook = SingleLiveEvent<Boolean>()
    val isdelBook: SingleLiveEvent<Boolean> get() = _isdelBook


    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    fun getDetailLowongan(id_lowongan:Int) {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getDetailLowongan(bearer,id_lowongan),
            io = {
                if (it.status) {
                    _homeData.postValue(it?.data)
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
    fun bookJobTalent(id_lowongan:String) {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.bookJobTalent(bearer,id_lowongan),
            io = {
                if (it.status) {
                    _isUpdate.postValue(true)
                    _message.postValue(it?.message)
                    _networkStateIndustri.postValue(NetworkState.SUCCESS)
                } else {
                    _isUpdate.postValue(false)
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
    fun deletebookJobTalent(id_lowongan:String) {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.deleteBookJobTalent(bearer,id_lowongan),
            io = {
                if (it.status) {
                    _isdelBook.postValue(true)
                    _message.postValue(it?.message)
                    _networkStateIndustri.postValue(NetworkState.SUCCESS)
                } else {
                    _isUpdate.postValue(false)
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
    fun postBatalkanLamaran(idApply: String) {
        val token = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postBatalkanLamaran(token, idApply),
            io = {
                if (it.status) {
                    _isUpdate.postValue(true)
                    _message.postValue(it.message)
                    networkStateIndustri.postValue(NetworkState.SUCCESS)
                } else {
                    _message.postValue(it.message)
                    networkStateIndustri.postValue(NetworkState.FAILED)
                }
            },
            error = { _, code, http ->
                networkStateIndustri.postValue(NetworkState.ERROR)
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
                }
            }
        )
    }
}