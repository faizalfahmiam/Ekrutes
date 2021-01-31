package com.talentamenjulang.ekrutes.generalui.list

import androidx.lifecycle.MutableLiveData
import com.talentamenjulang.ekrutes.data.model.*
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.data.repository.EkrutesRepository
import com.talentamenjulang.ekrutes.utils.SingleLiveEvent
import com.talentamenjulang.ekrutes.utils.base.BaseViewModel
import com.talentamenjulang.ekrutes.utils.ext.route
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 18/01/2021
 */
class ListViewModel (private val repository: EkrutesRepository) : BaseViewModel() {

    private var _networkState = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkState

    private var _dataProgramStudi = SingleLiveEvent<List<ProgramStudi>>()
    val dataProgramStudi: SingleLiveEvent<List<ProgramStudi>> get() = _dataProgramStudi

    private var _dataLevelStruktural = SingleLiveEvent<List<LevelStruktural>>()
    val dataLevelStruktural: SingleLiveEvent<List<LevelStruktural>> get() = _dataLevelStruktural

    private var _dataPosisi = SingleLiveEvent<List<Posisi>>()
    val dataPosisi: SingleLiveEvent<List<Posisi>> get() = _dataPosisi

    private var _dataProvinsi = SingleLiveEvent<List<ProvKot>>()
    val dataProvinsi: SingleLiveEvent<List<ProvKot>> get() = _dataProvinsi

    private var _dataKota = SingleLiveEvent<List<ProvKot>>()
    val dataKota: SingleLiveEvent<List<ProvKot>> get() = _dataKota

    private var _dataKec = SingleLiveEvent<List<ProvKot>>()
    val dataKec: SingleLiveEvent<List<ProvKot>> get() = _dataKec

    private var _dataKeahlian = MutableLiveData<List<Keahlian>>()
    val dataKeahlian: MutableLiveData<List<Keahlian>> get() = _dataKeahlian

    private var _dataBahasa = MutableLiveData<List<Bahasa>>()
    val dataBahasa: MutableLiveData<List<Bahasa>> get() = _dataBahasa

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var token = "Bearer "+repository.getToken()

    fun getProgramStudi() {
        _networkState.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getProgramStudi(token),
            io = {
                if (it.status) {
                    _dataProgramStudi.postValue(it.data)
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

    fun getLevelStruktural() {
        _networkState.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getLevelStruktural(token),
            io = {
                if (it.status) {
                    _dataLevelStruktural.postValue(it.data)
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

    fun getPosisi(namaPosisi : String) {
        _networkState.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getPosisi(token, namaPosisi),
            io = {
                if (it.status) {
                    _dataPosisi.postValue(it.data)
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

    fun getProvinsi() {
        _networkState.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getProvinsi(token),
            io = {
                if (it.status) {
                    _dataProvinsi.postValue(it.data)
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

    fun getKota(idprovinsi:Int){
        _networkState.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getKota(token,idprovinsi),
            io = {
                if (it.status) {
                    _dataKota.postValue(it.data)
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

    fun getKecamatan(idKota:Int){
        _networkState.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getKecamatan(token,idKota),
            io = {
                if (it.status) {
                    _dataKec.postValue(it.data)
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

    fun getKeahlian() {
        _networkState.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getAllKeahlian(token),
            io = {
                if (it.status) {
                    _dataKeahlian.postValue(it.data)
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

    fun getBahasa() {
        _networkState.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getAllBahasa(token),
            io = {
                if (it.status) {
                    _dataBahasa.postValue(it.data)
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