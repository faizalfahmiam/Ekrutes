package com.csdev.ekrutes.industriui.undangantes

import com.csdev.ekrutes.data.model.UndanganTes
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject


/**
 * Created By Yudi kurniyawan on 08/02/21.
 */
class UndanganTesViewModel (private val repository: EkrutesRepository) : BaseViewModel(){

    private var _listUndanganTes = SingleLiveEvent<List<UndanganTes>>()
    val listUndanganTes: SingleLiveEvent<List<UndanganTes>> get() = _listUndanganTes

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var token = "Bearer "+repository.getToken()

    fun getUndanganTest(){
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getUndanganTest(token),
            io = {
                if (it.status) {
                    _networkStateIndustri.postValue(NetworkState.SUCCESS)
                    if(it.data.result?.isNotEmpty() as Boolean) {
                        _listUndanganTes.postValue(it.data.result)
                    }else{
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