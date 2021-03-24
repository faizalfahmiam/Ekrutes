package com.csdev.ekrutes.industriui.testtalent

import com.csdev.ekrutes.data.model.HistoryTes
import com.csdev.ekrutes.data.model.TesTerbuka
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 07/02/2021
 */
class TestTalentViewModel (private val repository: EkrutesRepository) : BaseViewModel() {

    private var _networkStateTes = SingleLiveEvent<NetworkState>()
    val networkStateTes: SingleLiveEvent<NetworkState> get() = _networkStateTes

    private var _networkStateHistory = SingleLiveEvent<NetworkState>()
    val networkStateHistory: SingleLiveEvent<NetworkState> get() = _networkStateHistory

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var _tesTerbuka = SingleLiveEvent<TesTerbuka>()
    val tesTerbuka: SingleLiveEvent<TesTerbuka> get() = _tesTerbuka

    private var _listHistory = SingleLiveEvent<List<HistoryTes>>()
    val listHistory: SingleLiveEvent<List<HistoryTes>> get() = _listHistory

    private val token = "Bearer " + repository.getToken()

    fun postTesTerbuka(kodeSesi: String) {
        _networkStateTes.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postSesiTerbuka(token, kodeSesi),
            io = {
                if (it.status) {
                    _networkStateTes.postValue(NetworkState.SUCCESS)
                    _tesTerbuka.postValue(it.data)
                } else {
                    _message.postValue(it.message)
                    _networkStateTes.postValue(NetworkState.FAILED)
                }
            },
            error = { _, code, http ->
                _networkStateTes.postValue(NetworkState.ERROR)
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
                }
            }
        )
    }

    fun getHistoryTes() {
        _networkStateHistory.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getHistoryTest(token),
            io = {
                if (it.status) {
                    _networkStateHistory.postValue(NetworkState.SUCCESS)
                    if (it.data?.result?.isNotEmpty() as Boolean) {
                        _listHistory.postValue(it.data.result)
                    }else{
                        _networkStateHistory.postValue(NetworkState.FAILED)
                    }
                } else {
                    _networkStateHistory.postValue(NetworkState.FAILED)
                }
            },
            error = { _, code, http ->
                _networkStateHistory.postValue(NetworkState.ERROR)
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
                }
            }
        )
    }

}