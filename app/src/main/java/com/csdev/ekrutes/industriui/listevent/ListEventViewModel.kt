package com.csdev.ekrutes.industriui.listevent

import com.csdev.ekrutes.data.model.ListEvent
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 22/03/2021
 */
class ListEventViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _listEvent = SingleLiveEvent<List<ListEvent>>()
    val listEvent: SingleLiveEvent<List<ListEvent>> get() = _listEvent

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var token = "Bearer " + repository.getToken()


    fun getListEvent() {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getListEvent(token),
            io = {
                if (it.status) {
                    _listEvent.postValue(it.data)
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