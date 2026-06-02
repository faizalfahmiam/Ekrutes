package com.csdev.ekrutes.data.remote

import com.csdev.ekrutes.data.model.Artikel
import com.csdev.ekrutes.utils.base.ApiListResponse
import io.reactivex.Observable
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Header
import retrofit2.http.Query

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
class RemoteSource(private val remote: RemoteInterface) {
    fun postLoginTalent(email: String, password: String, tokenFcm: String) =
        remote.postLoginTalent(email, password, tokenFcm)

    fun getAuth(token: String) = remote.getAuth(token)
    fun postLupaPassword(email: String) = remote.postLupaPassword(email)
    fun getHomeTalent(token: String) = remote.getHomeTalent(token)
    fun getJobTalent(token: String, page: Int, perPage: Int) =
        remote.getJobTalent(token, page, perPage)

    fun bookJobTalent(token: String, id_lowongan: String) = remote.bookJobTalent(token, id_lowongan)
    fun deleteBookJobTalent(token: String, id_lowongan: String) =
        remote.deleteBookJobTalent(token, id_lowongan)

    fun searchJobTalent(token: String, nama_judul: String) =
        remote.searchJobTalent(token, nama_judul)

    fun searchJobFilter(
        token: String,
        namaJudul: String,
        gajiDari: String,
        gajiSampai: String,
        idKota: String,
        pendidikan: String,
        page: Int,
        perPage: Int
    ) = remote.searchJobFilter(token, namaJudul, gajiDari, gajiSampai, idKota, pendidikan, page, perPage)

    fun getAllBahasa(token: String) = remote.getAllBahasa(token)
    fun addBahasa(token: String, idref: Int, lisan: Int, tulisan: Int) =
        remote.addBahasa(token, idref, lisan, tulisan)

    fun getBahasaUser(token: String) = remote.getBahasaUser(token)
    fun delBahasaTalent(token: String, id_user_bahasa: Int) =
        remote.delBahasaTalent(token, id_user_bahasa)

    fun getProgramStudi(token: String) = remote.getProgramStudi(token)
    fun getAllKeahlian(token: String) = remote.getAllKeahlian(token)
    fun addKeahlian(token: String, id_keahlian_ref: Int, score_keahlian: Int) =
        remote.addKeahlian(token, id_keahlian_ref, score_keahlian)

    fun getKeahlianUser(token: String) = remote.getKeahlianUser(token)
    fun delKeahlianTalent(token: String, id_user_keahlian: Int) =
        remote.delKeahlianTalent(token, id_user_keahlian)

    fun getProvinsi(token: String) = remote.getProvinsi(token)
    fun getKota(token: String, idprovinsi: Int) = remote.getKota(token, idprovinsi)
    fun getKecamatan(token: String, idkota: Int) = remote.getKecamatan(token, idkota)
    fun updateEkspektasiGaji(token: String, gaji: Int) = remote.updateEkspektasiGaji(token, gaji)
    fun updateEkspektasiLokasi(token: String, idprovinsi: Int, idkota: Int) =
        remote.updateEkspektasiLokasi(token, idprovinsi, idkota)

    fun getEkspektasiTalent(token: String) = remote.getEkspektasiTalent(token)
    fun delLokasiHarapan(token: String, id_user_lokasi_harapan: Int) =
        remote.delLokasiHarapan(token, id_user_lokasi_harapan)

    fun uploadCv(token: String, file_cv: MultipartBody.Part) = remote.uploadCv(token, file_cv)
    fun deleteCv(token: String) = remote.deleteCv(token)
    fun addPendidikan(
        token: String,
        idProgramStudiRef: String,
        namaInstitusi: String,
        jenjangPendidikan: String,
        tahunKelulusan: String,
        ipkDiperoleh: String
    ) = remote.addPendidikan(
        token,
        idProgramStudiRef,
        namaInstitusi,
        jenjangPendidikan,
        tahunKelulusan,
        ipkDiperoleh
    )

    fun getPengalaman(token: String) = remote.getPengalaman(token)
    fun getPendidikanTalent(token: String) = remote.getPendidikanTalent(token)
    fun deletePengalaman(token: String, idUserPengalaman: String) =
        remote.deletePengalaman(token, idUserPengalaman)

    fun deletePendidikan(token: String, idUserPendidikan: String) =
        remote.deletePendidikan(token, idUserPendidikan)

    fun getInfoPribadi(token: String) = remote.getInfoPribadi(token)
    fun getProfileTalent(token: String) = remote.getProfileTalent(token)
    fun getDetailLowongan(token: String, id_lowongan: Int) =
        remote.getDetailLowongan(token, id_lowongan)

