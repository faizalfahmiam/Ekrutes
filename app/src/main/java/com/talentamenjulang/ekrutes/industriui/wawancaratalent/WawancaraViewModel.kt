package com.talentamenjulang.ekrutes.industriui.wawancaratalent

import com.talentamenjulang.ekrutes.data.model.ListWawancara
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.data.repository.EkrutesRepository
import com.talentamenjulang.ekrutes.utils.SingleLiveEvent
import com.talentamenjulang.ekrutes.utils.base.BaseViewModel
import com.talentamenjulang.ekrutes.utils.ext.route
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 14/01/2021
 */
class WawancaraViewModel (private val repository: EkrutesRepository) : BaseViewModel() {

    private var _networkState = SingleLiveEvent<NetworkState>()
    val networkState: SingleLiveEvent<NetworkState> get() = _networkState

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var _dataWawancara = SingleLiveEvent<List<ListWawancara>>()
    val dataWawancara: SingleLiveEvent<List<ListWawancara>> get() = _dataWawancara

    private val token = "Bearer "+repository.getToken()

    fun getListWawancara() {
        _networkState.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getListWawancara(token),
            io = {
                if (it.status) {
                    _dataWawancara.postValue(it.data)
                    _networkState.postValue(NetworkState.SUCCESS)
                } else {
                    _message.postValue(it.message)
                    _networkState.postValue(NetworkState.FAILED)
                }
            },
            error = { _, code, http ->
                _networkState.postValue(NetworkState.ERROR)
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
                }
            }
        )
    }

}