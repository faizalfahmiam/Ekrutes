package com.talentamenjulang.ekrutes.industriui.registertalent

import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.data.repository.EkrutesRepository
import com.talentamenjulang.ekrutes.utils.SingleLiveEvent
import com.talentamenjulang.ekrutes.utils.base.BaseViewModel
import com.talentamenjulang.ekrutes.utils.ext.route
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 24/01/2021
 */
class RegisterTalentViewModel (private val repository: EkrutesRepository) : BaseViewModel() {
    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    fun postRegisterTalent(
        namaDepan: String,
        namaBelakang: String,
        noTelepon: String,
        email: String,
        password: String
    ){
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postRegisterTalent(namaDepan, namaBelakang, noTelepon, email, password),
            io = {
                if (it.status) {
                    _networkStateIndustri.postValue(NetworkState.SUCCESS)
                    _message.postValue(it.message)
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