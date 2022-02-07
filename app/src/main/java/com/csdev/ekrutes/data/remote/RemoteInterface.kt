package com.csdev.ekrutes.data.remote

import com.csdev.ekrutes.data.model.*
import com.csdev.ekrutes.data.model.education.Siswa
import com.csdev.ekrutes.data.remote.RemoteEndPoint.ENDPOINT_LOGIN
import com.csdev.ekrutes.data.remote.RemoteEndPoint.TALENT
import com.csdev.ekrutes.utils.base.*
import io.reactivex.Observable
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.*


/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
interface RemoteInterface {
    @FormUrlEncoded
    @POST(TALENT+ENDPOINT_LOGIN)
    fun postLoginTalent(
        @Field("email") email: String,
        @Field("password") password: String,
        @Field("token_fcm") tokenFcm: String
    ): Observable<ApiDataResponse<Token>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_AUTH)
    fun getAuth(
        @Header("Authorization") token: String
    ): Observable<ApiDataResponse<Auth>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_CEKVERSION)
    fun postCekVersion(
        @Header("Authorization") token: String,
        @Field("versi_code") versiCode: Int
    ): Observable<ApiDataResponse<Version>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_REGISTER_TALENT)
    fun postRegisterTalent(
        @Field("nama_depan") namaDepan: String,
        @Field("nama_belakang") namaBelakang: String,
        @Field("no_telepon") noTelepon: String,
        @Field("email") email: String,
        @Field("password") password: String
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_LUPA_PASSWORD)
    fun postLupaPassword(
        @Field("email") email: String
    ): Observable<ApiResponseArray>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_HOME_TALENT)
    fun getHomeTalent(@Header("Authorization") token: String): Observable<ApiDataResponse<Home>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_JOB_TALENT)
    fun getJobTalent(@Header("Authorization") token: String,
                     @Query("page") page: Int,
                     @Query("per_page") perPage: Int): Observable<ApiDataResponse<Job>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_BOOKMARK_JOB_TALENT)
    fun bookJobTalent(
        @Header("Authorization") token: String,
        @Field("id_lowongan") id_lowongan: String
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_DELETE_BOOKMARK_JOB_TALENT)
    fun deleteBookJobTalent(
        @Header("Authorization") token: String,
        @Field("id_lowongan") id_lowongan: String
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_SEARCH_JOB_TALENT)
    fun searchJobTalent(
        @Header("Authorization") token: String,
        @Field("nama_judul") nama_judul: String
    ): Observable<ApiDataResponse<Job>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_SEARCH_JOB_TALENT)
    fun searchJobFilter(
        @Header("Authorization") token: String,
        @Field("nama_judul") namaJudul: String,
        @Field("gaji_dari") gajiDari: String,
        @Field("gaji_sampai") gajiSampai: String,
        @Field("id_kota") idKota: String,
        @Field("pendidikan") pendidikan: String,
        @Field("page") page: Int,
        @Field("per_page") perPage: Int
    ): Observable<ApiDataResponse<Job>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_ALL_BAHASA_TALENT)
    fun getAllBahasa(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<Bahasa>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_BAHASA_TALENT)
    fun getBahasaUser(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<BahasaUser>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_ADD_BAHASA_TALENT)
    fun addBahasa(
        @Header("Authorization") token: String,
        @Field("id_bahasa_ref") idRef: Int,
        @Field("score_lisan") lisan: Int,
        @Field("score_tulisan") tulisan: Int
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_DEL_BAHASA_TALENT)
    fun delBahasaTalent(
        @Header("Authorization") token: String,
        @Field("id_user_bahasa") id_user_bahasa: Int
    ): Observable<ApiResponseArray>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_ALL_PROGRAM_STUDI)
    fun getProgramStudi(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<ProgramStudi>>

    //
    @GET(TALENT+RemoteEndPoint.ENDPOINT_ALL_KEAHLIAN_TALENT)
    fun getAllKeahlian(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<Keahlian>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_KEAHLIAN_TALENT)
    fun getKeahlianUser(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<KeahlianUser>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_ADD_KEAHLIAN_TALENT)
    fun addKeahlian(
        @Header("Authorization") token: String,
        @Field("id_keahlian_ref") idRef: Int,
        @Field("score_keahlian") lisan: Int
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_DEL_KEAHLIAN_TALENT)
    fun delKeahlianTalent(
        @Header("Authorization") token: String,
        @Field("id_user_keahlian") id_user_keahlian: Int
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_ADD_PENDIDIKAN)
    fun addPendidikan(
        @Header("Authorization") token: String,
        @Field("id_program_studi_ref") idProgramStudiRef: String,
        @Field("nama_institusi") namaInstitusi: String,
        @Field("jenjang_pendidikan") jenjangPendidikan: String,
        @Field("tahun_kelulusan") tahunKelulusan: String,
        @Field("ipk_diperoleh") ipkDiperoleh: String
    ): Observable<ApiResponseArray>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_PENDIDIKAN_TALENT)
    fun getPendidikanTalent(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<Pendidikan>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_DEL_PENDIDIKAN)
    fun deletePendidikan(
        @Header("Authorization") token: String,
        @Field("id_user_pendidikan") idUserPendidikan: String
    ): Observable<ApiResponseArray>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_EKSPEKTASI_TALENT)
    fun getEkspektasiTalent(
        @Header("Authorization") token: String
    ): Observable<ApiDataResponse<Ekspektasi>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_PROVINSI)
    fun getProvinsi(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<ProvKot>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_KOTA)
    fun getKota(
        @Header("Authorization") token: String,
        @Query("id_provinsi") id_provinsi: Int
    ): Observable<ApiListResponse<ProvKot>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_KECAMATAN)
    fun getKecamatan(
        @Header("Authorization") token: String,
        @Query("id_kota") id_kota: Int
    ): Observable<ApiListResponse<ProvKot>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_UPDATE_EKSPEKTASI_TALENT)
    fun updateEkspektasiGaji(
        @Header("Authorization") token: String,
        @Field("nominal_gaji") gaji: Int
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_UPDATE_EKSPEKTASI_TALENT)
    fun updateEkspektasiLokasi(
        @Header("Authorization") token: String,
        @Field("id_provinsi") id_provinsi: Int,
        @Field("id_kota") id_kota: Int
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_DEL_LOKASI_HARAPAN)
    fun delLokasiHarapan(
        @Header("Authorization") token: String,
        @Field("id_user_lokasi_harapan") id_user_lokasi_harapan: Int
    ): Observable<ApiResponseArray>

    @Multipart
    @POST(TALENT+RemoteEndPoint.ENDPOINT_UPLOAD_CV)
    fun uploadCv(
        @Header("Authorization") token: String,
        @Part file_cv: MultipartBody.Part
    ): Observable<ApiResponseArray>?

    @GET(TALENT+RemoteEndPoint.ENDPOINT_DELETE_CV)
    fun deleteCv(
        @Header("Authorization") token: String
    ): Observable<ApiResponseArray>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_PENGALAMAN)
    fun getPengalaman(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<Pengalaman>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_ADD_PENGALAMAN)
    fun addPengalaman(
        @Header("Authorization") token: String,
        @Field("id_perusahaan") idPerusahaan: String,
        @Field("nama_perusahaan") namaPerusahaan: String,
        @Field("id_posisi") idPosisi: String,
        @Field("id_struktural") idStruktural: String,
        @Field("custom_jabatan") customJabatan: String,
        @Field("nominal") nominal: String,
        @Field("deskripsi") deskripsi: String,
        @Field("mulai_bekerja") mulaiKekerja: String,
        @Field("berhenti_bekerja") berhentiBekerja: String,
        @Field("status_kerja") statusKerja: String
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_DEL_PENGALAMAN)
    fun deletePengalaman(
        @Header("Authorization") token: String,
        @Field("id_user_pengalaman") idUserPengalaman: String
    ): Observable<ApiResponseArray>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_INFO_TALENT)
    fun getInfoPribadi(
        @Header("Authorization") token: String
    ): Observable<ApiDataResponse<InformasiPribadi>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_PROFILE_TALENT)
    fun getProfileTalent(
        @Header("Authorization") token: String
    ): Observable<ApiDataResponse<ProfileTalent>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_DETAIL_LOWONGAN)
    fun getDetailLowongan(
        @Header("Authorization") token: String,
        @Query("id_lowongan") id_lowongan: Int
    ): Observable<ApiDataResponse<Loker>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_LEVEL_STRUKTURAL)
    fun getLevelStruktural(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<LevelStruktural>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_POSISI)
    fun getPosisi(
        @Header("Authorization") token: String,
        @Query("nama_posisi") namaPosisi: String
    ): Observable<ApiListResponse<Posisi>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_PERUSAHAAN)
    fun getPerusahaan(
        @Header("Authorization") token: String,
        @Query("nama_perusahaan") namaPerusahaan: String
    ): Observable<ApiListResponse<Perusahaan>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_INFO_LAMARAN)
    fun getInfoLamaran(
        @Header("Authorization") token: String
    ): Observable<ApiDataResponse<infoLamaranUser>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_KIRIM_LAMARAN)
    fun postKirimLamaran(
        @Header("Authorization") token: String,
        @Field("id_lowongan") id_lowongan: Int,
        @Field("keterangan") keterangan: String
    ): Observable<ApiResponseArray>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_LIST_BOOKMARK)
    fun getlistBookmark(@Header("Authorization") token: String): Observable<ApiListResponse<Lowongan>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_LIST_WAWANCARA)
    fun getListWawancara(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<ListWawancara>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_LIST_LAMARAN)
    fun getListLamaran(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<ListLamaran>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_BATALKAN_LAMARAN)
    fun postBatalkanLamaran(
        @Header("Authorization") token: String,
        @Field("id_lowongan") idApply: String
    ): Observable<ApiResponseArray>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_DETAIL_WAWANCARA)
    fun getDetailWawancara(
        @Header("Authorization") token: String,
        @Query("id_undangan") idUndangan: String
    ): Observable<ApiDataResponse<DetailWawancara>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_RESPONSE_WAWANCARA)
    fun postResponseWawancara(
        @Header("Authorization") token: String,
        @Field("id_undangan") idUndangan: String,
        @Field("kode_jawaban") kodeJawaban: String,
        @Field("keterangan") keterangan: String,
        @Field("reschedule") reschedule: String
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_UPDATE_INFO_TALENT)
    fun updateInfoTalent(
        @Header("Authorization") token: String,
        @Field("nama_depan") namaDepan: String,
        @Field("nama_belakang") namaBelakang: String,
        @Field("tanggal_lahir") tanggalLahir: String,
        @Field("alamat_lengkap") alamatLengkap: String,
        @Field("email") email: String,
        @Field("no_telepon") noTelepon: String,
        @Field("id_provinsi") idProvinsi: String,
        @Field("id_kota") idKota: String,
        @Field("id_kecamatan") idKecamatan: String,
        @Field("jenis_kelamin") jenisKelamin: String
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_UPDATE_PENGALAMAN)
    fun updatePengalamanTalent(
        @Header("Authorization") token: String,
        @Field("id_user_pengalaman") idUserPengalaman: String,
        @Field("id_perusahaan") idPerusahaan: String,
        @Field("id_posisi") idPosisi: String,
        @Field("id_struktural") idStruktural: String,
        @Field("custom_jabatan") customJabatan: String,
        @Field("nominal") nominal: String,
        @Field("deskripsi") deskripsi: String,
        @Field("mulai_bekerja") mulaiBekerja: String,
        @Field("berhenti_bekerja") berhentiBekerja: String,
        @Field("status_kerja") statusKerja: String,
        @Field("nama_perusahaan") namaPerusahaan: String
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_UPDATE_PENDIDIKAN)
    fun updatePendidikanTalent(
        @Header("Authorization") token: String,
        @Field("id_user_pendidikan") idUserPendidikan: String,
        @Field("id_program_studi_ref") idProgramStudiRef: String,
        @Field("nama_institusi") namaInstitusi: String,
        @Field("jenjang_pendidikan") jenjangPendidikan: String,
        @Field("tahun_kelulusan") tahunKelulusan: String,
        @Field("ipk_diperoleh") ipkDiperoleh: String
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_UPDATE_KEAHLIAN)
    fun updateKeahlianTalent(
        @Header("Authorization") token: String,
        @Field("id_user_keahlian") idUserKeahlian: String,
        @Field("id_keahlian_ref") idKeahlianRef: String,
        @Field("score_keahlian") scoreKeahlian: String
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_UPDATE_BAHASA)
    fun updateBahasaTalent(
        @Header("Authorization") token: String,
        @Field("id_user_bahasa") idUserBahasa: String,
        @Field("score_lisan") scoreLisan: String,
        @Field("score_tulisan") scoreTulisan: String
    ): Observable<ApiResponseArray>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_SESI_TERBUKA)
    fun postSesiTerbuka(
        @Header("Authorization") token: String,
        @Field("kode_sesi") kodeSesi: String
    ): Observable<ApiDataResponse<TesTerbuka>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_BASIC_TEST)
    fun getListBasicTest(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<BasicTes>>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_DETAIL_TEST)
    fun postDetailTest(
        @Header("Authorization") token: String,
        @Field("id_sesi") idSesi: String
    ): Observable<ApiDataResponse<DetailTes>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_UNDANGAN_TEST)
    fun getUndanganTest(
        @Header("Authorization") token: String
    ): Observable<ApiDataResponse<ResultUndanganTes>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_HISTORY_TEST)
    fun getHistoryTest(
        @Header("Authorization") token: String
    ): Observable<ApiDataResponse<ResultHistoryTes>>

    @Multipart
    @POST(TALENT+RemoteEndPoint.ENDPOINT_CAPTURE_TEST)
    fun postCaptureTest(
        @Header("Authorization") token: String,
        @Part("id_sesi") idSesi: RequestBody,
        @Part file_capture: MultipartBody.Part
    ): Observable<ApiResponseArray>

    @Multipart
    @POST(TALENT+RemoteEndPoint.ENDPOINT_UPDATE_FOTO)
    fun postUpdateFoto(
        @Header("Authorization") token: String,
        @Part url_foto: MultipartBody.Part
    ): Observable<ApiResponseArray>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_EVENT_LIST)
    fun getListEvent(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<ListEvent>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_EVENT_DETAIL)
    fun getDetailEvent(
        @Header("Authorization") token: String,
        @Query("id_event") idEvent: String
    ): Observable<ApiDataResponse<DetailEvent>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_EVENT_LOWONGAN)
    fun getLowonganEvent(
        @Header("Authorization") token: String,
        @Query("id_event") idEvent: String
    ): Observable<ApiListResponse<LowonganEvent>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_LIST_NOTIF)
    fun getListNotif(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<ListNotif>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_TOTAL_NOTIF)
    fun getTotalNotif(
        @Header("Authorization") token: String
    ): Observable<ApiDataResponse<TotalNotif>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_OPEN_NOTIF)
    fun getOpenNotif(
        @Header("Authorization") token: String,
        @Query("id_notifikasi") idNotifikasi: String
    ): Observable<ApiResponseArray>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_LIST_PESAN)
    fun getListPesan(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<Pesan>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_DETAIL_PESAN)
    fun getDetailPesan(
        @Header("Authorization") token: String,
        @Query("id_pesan") idPesan: String
    ): Observable<ApiDataResponse<DetailPesan>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_LIST_ARTIKEL)
    fun getListArtikel(
        @Header("Authorization") token: String,
        @Query("per_page") perPage: Int,
        @Query("page") page: Int
    ): Observable<ApiDataResponse<DataArtikel>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_DETAIL_ARTIKEL)
    fun getDetailArtikel(
        @Header("Authorization") token: String,
        @Query("id_post") idPost: String
    ): Observable<ApiDataResponse<Artikel>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_ADDS)
    fun getAdds(
        @Header("Authorization") token: String
    ): Observable<ApiListResponse<Adds>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_DESKRIPSI_SKOR_TALENT)
    fun getDeskripsiSkorTalent(
        @Header("Authorization") token: String,
        @Query("tipe") tipe: String
    ): Observable<ApiDataResponse<DataSkor>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_DETAIL_SKOR_TALENT)
    fun getDetailSkorTalent(
        @Header("Authorization") token: String,
        @Query("id_sesi_user") id_sesi: String,
        @Query("id_kategori") id_kategori: String
    ): Observable<ApiDataResponse<DataDetailSkor>>

    @GET(TALENT+RemoteEndPoint.ENDPOINT_DOWNLOAD_REPORT_TALENT)
    fun dowloadReport(
        @Header("Authorization") token: String
    ): Observable<ApiResponseString>

    @FormUrlEncoded
    @POST(TALENT+RemoteEndPoint.ENDPOINT_LOGIN_BY_GOOGLE)
    fun postLoginByGoole(
        @Field("nama_user") nama_user: String,
        @Field("email") email: String,
        @Field("token_google") token_google: String,
        @Field("id_google") id_google: String,
        @Field("token_fcm") tokenFcm: String
    ): Observable<ApiDataResponse<Token>>

    @FormUrlEncoded
    @POST(RemoteEndPoint.ENDPOINT_LOGIN_SISWA)
    fun postLoginSiswa(
        @Field("email") email: String,
        @Field("password") password: String
    ): Observable<ApiDataResponse<Token>>

    @GET(RemoteEndPoint.ENDPOINT_PROFILE_SISWA)
    fun getProfileSiswa(
        @Header("Authorization") token: String
    ): Observable<ApiDataResponse<Siswa>>

}