package com.csdev.ekrutes.generalui.onboarding

import com.csdev.ekrutes.data.model.Adds
import com.csdev.ekrutes.data.model.TotalNotif
import com.csdev.ekrutes.data.model.Version
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject


/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
class OnBoardingViewModel(private val repository: EkrutesRepository) : BaseViewModel() {

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _networkStateVersion = SingleLiveEvent<NetworkState>()
    val networkStateVersion: SingleLiveEvent<NetworkState> get() = _networkStateVersion

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var _dataVersion = SingleLiveEvent<Version>()
    val dataVersion: SingleLiveEvent<Version> get() = _dataVersion

    private var _messageVersion = SingleLiveEvent<String>()
    val messageVersion: SingleLiveEvent<String> get() = _messageVersion

    private var _name = SingleLiveEvent<String>()
    val name: SingleLiveEvent<String> get() = _name

    private var _foto = SingleLiveEvent<String>()
    val foto: SingleLiveEvent<String> get() = _foto

    private var _dateAdds = SingleLiveEvent<String>()
    val dateAdds: SingleLiveEvent<String> get() = _dateAdds

    private var _totalNotif = SingleLiveEvent<TotalNotif>()
    val totalNotif: SingleLiveEvent<TotalNotif> get() = _totalNotif

    private var _dataAdds = SingleLiveEvent<List<Adds>>()
    val dataAdds: SingleLiveEvent<List<Adds>> get() = _dataAdds

    fun postLoginTalent(email: String, password: String, tokenFcm: String) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postLoginTalent(email, password, tokenFcm),
            io = {
                if (it.status) {
                    repository.setToken(it.data?.token as String)
                    repository.setIsCompany(it.data.isCompany)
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

    fun postLupaPassword(email: String) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postLupaPassword(email),
            io = {
                if (it.status) {
                    _message.postValue(it.message)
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

    fun postCekVersion(versionCode: Int) {
        val token = "Bearer "+repository.getToken()
        _networkStateVersion.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postCekVersion(token, versionCode),
            io = {
                if (it.status) {
                    _messageVersion.postValue(it.message)
                    _dataVersion.postValue(it.data)
                    _networkStateVersion.postValue(NetworkState.SUCCESS)
                } else {
                    _messageVersion.postValue(it.message)
                    _networkStateVersion.postValue(NetworkState.FAILED)
                }
            },
            error = { _, code, http ->
                _networkStateVersion.postValue(NetworkState.ERROR)
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _messageVersion.postValue(userMessage)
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

                    repository.setFoto(it.data?.urlFotoProfile.toString())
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

    fun getTotalNotif() {
        val bearer = "Bearer "+repository.getToken()
        compositeDisposable.route(repository.getTotalNotif(bearer),
            io = {
                if (it.status) {
                    _totalNotif.postValue(it.data)
                } else {
                    _message.postValue(it.message)
                }
            },
            error = { _, code, http ->
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
                }
            }
        )
    }

    fun getAdds() {
        val bearer = "Bearer "+repository.getToken()
        compositeDisposable.route(repository.getAdds(bearer),
            io = {
                if (it.status) {
                    _dataAdds.postValue(it.data)
                }
            },
            error = { _, code, http ->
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

    fun getFoto() {
        _foto.postValue(repository.getFoto())
    }

    fun getDateAdds() {
        _dateAdds.postValue(repository.getDate())
    }

    fun setDateAdds(date : String) {
        repository.setDate(date)
    }
    fun postLoginByGoole(nama_user: String,email: String,token_google: String, id_google: String, tokenFcm: String) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postLoginByGoogle(nama_user, email, token_google, id_google, tokenFcm),
            io = {
                if (it.status) {
                    repository.setToken(it.data?.token as String)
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

}