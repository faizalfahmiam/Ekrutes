package com.csdev.ekrutes.industriui.detailartikel

import com.csdev.ekrutes.data.model.Artikel
import com.csdev.ekrutes.data.model.DetailPesan
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 07/07/2021
 */
class DetailArtikelViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _dataDetailArtikel = SingleLiveEvent<Artikel>()
    val dataDetailArtikel: SingleLiveEvent<Artikel> get() = _dataDetailArtikel

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var token = "Bearer " + repository.getToken()

    fun getDetailArtikel(idPost: String) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getDetailArtikel(token, idPost),
            io = {
                if (it.status) {
                    _dataDetailArtikel.postValue(it.data)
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