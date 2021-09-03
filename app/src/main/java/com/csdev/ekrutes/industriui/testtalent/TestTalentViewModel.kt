package com.csdev.ekrutes.industriui.testtalent

import com.csdev.ekrutes.data.model.BasicTes
import com.csdev.ekrutes.data.model.DataSkor
import com.csdev.ekrutes.data.model.Home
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
class TestTalentViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _networkStateTes = SingleLiveEvent<NetworkState>()
    val networkStateTes: SingleLiveEvent<NetworkState> get() = _networkStateTes

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var _dataUrl = SingleLiveEvent<String>()
    val dataUrl: SingleLiveEvent<String> get() = _dataUrl

    private var _tesTerbuka = SingleLiveEvent<TesTerbuka>()
    val tesTerbuka: SingleLiveEvent<TesTerbuka> get() = _tesTerbuka

    private var _skorDataBasicTest = SingleLiveEvent<Home>()
    val skorDataBasicTest: SingleLiveEvent<Home> get() = _skorDataBasicTest

    private var _deskripsiSkorTalent = SingleLiveEvent<DataSkor>()
    val deskripsiSkorTalent: SingleLiveEvent<DataSkor> get() = _deskripsiSkorTalent

    private val token = "Bearer " + repository.getToken()

    fun getSkorBasicTest() {
        compositeDisposable.route(repository.getHomeTalent(token),
            io = {
                if (it.status) {
                    _skorDataBasicTest.postValue(it.data)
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

    fun getDeskripsiSkorTalent() {
        compositeDisposable.route(repository.getDeskripsiSkorTalent(token,"Basic"),
            io = {
                if (it.status) {
                    deskripsiSkorTalent.postValue(it.data)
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

    fun downloadReport() {
        compositeDisposable.route(repository.dowloadReport(token),
            io = {
                if (it.status) {
                    _message.postValue(it.message)
                    _dataUrl.postValue(it.data)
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
}