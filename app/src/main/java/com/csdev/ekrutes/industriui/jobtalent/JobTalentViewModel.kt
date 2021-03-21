package com.csdev.ekrutes.industriui.jobtalent

import com.csdev.ekrutes.data.model.Job
import com.csdev.ekrutes.data.model.ListEvent
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject

class JobTalentViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _homeData = SingleLiveEvent<Job>()
    val homeData: SingleLiveEvent<Job> get() = _homeData

    private var _eventData = SingleLiveEvent<List<ListEvent>>()
    val eventData: SingleLiveEvent<List<ListEvent>> get() = _eventData

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _networkStateEvent = SingleLiveEvent<NetworkState>()
    val networkStateEvent: SingleLiveEvent<NetworkState> get() = _networkStateEvent

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var _isExpired = SingleLiveEvent<Boolean>()
    val isExpired: SingleLiveEvent<Boolean> get() = _isExpired

    fun getJobTalent(page: Int, perPage: Int) {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getJobTalent(bearer, page, perPage),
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
    fun bookJobTalent(id_lowongan:String) {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.bookJobTalent(bearer,id_lowongan),
            io = {
                if (it.status) {
                    _message.postValue(it.message)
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
    fun deleteBookJobTalent(id_bookmark:String) {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.deleteBookJobTalent(bearer,id_bookmark),
            io = {
                if (it.status) {
                    _message.postValue(it.message)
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
    fun searchJobTalent(judul:String) {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.searchJobTalent(bearer,judul),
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

    fun searchJobFilter(judul:String, gajiDari: String, gajiSampai: String, idKota: String) {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.searchJobFilter(bearer,judul, gajiDari, gajiSampai, idKota),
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

    fun getListEvent() {
        val bearer = "Bearer "+repository.getToken()
        _networkStateEvent.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getListEvent(bearer),
            io = {
                if (it.status) {
                    _eventData.postValue(it.data)
                    _networkStateEvent.postValue(NetworkState.SUCCESS)
                } else {
                    _message.postValue(it.message)
                    _networkStateEvent.postValue(NetworkState.FAILED)
                }
            },
            error = { _, code, http ->
                _networkStateEvent.postValue(NetworkState.ERROR)
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
                }
            }
        )
    }

}