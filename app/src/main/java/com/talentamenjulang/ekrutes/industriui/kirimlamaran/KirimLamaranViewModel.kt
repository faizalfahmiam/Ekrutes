package com.talentamenjulang.ekrutes.industriui.kirimlamaran

import com.talentamenjulang.ekrutes.data.model.infoLamaranUser
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.data.repository.EkrutesRepository
import com.talentamenjulang.ekrutes.utils.SingleLiveEvent
import com.talentamenjulang.ekrutes.utils.base.BaseViewModel
import com.talentamenjulang.ekrutes.utils.ext.route
import org.json.JSONObject

class KirimLamaranViewModel(private val repository: EkrutesRepository) : BaseViewModel() {
    private var _isstatus = SingleLiveEvent<Boolean>()
    val isstatus: SingleLiveEvent<Boolean> get() = _isstatus

    private var _homeData = SingleLiveEvent<infoLamaranUser>()
    val dataDetail: SingleLiveEvent<infoLamaranUser> get() = _homeData

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    fun getInfoLamaran() {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getInfoLamaran(bearer),
            io = {
                if (it.status) {
                    _homeData.postValue(it?.data)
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
    fun postKirimLamaran(idLowongan:Int,keterangan:String){
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postKirimLamaran(bearer,idLowongan,keterangan),
            io = {
                if (it.status) {
                    _isstatus.postValue(it.status)
                    _message.postValue(it?.message!!)
                    _networkStateIndustri.postValue(NetworkState.SUCCESS)
                } else {
                    _isstatus.postValue(false)
                    _message.postValue(it.message)
                    _networkStateIndustri.postValue(NetworkState.FAILED)
                }
            },
            error = { _, code, http ->
                _isstatus.postValue(false)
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