    fun getLevelStruktural(token: String) = remote.getLevelStruktural(token)
    fun getPosisi(token: String, namaPosisi: String) = remote.getPosisi(token, namaPosisi)
    fun getPerusahaan(token: String, namaPerusahaan: String) =
        remote.getPerusahaan(token, namaPerusahaan)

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
    ) = remote.addPengalaman(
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

    fun getInfoLamaran(token: String) = remote.getInfoLamaran(token)
    fun postKirimLamaran(token: String, idLowongan: Int, keterangan: String) =
        remote.postKirimLamaran(token, idLowongan, keterangan)

    fun getlistBookmark(token: String) = remote.getlistBookmark(token)
    fun getListWawancara(token: String) = remote.getListWawancara(token)
    fun getListLamaran(token: String) = remote.getListLamaran(token)
    fun postBatalkanLamaran(token: String, idApply: String) =
        remote.postBatalkanLamaran(token, idApply)

    fun postRegisterTalent(
        namaDepan: String,
        namaBelakang: String,
        noTelepon: String,
        email: String,
        password: String
    ) = remote.postRegisterTalent(namaDepan, namaBelakang, noTelepon, email, password)

    fun getDetailWawancara(
        token: String,
        idUndangan: String
    ) = remote.getDetailWawancara(token, idUndangan)

    fun postResponseWawancara(
        token: String,
        idUndangan: String,
        kodeJawaban: String,
        keterangan: String,
        reschedule: String
    ) = remote.postResponseWawancara(token, idUndangan, kodeJawaban, keterangan, reschedule)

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
    ) = remote.updateInfoTalent(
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
    ) = remote.updatePengalamanTalent(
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

    fun updatePendidikanTalent(
        token: String,
        idUserPendidikan: String,
        idProgramStudiRef: String,
        namaInstitusi: String,
        jenjangPendidikan: String,
        tahunKelulusan: String,
        ipkDiperoleh: String
    ) = remote.updatePendidikanTalent(
        token,
        idUserPendidikan,
        idProgramStudiRef,
        namaInstitusi,
        jenjangPendidikan,
        tahunKelulusan,
        ipkDiperoleh
    )

    fun updateKeahlianTalent(
        token: String,
        idUserKeahlian: String,
        idKeahlianRef: String,
        scoreKeahlian: String
    ) = remote.updateKeahlianTalent(token, idUserKeahlian, idKeahlianRef, scoreKeahlian)

    fun updateBahasaTalent(
        token: String,
        idUserBahasa: String,
        scoreLisan: String,
        scoreTulisan: String
    ) = remote.updateBahasaTalent(token, idUserBahasa, scoreLisan, scoreTulisan)

    fun postSesiTerbuka(
        token: String,
        kodeSesi: String
    ) = remote.postSesiTerbuka(token, kodeSesi)

    fun getListBasicTest(
        token: String
    ) = remote.getListBasicTest(token)

    fun postDetailTest(
        token: String,
        idSesi: String
    ) = remote.postDetailTest(token, idSesi)

    fun getUndanganTest(token: String) = remote.getUndanganTest(token)
    fun getHistoryTest(token: String) = remote.getHistoryTest(token)
    fun postCaptureTest(token: String, idSesi: RequestBody, file_capture: MultipartBody.Part) =
        remote.postCaptureTest(token, idSesi, file_capture)

    fun postUpdateFoto(
        token: String,
        url_foto: MultipartBody.Part
    ) = remote.postUpdateFoto(token, url_foto)

    fun postCekVersion(
        token: String,
        versiCode: Int
    ) = remote.postCekVersion(token, versiCode)

    fun getListEvent(
        token: String
    ) = remote.getListEvent(token)

    fun getDetailEvent(
        token: String,
        idEvent: String
    ) = remote.getDetailEvent(token, idEvent)

    fun getLowonganEvent(
        token: String,
        idEvent: String
    ) = remote.getLowonganEvent(token, idEvent)

    fun getTotalNotif(
        token: String
    ) = remote.getTotalNotif(token)

    fun getListNotif(
        token: String
    ) = remote.getListNotif(token)

    fun getOpenNotif(
        token: String,
        idNotifikasi: String
    ) = remote.getOpenNotif(token, idNotifikasi)

    fun getListPesan(
        token: String
    ) = remote.getListPesan(token)

    fun getDetailPesan(
        token: String,
        idPesan: String
    ) = remote.getDetailPesan(token, idPesan)

    fun getListArtikel(
        token: String,
        perPage: Int,
        page: Int
    ) = remote.getListArtikel(token, perPage, page)

    fun getDetailArtikel(
        token: String,
        idPost: String
    ) = remote.getDetailArtikel(token, idPost)

    fun getAdds(
        token: String
    ) = remote.getAdds(token)
    fun getDeskripsiSkorTalent(
        token: String,tipe: String
    ) = remote.getDeskripsiSkorTalent(token,tipe)
    fun getDetailSkorTalent(
        token: String,id_sesi: String,id_kategori:String
    ) = remote.getDetailSkorTalent(token,id_sesi,id_kategori)
    fun dowloadReport( token: String) = remote.dowloadReport(token)
    fun postLoginByGoogle(nama_user: String,email: String,token_google: String, id_google: String, tokenFcm: String) =
        remote.postLoginByGoole(nama_user, email, token_google, id_google, tokenFcm)
}