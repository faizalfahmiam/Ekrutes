package com.csdev.ekrutes.industriui.historytes

import com.csdev.ekrutes.data.model.HistoryTes
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject


/**
 * Created By Yudi kurniyawan on 06/02/21.
 */
class HistoryTesViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _listHistory = SingleLiveEvent<List<HistoryTes>>()
    val listHistory: SingleLiveEvent<List<HistoryTes>> get() = _listHistory

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var token = "Bearer " + repository.getToken()

    fun getHistoryTes() {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getHistoryTest(token),
            io = {
                if (it.status) {
                    _networkStateIndustri.postValue(NetworkState.SUCCESS)
                    if (it.data?.result?.isNotEmpty() as Boolean) {
                        _listHistory.postValue(it.data.result)
                    } else {
                        _networkStateIndustri.postValue(NetworkState.FAILED)
                    }
                } else {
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