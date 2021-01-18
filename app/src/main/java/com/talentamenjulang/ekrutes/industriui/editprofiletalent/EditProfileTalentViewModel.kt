package com.talentamenjulang.ekrutes.industriui.editprofiletalent

import androidx.lifecycle.MutableLiveData
import com.talentamenjulang.ekrutes.data.model.Bahasa
import com.talentamenjulang.ekrutes.data.model.BahasaUser
import com.talentamenjulang.ekrutes.data.model.Job
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.data.repository.EkrutesRepository
import com.talentamenjulang.ekrutes.utils.SingleLiveEvent
import com.talentamenjulang.ekrutes.utils.base.BaseViewModel
import com.talentamenjulang.ekrutes.utils.ext.route
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class EditProfileTalentViewModel (private val repository: EkrutesRepository) : BaseViewModel() {
    private var _homeData = SingleLiveEvent<Job>()
    val homeData: SingleLiveEvent<Job> get() = _homeData

    private var _dataBahasaUser = MutableLiveData<List<BahasaUser>>()
    val dataBahasaUser: MutableLiveData<List<BahasaUser>> get() = _dataBahasaUser

    private var _dataBahasa = MutableLiveData<List<Bahasa>>()
    val dataBahasa: MutableLiveData<List<Bahasa>> get() = _dataBahasa

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    fun getBahasa() {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getAllBahasa(bearer),
            io = {
                if (it.status) {
                    _dataBahasa.postValue(it.data)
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

    fun addBahasaTalent(idRef:Int,tulisan:Int,lisan:Int) {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.addBahasa(bearer,idRef,lisan,tulisan),
            io = {
                if (it.status) {
                    _message.postValue(it?.message)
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

    fun getBahasaUser() {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getBahasaUser(bearer),
            io = {
                if (it.status) {
                    _dataBahasaUser.postValue(it.data)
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

    fun deleteBahasaTalent(idUserBahasa: Int?) {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.delBahasaTalent(bearer,idUserBahasa!!),
            io = {
                if (it.status) {
                    _message.postValue(it?.message)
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