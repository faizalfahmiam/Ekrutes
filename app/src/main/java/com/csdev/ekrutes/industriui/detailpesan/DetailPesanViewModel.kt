package com.csdev.ekrutes.industriui.detailpesan

import com.csdev.ekrutes.data.model.DetailPesan
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject


/**
 * Created By Yudi kurniyawan on 5/31/21.
 */
class DetailPesanViewModel(private val repository: EkrutesRepository) : BaseViewModel() {
    private var _dataDetailPesan = SingleLiveEvent<DetailPesan>()
    val dataDetailPesan: SingleLiveEvent<DetailPesan> get() = _dataDetailPesan

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var token = "Bearer " + repository.getToken()

    fun getDetailPesan(idPesan: String) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getDetailPesan(token, idPesan),
            io = {
                if (it.status) {
                    _dataDetailPesan.postValue(it.data)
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