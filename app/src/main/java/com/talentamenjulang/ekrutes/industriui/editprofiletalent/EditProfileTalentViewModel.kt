package com.talentamenjulang.ekrutes.industriui.editprofiletalent

import androidx.lifecycle.MutableLiveData
import com.talentamenjulang.ekrutes.data.model.*
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.data.repository.EkrutesRepository
import com.talentamenjulang.ekrutes.utils.SingleLiveEvent
import com.talentamenjulang.ekrutes.utils.base.BaseViewModel
import com.talentamenjulang.ekrutes.utils.ext.route
import okhttp3.MultipartBody
import org.json.JSONObject

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class EditProfileTalentViewModel (private val repository: EkrutesRepository) : BaseViewModel() {

    private var _pengalaman = MutableLiveData<List<Pengalaman>>()
    val pengalaman: MutableLiveData<List<Pengalaman>> get() = _pengalaman

    private var _homeData = SingleLiveEvent<Job>()
    val homeData: SingleLiveEvent<Job> get() = _homeData

    private var _ekpektasi = SingleLiveEvent<Ekspektasi>()
    val ekpektasi: SingleLiveEvent<Ekspektasi> get() = _ekpektasi

    private var _dataprov = MutableLiveData<List<ProvKot>>()
    val dataprov: MutableLiveData<List<ProvKot>> get() = _dataprov

    private var _kota = MutableLiveData<List<ProvKot>>()
    val datakota: MutableLiveData<List<ProvKot>> get() = _kota

    private var _datakeahlianUser = MutableLiveData<List<KeahlianUser>>()
    val datakeahlianUser: MutableLiveData<List<KeahlianUser>> get() = _datakeahlianUser

    private var _datakeahlian = MutableLiveData<List<Keahlian>>()
    val datakeahlian: MutableLiveData<List<Keahlian>> get() = _datakeahlian

    private var _dataBahasaUser = MutableLiveData<List<BahasaUser>>()
    val dataBahasaUser: MutableLiveData<List<BahasaUser>> get() = _dataBahasaUser

    private var _dataPendidikan = MutableLiveData<List<Pendidikan>>()
    val dataPendidikan: MutableLiveData<List<Pendidikan>> get() = _dataPendidikan

    private var _dataBahasa = MutableLiveData<List<Bahasa>>()
    val dataBahasa: MutableLiveData<List<Bahasa>> get() = _dataBahasa

    private var _dataInfoPribadi = MutableLiveData<InformasiPribadi>()
    val dataInfoPribadi: MutableLiveData<InformasiPribadi> get() = _dataInfoPribadi

    private var _dataPerusahaan = SingleLiveEvent<List<Perusahaan>>()
    val dataPerusahaan: SingleLiveEvent<List<Perusahaan>> get() = _dataPerusahaan

    private var _networkStateIndustri = SingleLiveEvent<NetworkState>()
    val networkStateIndustri: SingleLiveEvent<NetworkState> get() = _networkStateIndustri

    private var _networkStatePengalaman = SingleLiveEvent<NetworkState>()
    val networkStatePengalaman: SingleLiveEvent<NetworkState> get() = _networkStatePengalaman

    private var _message = SingleLiveEvent<String>()
    val message: SingleLiveEvent<String> get() = _message

    private var _isDeletePendidikan = SingleLiveEvent<Boolean>()
    val isDeletePendidikan: SingleLiveEvent<Boolean> get() = _isDeletePendidikan

    private val bearer = "Bearer "+repository.getToken()

    init {
        _isDeletePendidikan.postValue(false)
    }

    fun getBahasa() {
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
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.delBahasaTalent(bearer,idUserBahasa!!),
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

    fun getKeahlian() {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getAllKeahlian(bearer),
            io = {
                if (it.status) {
                    _datakeahlian.postValue(it.data)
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

    fun addKeahlianTalent(idKeahlianRef:Int,Skor:Int) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.addKeahlian(bearer,idKeahlianRef,Skor),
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

    fun getKeahlianUser() {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getKeahlianUser(bearer),
            io = {
                if (it.status) {
                    _datakeahlianUser.postValue(it.data)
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

    fun deleteKeahlianTalent(idUserKeahlian: Int?) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.delKeahlianTalent(bearer,idUserKeahlian!!),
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

    fun addPendidikan(
        idProgramStudiRef: String,
        namaInstitusi: String,
        jenjangPendidikan: String,
        tahunKelulusan: String,
        ipkDiperoleh: String
    ){
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.addPendidikan(bearer, idProgramStudiRef, namaInstitusi, jenjangPendidikan, tahunKelulusan, ipkDiperoleh),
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

    fun getPendidikanTalent() {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getPendidikanTalent(bearer),
            io = {
                if (it.status) {
                    _dataPendidikan.postValue(it.data)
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

    fun deletePendidikan(idPendidikanUser: String) {
        compositeDisposable.route(repository.deletePendidikan(bearer, idPendidikanUser),
            io = {
                if (it.status) {
                    _isDeletePendidikan.postValue(true)
                    _message.postValue(it.message)
                } else {
                    _isDeletePendidikan.postValue(false)
                    _message.postValue(it.message)
                }
            },
            error = { _, code, http ->
                _isDeletePendidikan.postValue(false)
                _networkStateIndustri.postValue(NetworkState.ERROR)
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
                }
            }
        )
    }

    fun getEkspektasi() {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getKeahlianUser(bearer),
            io = {
                if (it.status) {
                    _datakeahlianUser.postValue(it.data)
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
    fun getProvinsi() {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getProvinsi(bearer),
            io = {
                if (it.status) {
                    _dataprov.postValue(it.data)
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

    fun getKota(idprovinsi:Int){
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getKota(bearer,idprovinsi),
            io = {
                if (it.status) {
                    _kota.postValue(it.data)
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
    fun updateEkspektasiGaji(gaji:Int){
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.updateEkspektasiGaji(bearer,gaji),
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
    fun updateEkspektasiLokasi(idprovinsi:Int,idkota:Int){
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.updateEkspektasiLokasi(bearer,idprovinsi,idkota),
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
    fun getEkspektasiTalent(){
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getEkspektasiTalent(bearer),
            io = {
                if (it.status) {
                    _ekpektasi.postValue(it.data)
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
    fun deletLokasiHarapan(id_user_lokasi_harapan: Int?) {
        val bearer = "Bearer "+repository.getToken()
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.delLokasiHarapan(bearer,id_user_lokasi_harapan!!),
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
    fun uploadCv(file_cv: MultipartBody.Part) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.uploadCv(bearer,file_cv!!),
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

    fun getPengalaman() {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getPengalaman(bearer),
            io = {
                if (it.status) {
                    _pengalaman.postValue(it.data)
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

    fun getInfoPribadi() {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getInfoPribadi(bearer),
            io = {
                if (it.status) {
                    _dataInfoPribadi.postValue(it.data)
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

    fun getPerusahaan(namaPerusahaan : String) {
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.getPerusahaan(bearer, namaPerusahaan),
            io = {
                if (it.status) {
                    _dataPerusahaan.postValue(it.data)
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

    fun addPengalaman(
        idPerusahaan: String,
        namaPerusahaan: String,
        idPosisi: String,
        idStruktural: String,
        nominal: String,
        deskripsi: String,
        mulaiKekerja: String,
        berhentiBekerja: String,
        statusKerja: String
    ){
        _networkStatePengalaman.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.addPengalaman(bearer, idPerusahaan, namaPerusahaan, idPosisi, idStruktural, nominal, deskripsi, mulaiKekerja, berhentiBekerja, statusKerja),
            io = {
                if (it.status) {
                    _message.postValue(it.message)
                    _networkStatePengalaman.postValue(NetworkState.SUCCESS)
                } else {
                    _message.postValue(it.message)
                    _networkStatePengalaman.postValue(NetworkState.FAILED)
                }
            },
            error = { _, code, http ->
                _networkStatePengalaman.postValue(NetworkState.ERROR)
                if (code == 400) {
                    val jsonObject = JSONObject(http.response()?.errorBody()?.string() as String)
                    val userMessage: String = jsonObject.getString("error")
                    _message.postValue(userMessage)
                }
            }
        )
    }

    fun updateInfoTalent(
        namaDepan: String,
        namaBelakang: String,
        tanggalLahir: String,
        alamatLengkap: String,
        email: String,
        noTelepon: String,
        idProvinsi: String,
        idKota: String,
        idKecamatan: String,
        jenisKelamin: String
    ){
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.updateInfoTalent(bearer, namaDepan, namaBelakang, tanggalLahir, alamatLengkap, email, noTelepon, idProvinsi, idKota, idKecamatan, jenisKelamin),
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

    fun updatePengalamanTalent(
        idUserPengalaman: String,
        idPerusahaan: String,
        idPosisi: String,
        idStruktural: String,
        nominal: String,
        deskripsi: String,
        mulaiBekerja: String,
        berhentiBekerja: String,
        statusKerja: String,
        namaPerusahaan: String
    ){
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.updatePengalamanTalent(bearer,idUserPengalaman, idPerusahaan, idPosisi, idStruktural, nominal, deskripsi, mulaiBekerja, berhentiBekerja, statusKerja, namaPerusahaan ),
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

    fun updatePendidikanTalent(
        idUserPendidikan: String,
        idProgramStudiRef: String,
        namaInstitusi: String,
        jenjangPendidikan: String,
        tahunKelulusan: String,
        ipkDiperoleh: String
    ){
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.updatePendidikanTalent(bearer, idUserPendidikan, idProgramStudiRef, namaInstitusi, jenjangPendidikan, tahunKelulusan, ipkDiperoleh),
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

    fun updateKeahlianTalent(
        idUserKeahlian: String,
        idKeahlianRef: String,
        scoreKeahlian: String
    ){
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.updateKeahlianTalent(bearer, idUserKeahlian, idKeahlianRef, scoreKeahlian),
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

    fun updateBahasaTalent(
        idUserBahasa: String,
        scoreLisan: String,
        scoreTulisan: String
    ){
        _networkStateIndustri.postValue(NetworkState.LOADING)
        compositeDisposable.route(repository.updateBahasaTalent(bearer, idUserBahasa, scoreLisan, scoreTulisan),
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

}