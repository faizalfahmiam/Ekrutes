package com.csdev.ekrutes.data.repository

import com.csdev.ekrutes.data.local.LocalSource
import com.csdev.ekrutes.data.model.*
import com.csdev.ekrutes.data.pref.PrefSource
import com.csdev.ekrutes.data.remote.RemoteSource
import com.csdev.ekrutes.utils.base.*
import io.reactivex.Observable
import okhttp3.MultipartBody
import okhttp3.RequestBody

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
class EkrutesRepository constructor(
    private val remote: RemoteSource,
    private val pref: PrefSource,
    private val local: LocalSource
) : EkrutesInterface {
    override fun getToken(): String? = pref.getToken()
    override fun setToken(token: String) = pref.setToken(token)
    override fun getName(): String? = pref.getName()
    override fun setName(name: String) = pref.setName(name)
    override fun getIsCompany(): Boolean = pref.getIsCompany()
    override fun setIsCompany(isCompany: Boolean) = pref.setIsCompany(isCompany)

    override fun getFoto(): String? = pref.getImgProfile()
    override fun setFoto(foto: String) = pref.setImgProfile(foto)
    override fun getReminder(): String? = pref.getReminder()
    override fun setReminder(reminder: String) = pref.setReminder(reminder)
    override fun getDate(): String? = pref.getDate()
    override fun setDate(date: String) = pref.setDate(date)

    override fun postLoginTalent(
        email: String,
        password: String,
        tokenFcm: String
    ): Observable<ApiDataResponse<Token>> = remote.postLoginTalent(email, password, tokenFcm)

    override fun postLupaPassword(email: String): Observable<ApiResponseArray> = remote.postLupaPassword(email)
    override fun postCekVersion(token: String, versiCode: Int): Observable<ApiDataResponse<Version>> = remote.postCekVersion(token, versiCode)

    override fun getHomeTalent(token: String): Observable<ApiDataResponse<Home>> =
        remote.getHomeTalent(token)

    override fun getJobTalent(token: String, page: Int, perPage: Int): Observable<ApiDataResponse<Job>> =
        remote.getJobTalent(token, page, perPage)

    override fun bookJobTalent(token: String, id_lwowongan: String): Observable<ApiResponseArray> =
        remote.bookJobTalent(token, id_lwowongan)

    override fun deleteBookJobTalent(
        token: String,
        id_lowongan: String
    ): Observable<ApiResponseArray> = remote.deleteBookJobTalent(token, id_lowongan)

    override fun searchJobTalent(
        token: String,
        nama_judul: String
    ): Observable<ApiDataResponse<Job>> = remote.searchJobTalent(token, nama_judul)

    override fun searchJobFilter(
        token: String,
        namaJudul: String,
        gajiDari: String,
        gajiSampai: String,
        idKota: String,
        pendidikan: String,
        page: Int,
        perPage: Int
    ): Observable<ApiDataResponse<Job>> = remote.searchJobFilter(token, namaJudul, gajiDari, gajiSampai, idKota, pendidikan, page, perPage)

    override fun getAllBahasa(token: String): Observable<ApiListResponse<Bahasa>> =
        remote.getAllBahasa(token)

    override fun addBahasa(
        token: String,
        idref: Int,
        lisan: Int,
        tulisan: Int
    ): Observable<ApiResponseArray> = remote.addBahasa(token, idref, tulisan, lisan)

    override fun getBahasaUser(token: String): Observable<ApiListResponse<BahasaUser>> =
        remote.getBahasaUser(token)

    override fun delBahasaTalent(token: String, id_user_bahasa: Int): Observable<ApiResponseArray> =
        remote.delBahasaTalent(token, id_user_bahasa)

    override fun getProgramStudi(token: String): Observable<ApiListResponse<ProgramStudi>> =
        remote.getProgramStudi(token)

    override fun getAllKeahlian(token: String): Observable<ApiListResponse<Keahlian>> =
        remote.getAllKeahlian(token)

    override fun addKeahlian(
        token: String,
        id_keahlian_ref: Int,
        score_keahlian: Int
    ): Observable<ApiResponseArray> = remote.addKeahlian(token, id_keahlian_ref, score_keahlian)

    override fun getKeahlianUser(token: String): Observable<ApiListResponse<KeahlianUser>> =
        remote.getKeahlianUser(token)

    override fun delKeahlianTalent(
        token: String,
        id_user_keahlian: Int
    ): Observable<ApiResponseArray> = remote.delKeahlianTalent(token, id_user_keahlian)

    override fun getProvinsi(token: String): Observable<ApiListResponse<ProvKot>> =
        remote.getProvinsi(token)

    override fun getKota(token: String, idprovinsi: Int): Observable<ApiListResponse<ProvKot>> =
        remote.getKota(token, idprovinsi)

    override fun getKecamatan(token: String, idkota: Int): Observable<ApiListResponse<ProvKot>> =
        remote.getKecamatan(token, idkota)

    override fun updateEkspektasiGaji(token: String, gaji: Int): Observable<ApiResponseArray> =
        remote.updateEkspektasiGaji(token, gaji)

    override fun updateEkspektasiLokasi(
        token: String,
        idprovinsi: Int,
        idkota: Int
    ): Observable<ApiResponseArray> = remote.updateEkspektasiLokasi(token, idprovinsi, idkota)

    override fun getEkspektasiTalent(token: String): Observable<ApiDataResponse<Ekspektasi>> =
        remote.getEkspektasiTalent(token)

    override fun delLokasiHarapan(
        token: String,
        id_user_lokasi_harapan: Int
    ): Observable<ApiResponseArray> = remote.delLokasiHarapan(token, id_user_lokasi_harapan)

    override fun uploadCv(
        token: String,
        file_cv: MultipartBody.Part
    ): Observable<ApiResponseArray> = remote.uploadCv(token, file_cv)!!

    override fun addPendidikan(
        token: String,
        idProgramStudiRef: String,
        namaInstitusi: String,
        jenjangPendidikan: String,
        tahunKelulusan: String,
        ipkDiperoleh: String
    ): Observable<ApiResponseArray> = remote.addPendidikan(
        token,
        idProgramStudiRef,
        namaInstitusi,
        jenjangPendidikan,
        tahunKelulusan,
        ipkDiperoleh
    )

    override fun getPengalaman(token: String): Observable<ApiListResponse<Pengalaman>> =
        remote.getPengalaman(token)

    override fun deletePengalaman(
        token: String,
        idUserPengalaman: String
    ): Observable<ApiResponseArray> = remote.deletePengalaman(token, idUserPengalaman)

    override fun getPendidikanTalent(token: String): Observable<ApiListResponse<Pendidikan>> =
        remote.getPendidikanTalent(token)

    override fun deletePendidikan(
        token: String,
        idUserPendidikan: String
    ): Observable<ApiResponseArray> = remote.deletePendidikan(token, idUserPendidikan)

    override fun getInfoPribadi(token: String): Observable<ApiDataResponse<InformasiPribadi>> =
        remote.getInfoPribadi(token)

    override fun getProfileTalent(token: String): Observable<ApiDataResponse<ProfileTalent>> =
        remote.getProfileTalent(token)

    override fun getDetailLowongan(
        token: String,
        id_lowongan: Int
    ): Observable<ApiDataResponse<Loker>> = remote.getDetailLowongan(token, id_lowongan)

    override fun getLevelStruktural(token: String): Observable<ApiListResponse<LevelStruktural>> =
        remote.getLevelStruktural(token)

    override fun getPosisi(token: String, namaPosisi: String): Observable<ApiListResponse<Posisi>> =
        remote.getPosisi(token, namaPosisi)

    override fun getPerusahaan(
        token: String,
        namaPerusahaan: String
    ): Observable<ApiListResponse<Perusahaan>> = remote.getPerusahaan(token, namaPerusahaan)

    override fun addPengalaman(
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
    ): Observable<ApiResponseArray> = remote.addPengalaman(
        token,
        idPerusahaan,
        namaPerusahaan,
        idPosisi,
        idStruktural,
        customJabatan,
        nominal,
        deskripsi,
        mulaiKekerja,
        berhentiBekerja,
        statusKerja
    )

    override fun getInfoLamaran(token: String): Observable<ApiDataResponse<infoLamaranUser>> =
        remote.getInfoLamaran(token)

    override fun postKirimLamaran(
        token: String,
        id_lowongan: Int,
        keterangan: String
    ): Observable<ApiResponseArray> = remote.postKirimLamaran(token, id_lowongan, keterangan)

    override fun getlistBookmark(token: String): Observable<ApiListResponse<Lowongan>> =
        remote.getlistBookmark(token)

    override fun getListWawancara(token: String): Observable<ApiListResponse<ListWawancara>> =
        remote.getListWawancara(token)

    override fun getListLamaran(token: String): Observable<ApiListResponse<ListLamaran>> =
        remote.getListLamaran(token)

    override fun postBatalkanLamaran(token: String, idApply: String): Observable<ApiResponseArray> =
        remote.postBatalkanLamaran(token, idApply)

    override fun postRegisterTalent(
        namaDepan: String,
        namaBelakang: String,
        noTelepon: String,
        email: String,
        password: String
    ): Observable<ApiResponseArray> =
        remote.postRegisterTalent(namaDepan, namaBelakang, noTelepon, email, password)

    override fun getDetailWawancara(
        token: String,
        idUndangan: String
    ): Observable<ApiDataResponse<DetailWawancara>> = remote.getDetailWawancara(token, idUndangan)

    override fun postResponseWawancara(
        token: String,
        idUndangan: String,
        kodeJawaban: String,
        keterangan: String,
        reschedule: String
    ): Observable<ApiResponseArray> =
        remote.postResponseWawancara(token, idUndangan, kodeJawaban, keterangan, reschedule)

    override fun updateInfoTalent(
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
    ): Observable<ApiResponseArray> = remote.updateInfoTalent(
        token,
        namaDepan,
        namaBelakang,
        tanggalLahir,
        alamatLengkap,
        email,
        noTelepon,
        idProvinsi,
        idKota,
        idKecamatan,
        jenisKelamin
    )

    override fun updatePengalamanTalent(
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
    ): Observable<ApiResponseArray> = remote.updatePengalamanTalent(
        token,
        idUserPengalaman,
        idPerusahaan,
        idPosisi,
        idStruktural,
        customJabatan,
        nominal,
        deskripsi,
        mulaiBekerja,
        berhentiBekerja,
        statusKerja,
        namaPerusahaan
    )

    override fun updatePendidikanTalent(
        token: String,
        idUserPendidikan: String,
        idProgramStudiRef: String,
        namaInstitusi: String,
        jenjangPendidikan: String,
        tahunKelulusan: String,
        ipkDiperoleh: String
    ): Observable<ApiResponseArray> = remote.updatePendidikanTalent(
        token,
        idUserPendidikan,
        idProgramStudiRef,
        namaInstitusi,
        jenjangPendidikan,
        tahunKelulusan,
        ipkDiperoleh
    )

    override fun updateKeahlianTalent(
        token: String,
        idUserKeahlian: String,
        idKeahlianRef: String,
        scoreKeahlian: String
    ): Observable<ApiResponseArray> =
        remote.updateKeahlianTalent(token, idUserKeahlian, idKeahlianRef, scoreKeahlian)

    override fun updateBahasaTalent(
        token: String,
        idUserBahasa: String,
        scoreLisan: String,
        scoreTulisan: String
    ): Observable<ApiResponseArray> =
        remote.updateBahasaTalent(token, idUserBahasa, scoreLisan, scoreTulisan)

    override fun postSesiTerbuka(
        token: String,
        kodeSesi: String
    ): Observable<ApiDataResponse<TesTerbuka>> = remote.postSesiTerbuka(token, kodeSesi)

    override fun getListBasicTest(token: String): Observable<ApiListResponse<BasicTes>> =
        remote.getListBasicTest(token)

    override fun postDetailTest(
        token: String,
        idSesi: String
    ): Observable<ApiDataResponse<DetailTes>> = remote.postDetailTest(token, idSesi)

    override fun getUndanganTest(token: String): Observable<ApiDataResponse<ResultUndanganTes>> =
        remote.getUndanganTest(token)

    override fun getHistoryTest(token: String): Observable<ApiDataResponse<ResultHistoryTes>> =
        remote.getHistoryTest(token)

    override fun postCaptureTest(
        token: String,
        idSesi: RequestBody,
        file_capture: MultipartBody.Part
    ): Observable<ApiResponseArray> = remote.postCaptureTest(token, idSesi, file_capture)

    override fun postUpdateFoto(
        token: String,
        url_foto: MultipartBody.Part
    ): Observable<ApiResponseArray> = remote.postUpdateFoto(token, url_foto)

    override fun getAuth(token: String): Observable<ApiDataResponse<Auth>> = remote.getAuth(token)
    override fun deleteCv(token: String): Observable<ApiResponseArray> = remote.deleteCv(token)
    override fun getListEvent(token: String): Observable<ApiListResponse<ListEvent>> = remote.getListEvent(token)

    override fun getDetailEvent(
        token: String,
        idEvent: String
    ): Observable<ApiDataResponse<DetailEvent>> = remote.getDetailEvent(token, idEvent)

    override fun getLowonganEvent(
        token: String,
        idEvent: String
    ): Observable<ApiListResponse<LowonganEvent>> = remote.getLowonganEvent(token, idEvent)

    override fun getTotalNotif(token: String): Observable<ApiDataResponse<TotalNotif>> = remote.getTotalNotif(token)

    override fun getListNotif(token: String): Observable<ApiListResponse<ListNotif>> = remote.getListNotif(token)

    override fun getOpenNotif(token: String, idNotifikasi: String): Observable<ApiResponseArray> = remote.getOpenNotif(token, idNotifikasi)

    override fun getListPesan(token: String): Observable<ApiListResponse<Pesan>> = remote.getListPesan(token)

    override fun getDetailPesan(
        token: String,
        idPesan: String
    ): Observable<ApiDataResponse<DetailPesan>> = remote.getDetailPesan(token, idPesan)

    override fun getListArtikel(token: String, perPage: Int, page: Int): Observable<ApiDataResponse<DataArtikel>> = remote.getListArtikel(token, perPage, page)

    override fun getDetailArtikel(
        token: String,
        idPost: String
    ): Observable<ApiDataResponse<Artikel>> = remote.getDetailArtikel(token, idPost)

    override fun getAdds(token: String): Observable<ApiListResponse<Adds>> = remote.getAdds(token)
    override fun getDeskripsiSkorTalent(
        token: String,
        tipe: String
    ): Observable<ApiDataResponse<DataSkor>>  = remote.getDeskripsiSkorTalent(token,tipe)

    override fun getDetailSkorTalent(
        token: String,
        id_sesi: String,
        id_kategori: String
    ): Observable<ApiDataResponse<DataDetailSkor>>  = remote.getDetailSkorTalent(token,id_sesi,id_kategori)

    override fun dowloadReport(token: String): Observable<ApiResponseString> = remote.dowloadReport(token)
    override fun postLoginByGoogle(
        nama_user: String,
        email: String,
        token_google: String,
        id_google: String,
        tokenFcm: String
    ): Observable<ApiDataResponse<Token>> = remote.postLoginByGoogle(nama_user, email, token_google, id_google, tokenFcm)

}