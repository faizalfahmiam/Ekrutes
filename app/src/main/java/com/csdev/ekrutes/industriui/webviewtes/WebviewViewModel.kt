package com.csdev.ekrutes.industriui.webviewtes

import com.csdev.ekrutes.data.model.DetailTes
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.utils.SingleLiveEvent
import com.csdev.ekrutes.utils.base.BaseViewModel
import com.csdev.ekrutes.utils.ext.route
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.File

/**
 * Created by Yudi Kurniyawan on 18/02/2021
 */
class WebviewViewModel (private val repository: EkrutesRepository) : BaseViewModel() {

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var _detailTes = SingleLiveEvent<DetailTes>()
    val detailTes: SingleLiveEvent<DetailTes> get() = _detailTes

    private var _token = SingleLiveEvent<String>()
    val token: SingleLiveEvent<String> get() = _token

    fun postCaptureTest(
        idSesi: String,
        fileCapture: File
    ){
        val reqFile = fileCapture.asRequestBody("image/*".toMediaTypeOrNull())
        val file = MultipartBody.Part.createFormData("file_capture", fileCapture.name, reqFile)
        val idSesiz = idSesi.toRequestBody("text/plain".toMediaTypeOrNull())
        val token = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postCaptureTest(token, idSesiz, file),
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

    fun getDetailTest(
        idSesi: String
    ){
        val token = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.postDetailTest(token, idSesi),
            io = {
                if (it.status) {
                    _detailTes.postValue(it.data)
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

    fun getToken(){
        val token = repository.getToken()
        _token.postValue(token)
    }

}