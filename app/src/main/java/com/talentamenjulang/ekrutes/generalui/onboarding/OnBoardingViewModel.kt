package com.talentamenjulang.ekrutes.generalui.onboarding

import androidx.lifecycle.MutableLiveData
import com.talentamenjulang.ekrutes.data.model.InformasiPribadi
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.data.repository.EkrutesRepository
import com.talentamenjulang.ekrutes.utils.SingleLiveEvent
import com.talentamenjulang.ekrutes.utils.base.BaseViewModel
import com.talentamenjulang.ekrutes.utils.ext.route
import org.json.JSONObject


/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
class OnBoardingViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var _name = SingleLiveEvent<String>()
    val name: SingleLiveEvent<String> get() = _name

    fun postLoginTalent(email: String, password: String) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postLoginTalent(email, password),
            io = {
                if (it.status) {
                    repository.setToken(it.data?.token as String)
                    _message.postValue(it.message)
                    getInfoPribadi("Bearer "+it.data.token)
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

    fun getInfoPribadi(token : String) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getInfoPribadi(token),
            io = {
                if (it.status) {
                    val name = it.data?.namaDepan+" "+it.data?.namaBelakang
                    repository.setName(name)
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

    fun getName() {
        _name.postValue(repository.getName())
    }

}