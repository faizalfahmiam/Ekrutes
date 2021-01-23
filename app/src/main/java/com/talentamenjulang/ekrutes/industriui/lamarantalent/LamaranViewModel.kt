package com.talentamenjulang.ekrutes.industriui.lamarantalent

import com.talentamenjulang.ekrutes.data.model.ListLamaran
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
class LamaranViewModel (private val repository: EkrutesRepository) : BaseViewModel() {

    private var _networkState = SingleLiveEvent<NetworkState>()
    val networkState: SingleLiveEvent<NetworkState> get() = _networkState

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var _dataLamaran = SingleLiveEvent<List<ListLamaran>>()
    val dataLamaran: SingleLiveEvent<List<ListLamaran>> get() = _dataLamaran

    private var _isUpdate = SingleLiveEvent<Boolean>()
    val isUpdate: SingleLiveEvent<Boolean> get() = _isUpdate

    private val token = "Bearer "+repository.getToken()

    init {
        _isUpdate.postValue(false)
    }

    fun getListLamaran() {
        _networkState.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getListLamaran(token),
            io = {
                if (it.status) {
                    _dataLamaran.postValue(it.data)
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

    fun postBatalkanLamaran(idApply: String) {
        _networkState.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postBatalkanLamaran(token, idApply),
            io = {
                if (it.status) {
                    _isUpdate.postValue(true)
                    _message.postValue(it.message)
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