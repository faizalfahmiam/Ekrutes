package com.csdev.ekrutes.industriui.profiletalent

import com.csdev.ekrutes.data.model.ProfileTalent
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 14/01/2021
 */
class ProfileTalentViewModel (private val repository: EkrutesRepository) : BaseViewModel() {
    private var _profileTalent = SingleLiveEvent<ProfileTalent>()
    val profileTalent: SingleLiveEvent<ProfileTalent> get() = _profileTalent

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    fun getProfileTalent() {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getProfileTalent(bearer),
            io = {
                if (it.status) {
                    _profileTalent.postValue(it.data)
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