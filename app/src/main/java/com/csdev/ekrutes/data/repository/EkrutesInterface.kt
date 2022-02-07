package com.csdev.ekrutes.data.repository

import com.csdev.ekrutes.data.model.*
import com.csdev.ekrutes.utils.base.*
import io.reactivex.Observable
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Header
import retrofit2.http.Query

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
interface EkrutesInterface {
    //Pref
    fun getToken(): String?
    fun setToken(token: String)
    fun getName(): String?
    fun setName(name: String)
    fun getIsCompany(): Boolean
    fun setIsCompany(isCompany: Boolean)
    fun getFoto(): String?
    fun setFoto(foto: String)
    fun getReminder(): String?
    fun setReminder(reminder: String)
    fun getDate(): String?
    fun setDate(date: String)
    fun postLoginTalent(email: String, password: String, tokenFcm: String): Observable<ApiDataResponse<Token>>
    fun postLupaPassword(email: String): Observable<ApiResponseArray>
    fun postCekVersion(
        token: String,
        versiCode: Int
    ): Observable<ApiDataResponse<Version>>
    fun getHomeTalent(token: String): Observable<ApiDataResponse<Home>>
    fun getJobTalent(token: String, page: Int, perPage: Int): Observable<ApiDataResponse<Job>>
    fun bookJobTalent(token: String,id_lwowongan:String): Observable<ApiResponseArray>
    fun deleteBookJobTalent(token: String,id_lowongan:String): Observable<ApiResponseArray>
    fun searchJobTalent(token: String,nama_judul:String): Observable<ApiDataResponse<Job>>
    fun searchJobFilter(
        token: String,
        namaJudul: String,
        gajiDari: String,
        gajiSampai: String,
        idKota: String,
        pendidikan: String,
        page: Int,
        perPage: Int
    ): Observable<ApiDataResponse<Job>>
    fun getAllBahasa(token: String): Observable<ApiListResponse<Bahasa>>
    fun addBahasa(token: String,idref:Int,lisan:Int,tulisan:Int): Observable<ApiResponseArray>
    fun getBahasaUser(token: String): Observable<ApiListResponse<BahasaUser>>
    fun delBahasaTalent(token: String,id_user_bahasa:Int): Observable<ApiResponseArray>
    fun getProgramStudi(token: String): Observable<ApiListResponse<ProgramStudi>>
    fun getAllKeahlian(token: String): Observable<ApiListResponse<Keahlian>>
    fun addKeahlian(token: String,id_keahlian_ref:Int,score_keahlian:Int): Observable<ApiResponseArray>
    fun getKeahlianUser(token: String): Observable<ApiListResponse<KeahlianUser>>
    fun delKeahlianTalent(token: String,id_user_keahlian:Int): Observable<ApiResponseArray>
    fun getProvinsi(token: String): Observable<ApiListResponse<ProvKot>>
    fun getKota(token: String,idprovinsi:Int): Observable<ApiListResponse<ProvKot>>
    fun getKecamatan(token: String,idkota:Int): Observable<ApiListResponse<ProvKot>>
    fun updateEkspektasiGaji(token: String,gaji:Int): Observable<ApiResponseArray>
    fun updateEkspektasiLokasi(token: String,idprovinsi:Int,idkota: Int): Observable<ApiResponseArray>
    fun getEkspektasiTalent(token: String): Observable<ApiDataResponse<Ekspektasi>>
    fun delLokasiHarapan(token: String,id_user_lokasi_harapan:Int): Observable<ApiResponseArray>
    fun uploadCv(token: String,file_cv: MultipartBody.Part): Observable<ApiResponseArray>
    fun addPendidikan(
        token: String,
        idProgramStudiRef: String,
        namaInstitusi: String,
        jenjangPendidikan: String,
        tahunKelulusan: String,
        ipkDiperoleh: String
    ) : Observable<ApiResponseArray>
    fun getPengalaman(token: String): Observable<ApiListResponse<Pengalaman>>
    fun deletePengalaman(token: String, idUserPengalaman: String) : Observable<ApiResponseArray>
    fun getPendidikanTalent(token: String): Observable<ApiListResponse<Pendidikan>>
    fun deletePendidikan(token: String, idUserPendidikan: String): Observable<ApiResponseArray>
    fun getInfoPribadi(token: String): Observable<ApiDataResponse<InformasiPribadi>>
    fun getProfileTalent(token: String): Observable<ApiDataResponse<ProfileTalent>>
    fun getDetailLowongan(token: String, id_lowongan: Int): Observable<ApiDataResponse<Loker>>
    fun getLevelStruktural(token: String): Observable<ApiListResponse<LevelStruktural>>
    fun getPosisi(token: String, namaPosisi: String): Observable<ApiListResponse<Posisi>>
    fun getPerusahaan(token: String, namaPerusahaan: String): Observable<ApiListResponse<Perusahaan>>
    fun addPengalaman(
        token: String,
        idPerusahaan: String,
        namaPerusahaan: String,
        idPosisi: String,
        idStruktural: String,
        customJabatan: String,
        nominal: String,
        deskripsi: String,
        mulaiKekerja: String,
        berhentiBekerja: String,
        statusKerja: String
    ): Observable<ApiResponseArray>
    fun getInfoLamaran(token: String):Observable<ApiDataResponse<infoLamaranUser>>
    fun postKirimLamaran(token: String,id_lowongan: Int,keterangan:String): Observable<ApiResponseArray>
    fun getlistBookmark(token: String): Observable<ApiListResponse<Lowongan>>
    fun getListWawancara(token: String): Observable<ApiListResponse<ListWawancara>>
    fun getListLamaran(token: String): Observable<ApiListResponse<ListLamaran>>
    fun postBatalkanLamaran(token: String, idApply:String): Observable<ApiResponseArray>
    fun postRegisterTalent(
        namaDepan: String,
        namaBelakang: String,
        noTelepon: String,
        email: String,
        password: String
    ): Observable<ApiResponseArray>
    fun getDetailWawancara(
        token: String,
        idUndangan: String
    ):Observable<ApiDataResponse<DetailWawancara>>
    fun postResponseWawancara(
        token: String,
        idUndangan: String,
        kodeJawaban: String,
        keterangan: String,
        reschedule: String
    ): Observable<ApiResponseArray>

