package com.csdev.ekrutes.industriui.daftartes

import com.csdev.ekrutes.data.model.BasicTes
import com.csdev.ekrutes.data.model.Lowongan
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject


/**
 * Created By Yudi kurniyawan on 06/02/21.
 */
class DaftarTesViewModel (private val repository: EkrutesRepository) : BaseViewModel(){

    private var _listBasicTes = SingleLiveEvent<List<BasicTes>>()
    val listBasicTes: SingleLiveEvent<List<BasicTes>> get() = _listBasicTes

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var token = "Bearer "+repository.getToken()

    fun getListBasicTes(){
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getListBasicTest(token),
            io = {
                if (it.status) {
                    _listBasicTes.postValue(it.data)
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