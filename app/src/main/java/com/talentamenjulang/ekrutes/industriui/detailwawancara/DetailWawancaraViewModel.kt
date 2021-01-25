package com.talentamenjulang.ekrutes.industriui.detailwawancara

import com.talentamenjulang.ekrutes.data.model.DetailWawancara
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.data.repository.EkrutesRepository
import com.talentamenjulang.ekrutes.utils.SingleLiveEvent
import com.talentamenjulang.ekrutes.utils.base.BaseViewModel
import com.talentamenjulang.ekrutes.utils.ext.route
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 26/01/2021
 */
class DetailWawancaraViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _networkStateRespon = SingleLiveEvent<NetworkState>()
    val networkStateRespon: SingleLiveEvent<NetworkState> get() = _networkStateRespon

    private var _dataDetailWawancara = SingleLiveEvent<DetailWawancara>()
    val dataDetailWawancara: SingleLiveEvent<DetailWawancara> get() = _dataDetailWawancara

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private val token = "Bearer " + repository.getToken()

    fun getDetailWawancara(idUndangan: String) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getDetailWawancara(token, idUndangan),
            io = {
                if (it.status) {
                    _networkStateIndustri.postValue(NetworkState.SUCCESS)
                    _dataDetailWawancara.postValue(it.data)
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

    fun postResponseWawancara(idUndangan: String, kodeJawaban: String, keterangan: String, reschedule: String) {
        _networkStateRespon.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postResponseWawancara(token, idUndangan, kodeJawaban, keterangan, reschedule),
            io = {
                if (it.status) {
                    _message.postValue(it.message)
                    _networkStateRespon.postValue(NetworkState.SUCCESS)
                } else {
                    _message.postValue(it.message)
                    _networkStateRespon.postValue(NetworkState.FAILED)
                }
            },
            error = { _, code, http ->
                _networkStateRespon.postValue(NetworkState.ERROR)
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
                }
            }
        )
    }

}