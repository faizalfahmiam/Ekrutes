package com.csdev.ekrutes.industriui.listnotifikasi

import android.util.Log
import com.csdev.ekrutes.data.model.ListEvent
import com.csdev.ekrutes.data.model.ListNotif
import com.csdev.ekrutes.data.model.Pesan
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 24/03/2021
 */
class ListNotifikasiViewModel (private val repository: EkrutesRepository) : BaseViewModel() {

    private var _listNotifikasi = SingleLiveEvent<List<ListNotif>>()
    val listNotifikasi: SingleLiveEvent<List<ListNotif>> get() = _listNotifikasi

    private var _listPesan = SingleLiveEvent<List<Pesan>>()
    val listPesan: SingleLiveEvent<List<Pesan>> get() = _listPesan

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var token = "Bearer " + repository.getToken()


    fun getListNotifikasi() {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getListNotif(token),
            io = {
                if (it.status) {
                    _listNotifikasi.postValue(it.data)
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

    fun getOpenNotif(idNotifikasi: String) {
        compositeDisposable.route(repository.getOpenNotif(token, idNotifikasi),
            io = {
                if (it.status) {
                    Log.d("getOpenNotif", "Sukses")
                } else {
                    Log.d("getOpenNotif", "Gagal")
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

    fun getListPesan() {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getListPesan(token),
            io = {
                if (it.status) {
                    _listPesan.postValue(it.data)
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