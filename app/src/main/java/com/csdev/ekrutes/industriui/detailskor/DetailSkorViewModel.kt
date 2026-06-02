package com.csdev.ekrutes.industriui.detailskor

import android.util.Log
import com.csdev.ekrutes.data.model.DataDetailSkor
import com.csdev.ekrutes.data.model.DataSkor
import com.csdev.ekrutes.data.model.Home
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import org.json.JSONObject


/**
 * Created By Yudi kurniyawan on 8/6/21.
 */
class DetailSkorViewModel (private val repository: EkrutesRepository) : BaseViewModel(){
    private val token = "Bearer " + repository.getToken()
    private var _skorDataBasicTest = SingleLiveEvent<DataDetailSkor>()
    val skorDataBasicTest: SingleLiveEvent<DataDetailSkor> get() = _skorDataBasicTest
    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    fun getDetailSkorTalent(id_sesi:String,id_kategori:String) {
        compositeDisposable.route(repository.getDetailSkorTalent(token,id_sesi,id_kategori),
            io = {
                if (it.status) {
                    Log.e("datadrv",it.data.toString())
                    _skorDataBasicTest.postValue(it.data)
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

}