    fun updateInfoTalent(
        token: String,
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
    ): Observable<ApiResponseArray>

    fun updatePengalamanTalent(
        token: String,
        idUserPengalaman: String,
        idPerusahaan: String,
        idPosisi: String,
        idStruktural: String,
        customJabatan: String,
        nominal: String,
        deskripsi: String,
        mulaiBekerja: String,
        berhentiBekerja: String,
        statusKerja: String,
        namaPerusahaan: String
    ): Observable<ApiResponseArray>

    fun updatePendidikanTalent(
        token: String,
        idUserPendidikan: String,
        idProgramStudiRef: String,
        namaInstitusi: String,
        jenjangPendidikan: String,
        tahunKelulusan: String,
        ipkDiperoleh: String
    ): Observable<ApiResponseArray>

    fun updateKeahlianTalent(
        token: String,
        idUserKeahlian: String,
        idKeahlianRef: String,
        scoreKeahlian: String
    ): Observable<ApiResponseArray>

    fun updateBahasaTalent(
        token: String,
        idUserBahasa: String,
        scoreLisan: String,
        scoreTulisan: String
    ): Observable<ApiResponseArray>

    fun postSesiTerbuka(
        token: String,
        kodeSesi: String
    ): Observable<ApiDataResponse<TesTerbuka>>

    fun getListBasicTest(
        token: String
    ): Observable<ApiListResponse<BasicTes>>

    fun postDetailTest(
        token: String,
        idSesi: String
    ): Observable<ApiDataResponse<DetailTes>>

    fun getUndanganTest(token: String): Observable<ApiDataResponse<ResultUndanganTes>>

    fun getHistoryTest(token: String): Observable<ApiDataResponse<ResultHistoryTes>>

    fun postCaptureTest(token: String, idSesi: RequestBody, file_capture: MultipartBody.Part): Observable<ApiResponseArray>

    fun postUpdateFoto(
        token: String,
        url_foto: MultipartBody.Part
    ): Observable<ApiResponseArray>

    fun getAuth(token: String) : Observable<ApiDataResponse<Auth>>

    fun deleteCv(token: String): Observable<ApiResponseArray>

    fun getListEvent(
        token: String
    ): Observable<ApiListResponse<ListEvent>>

    fun getDetailEvent(
        token: String,
        idEvent: String
    ): Observable<ApiDataResponse<DetailEvent>>

    fun getLowonganEvent(
        token: String,
        idEvent: String
    ): Observable<ApiListResponse<LowonganEvent>>

    fun getTotalNotif(
        token: String
    ): Observable<ApiDataResponse<TotalNotif>>

    fun getListNotif(
        token: String
    ): Observable<ApiListResponse<ListNotif>>

    fun getOpenNotif(
        token: String,
        idNotifikasi: String
    ): Observable<ApiResponseArray>

    fun getListPesan(
        token: String
    ): Observable<ApiListResponse<Pesan>>

    fun getDetailPesan(
        token: String,
        idPesan: String
    ): Observable<ApiDataResponse<DetailPesan>>

    fun getListArtikel(
        token: String,
        perPage: Int,
        page: Int
    ): Observable<ApiDataResponse<DataArtikel>>

    fun getDetailArtikel(
        token: String,
        idPost: String
    ): Observable<ApiDataResponse<Artikel>>

    fun getAdds(
        token: String
    ): Observable<ApiListResponse<Adds>>

    fun getDeskripsiSkorTalent(token: String,tipe: String
    ): Observable<ApiDataResponse<DataSkor>>

    fun getDetailSkorTalent(token: String,id_sesi: String,id_kategori: String
    ): Observable<ApiDataResponse<DataDetailSkor>>

    fun dowloadReport(token: String): Observable<ApiResponseString>
    fun postLoginByGoogle(nama_user: String,email: String,token_google: String, id_google: String, tokenFcm: String):Observable<ApiDataResponse<Token>>
}