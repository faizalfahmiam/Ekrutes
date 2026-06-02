package com.csdev.ekrutes.industriui.detailevent

import com.csdev.ekrutes.data.model.DetailEvent
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 21/03/2021
 */
class DetailEventViewModel (private val repository: EkrutesRepository) : BaseViewModel(){

    private var _dataDetailEvent = SingleLiveEvent<DetailEvent>()
    val dataDetailEvent: SingleLiveEvent<DetailEvent> get() = _dataDetailEvent

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var token = "Bearer "+repository.getToken()


    fun getDetailEvent(idEvent: String){
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getDetailEvent(token,idEvent),
            io = {
                if (it.status) {
                    _dataDetailEvent.postValue(it.data)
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