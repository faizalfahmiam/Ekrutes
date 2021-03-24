package com.csdev.ekrutes.data.model;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Loker {
    @b("alamat")
    private List<Alamat_> alamat;
    @b("applied")
    private Integer applied;
    @b("bahasa")
    private List<Bahasa_> bahasa;
    @b("bidang")
    private String bidang;
    @b("deskripsi")
    private String deskripsi;
    @b("deskripsi_perusahaan")
    private String deskripsiPerusahaan;
    @b("dress_code")
    private String dressCode;
    @b("email_perusahaan")
    private String emailPerusahaan;
    @b("gaji_dari")
    private Integer gajiDari;
    @b("gaji_sampai")
    private Integer gajiSampai;
    @b("gallery")
    private List<gallery> gallery;
    @b("header_perusahaan")
    private Object headerPerusahaan;
    @b("id_bookmark")
    private Integer idBookmark;
    @b("id_lowongan")
    private String idLowongan;
    @b("id_perusahaan")
    private Integer idPerusahaan;
    @b("id_apply")
    private Integer id_apply;
    @b("is_apply")
    private Integer isApply;
    @b("is_bookmark")
    private Integer isBookmark;
    @b("judul")
    private String judul;
    @b("kapasitas_perusahaan")
    private String kapasitasPerusahaan;
    @b("keahlian")
    private List<Keahlian_> keahlian;
    @b("kontak_perusahaan")
    private String kontakPerusahaan;
    @b("logo_perusahaan")
    private String logoPerusahaan;
    @b("minimum_pengalaman")
    private Integer minimumPengalaman;
    @b("nama_perusahaan")
    private String namaPerusahaan;
    @b("pendidikan")
    private List<Pendidikan_> pendidikan;
    @b("seniority")
    private String seniority;
    @b("situs_perusahaan")
    private String situsPerusahaan;
    @b("tanggal")
    private String tanggal;
    @b("tipe_pekerjaan")
    private String tipePekerjaan;
    @b("tunjangan")
    private List<Tunjangan> tunjangan;
    @b("is_show_gaji")
    private Integer visibiltyGaji;
    @b("workhour")
    private String workhour;

    public Loker() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 1, null);
    }

    public Loker(String str, String str2, String str3, String str4, Object obj, Integer num, String str5, String str6, String str7, String str8, String str9, String str10, Integer num2, Integer num3, Integer num4, String str11, Integer num5, Integer num6, Integer num7, Integer num8, String str12, String str13, String str14, String str15, String str16, Integer num9, Integer num10, List<Alamat_> list, List<Pendidikan_> list2, List<Keahlian_> list3, List<Bahasa_> list4, List<Tunjangan> list5, List<gallery> list6) {
        this.idLowongan = str;
        this.judul = str2;
        this.deskripsi = str3;
        this.logoPerusahaan = str4;
        this.headerPerusahaan = obj;
        this.idPerusahaan = num;
        this.namaPerusahaan = str5;
        this.emailPerusahaan = str6;
        this.kapasitasPerusahaan = str7;
        this.deskripsiPerusahaan = str8;
        this.kontakPerusahaan = str9;
        this.situsPerusahaan = str10;
        this.gajiDari = num2;
        this.gajiSampai = num3;
        this.visibiltyGaji = num4;
        this.tanggal = str11;
        this.isBookmark = num5;
        this.idBookmark = num6;
        this.isApply = num7;
        this.id_apply = num8;
        this.workhour = str12;
        this.tipePekerjaan = str13;
        this.seniority = str14;
        this.bidang = str15;
        this.dressCode = str16;
        this.minimumPengalaman = num9;
        this.applied = num10;
        this.alamat = list;
        this.pendidikan = list2;
        this.keahlian = list3;
        this.bahasa = list4;
        this.tunjangan = list5;
        this.gallery = list6;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Loker(String str, String str2, String str3, String str4, Object obj, Integer num, String str5, String str6, String str7, String str8, String str9, String str10, Integer num2, Integer num3, Integer num4, String str11, Integer num5, Integer num6, Integer num7, Integer num8, String str12, String str13, String str14, String str15, String str16, Integer num9, Integer num10, List list, List list2, List list3, List list4, List list5, List list6, int i, int i2, f fVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : obj, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : num2, (i & 8192) != 0 ? null : num3, (i & 16384) != 0 ? null : num4, (i & 32768) != 0 ? null : str11, (i & 65536) != 0 ? null : num5, (i & 131072) != 0 ? null : num6, (i & 262144) != 0 ? null : num7, (i & 524288) != 0 ? null : num8, (i & 1048576) != 0 ? null : str12, (i & 2097152) != 0 ? null : str13, (i & 4194304) != 0 ? null : str14, (i & 8388608) != 0 ? null : str15, (i & 16777216) != 0 ? null : str16, (i & 33554432) != 0 ? null : num9, (i & 67108864) != 0 ? null : num10, (i & 134217728) != 0 ? null : list, (i & 268435456) != 0 ? null : list2, (i & 536870912) != 0 ? null : list3, (i & 1073741824) != 0 ? null : list4, (i & RecyclerView.UNDEFINED_DURATION) != 0 ? null : list5, (i2 & 1) != 0 ? null : list6);
    }

    public static /* synthetic */ Loker copy$default(Loker loker, String str, String str2, String str3, String str4, Object obj, Integer num, String str5, String str6, String str7, String str8, String str9, String str10, Integer num2, Integer num3, Integer num4, String str11, Integer num5, Integer num6, Integer num7, Integer num8, String str12, String str13, String str14, String str15, String str16, Integer num9, Integer num10, List list, List list2, List list3, List list4, List list5, List list6, int i, int i2, Object obj2) {
        return loker.copy((i & 1) != 0 ? loker.idLowongan : str, (i & 2) != 0 ? loker.judul : str2, (i & 4) != 0 ? loker.deskripsi : str3, (i & 8) != 0 ? loker.logoPerusahaan : str4, (i & 16) != 0 ? loker.headerPerusahaan : obj, (i & 32) != 0 ? loker.idPerusahaan : num, (i & 64) != 0 ? loker.namaPerusahaan : str5, (i & 128) != 0 ? loker.emailPerusahaan : str6, (i & 256) != 0 ? loker.kapasitasPerusahaan : str7, (i & 512) != 0 ? loker.deskripsiPerusahaan : str8, (i & 1024) != 0 ? loker.kontakPerusahaan : str9, (i & 2048) != 0 ? loker.situsPerusahaan : str10, (i & 4096) != 0 ? loker.gajiDari : num2, (i & 8192) != 0 ? loker.gajiSampai : num3, (i & 16384) != 0 ? loker.visibiltyGaji : num4, (i & 32768) != 0 ? loker.tanggal : str11, (i & 65536) != 0 ? loker.isBookmark : num5, (i & 131072) != 0 ? loker.idBookmark : num6, (i & 262144) != 0 ? loker.isApply : num7, (i & 524288) != 0 ? loker.id_apply : num8, (i & 1048576) != 0 ? loker.workhour : str12, (i & 2097152) != 0 ? loker.tipePekerjaan : str13, (i & 4194304) != 0 ? loker.seniority : str14, (i & 8388608) != 0 ? loker.bidang : str15, (i & 16777216) != 0 ? loker.dressCode : str16, (i & 33554432) != 0 ? loker.minimumPengalaman : num9, (i & 67108864) != 0 ? loker.applied : num10, (i & 134217728) != 0 ? loker.alamat : list, (i & 268435456) != 0 ? loker.pendidikan : list2, (i & 536870912) != 0 ? loker.keahlian : list3, (i & 1073741824) != 0 ? loker.bahasa : list4, (i & RecyclerView.UNDEFINED_DURATION) != 0 ? loker.tunjangan : list5, (i2 & 1) != 0 ? loker.gallery : list6);
    }

    public final String component1() {
        return this.idLowongan;
    }

    public final String component10() {
        return this.deskripsiPerusahaan;
    }

    public final String component11() {
        return this.kontakPerusahaan;
    }

    public final String component12() {
        return this.situsPerusahaan;
    }

    public final Integer component13() {
        return this.gajiDari;
    }

    public final Integer component14() {
        return this.gajiSampai;
    }

    public final Integer component15() {
        return this.visibiltyGaji;
    }

    public final String component16() {
        return this.tanggal;
    }

    public final Integer component17() {
        return this.isBookmark;
    }

    public final Integer component18() {
        return this.idBookmark;
    }

    public final Integer component19() {
        return this.isApply;
    }

    public final String component2() {
        return this.judul;
    }

    public final Integer component20() {
        return this.id_apply;
    }

    public final String component21() {
        return this.workhour;
    }

    public final String component22() {
        return this.tipePekerjaan;
    }

    public final String component23() {
        return this.seniority;
    }

    public final String component24() {
        return this.bidang;
    }

    public final String component25() {
        return this.dressCode;
    }

    public final Integer component26() {
        return this.minimumPengalaman;
    }

    public final Integer component27() {
        return this.applied;
    }

    public final List<Alamat_> component28() {
        return this.alamat;
    }

    public final List<Pendidikan_> component29() {
        return this.pendidikan;
    }

    public final String component3() {
        return this.deskripsi;
    }

    public final List<Keahlian_> component30() {
        return this.keahlian;
    }

    public final List<Bahasa_> component31() {
        return this.bahasa;
    }

    public final List<Tunjangan> component32() {
        return this.tunjangan;
    }

    public final List<gallery> component33() {
        return this.gallery;
    }

    public final String component4() {
        return this.logoPerusahaan;
    }

    public final Object component5() {
        return this.headerPerusahaan;
    }

    public final Integer component6() {
        return this.idPerusahaan;
    }

    public final String component7() {
        return this.namaPerusahaan;
    }

    public final String component8() {
        return this.emailPerusahaan;
    }

    public final String component9() {
        return this.kapasitasPerusahaan;
    }

    public final Loker copy(String str, String str2, String str3, String str4, Object obj, Integer num, String str5, String str6, String str7, String str8, String str9, String str10, Integer num2, Integer num3, Integer num4, String str11, Integer num5, Integer num6, Integer num7, Integer num8, String str12, String str13, String str14, String str15, String str16, Integer num9, Integer num10, List<Alamat_> list, List<Pendidikan_> list2, List<Keahlian_> list3, List<Bahasa_> list4, List<Tunjangan> list5, List<gallery> list6) {
        return new Loker(str, str2, str3, str4, obj, num, str5, str6, str7, str8, str9, str10, num2, num3, num4, str11, num5, num6, num7, num8, str12, str13, str14, str15, str16, num9, num10, list, list2, list3, list4, list5, list6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Loker)) {
            return false;
        }
        Loker loker = (Loker) obj;
        return i.a(this.idLowongan, loker.idLowongan) && i.a(this.judul, loker.judul) && i.a(this.deskripsi, loker.deskripsi) && i.a(this.logoPerusahaan, loker.logoPerusahaan) && i.a(this.headerPerusahaan, loker.headerPerusahaan) && i.a(this.idPerusahaan, loker.idPerusahaan) && i.a(this.namaPerusahaan, loker.namaPerusahaan) && i.a(this.emailPerusahaan, loker.emailPerusahaan) && i.a(this.kapasitasPerusahaan, loker.kapasitasPerusahaan) && i.a(this.deskripsiPerusahaan, loker.deskripsiPerusahaan) && i.a(this.kontakPerusahaan, loker.kontakPerusahaan) && i.a(this.situsPerusahaan, loker.situsPerusahaan) && i.a(this.gajiDari, loker.gajiDari) && i.a(this.gajiSampai, loker.gajiSampai) && i.a(this.visibiltyGaji, loker.visibiltyGaji) && i.a(this.tanggal, loker.tanggal) && i.a(this.isBookmark, loker.isBookmark) && i.a(this.idBookmark, loker.idBookmark) && i.a(this.isApply, loker.isApply) && i.a(this.id_apply, loker.id_apply) && i.a(this.workhour, loker.workhour) && i.a(this.tipePekerjaan, loker.tipePekerjaan) && i.a(this.seniority, loker.seniority) && i.a(this.bidang, loker.bidang) && i.a(this.dressCode, loker.dressCode) && i.a(this.minimumPengalaman, loker.minimumPengalaman) && i.a(this.applied, loker.applied) && i.a(this.alamat, loker.alamat) && i.a(this.pendidikan, loker.pendidikan) && i.a(this.keahlian, loker.keahlian) && i.a(this.bahasa, loker.bahasa) && i.a(this.tunjangan, loker.tunjangan) && i.a(this.gallery, loker.gallery);
    }

    public final List<Alamat_> getAlamat() {
        return this.alamat;
    }

    public final Integer getApplied() {
        return this.applied;
    }

    public final List<Bahasa_> getBahasa() {
        return this.bahasa;
    }

    public final String getBidang() {
        return this.bidang;
    }

    public final String getDeskripsi() {
        return this.deskripsi;
    }

    public final String getDeskripsiPerusahaan() {
        return this.deskripsiPerusahaan;
    }

    public final String getDressCode() {
        return this.dressCode;
    }

    public final String getEmailPerusahaan() {
        return this.emailPerusahaan;
    }

    public final Integer getGajiDari() {
        return this.gajiDari;
    }

    public final Integer getGajiSampai() {
        return this.gajiSampai;
    }

    public final List<gallery> getGallery() {
        return this.gallery;
    }

    public final Object getHeaderPerusahaan() {
        return this.headerPerusahaan;
    }

    public final Integer getIdBookmark() {
        return this.idBookmark;
    }

    public final String getIdLowongan() {
        return this.idLowongan;
    }

    public final Integer getIdPerusahaan() {
        return this.idPerusahaan;
    }

    public final Integer getId_apply() {
        return this.id_apply;
    }

    public final String getJudul() {
        return this.judul;
    }

    public final String getKapasitasPerusahaan() {
        return this.kapasitasPerusahaan;
    }

    public final List<Keahlian_> getKeahlian() {
        return this.keahlian;
    }

    public final String getKontakPerusahaan() {
        return this.kontakPerusahaan;
    }

    public final String getLogoPerusahaan() {
        return this.logoPerusahaan;
    }

    public final Integer getMinimumPengalaman() {
        return this.minimumPengalaman;
    }

    public final String getNamaPerusahaan() {
        return this.namaPerusahaan;
    }

    public final List<Pendidikan_> getPendidikan() {
        return this.pendidikan;
    }

    public final String getSeniority() {
        return this.seniority;
    }

    public final String getSitusPerusahaan() {
        return this.situsPerusahaan;
    }

    public final String getTanggal() {
        return this.tanggal;
    }

    public final String getTipePekerjaan() {
        return this.tipePekerjaan;
    }

    public final List<Tunjangan> getTunjangan() {
        return this.tunjangan;
    }

    public final Integer getVisibiltyGaji() {
        return this.visibiltyGaji;
    }

    public final String getWorkhour() {
        return this.workhour;
    }

    public int hashCode() {
        String str = this.idLowongan;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.judul;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.deskripsi;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.logoPerusahaan;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Object obj = this.headerPerusahaan;
        int hashCode5 = (hashCode4 + (obj != null ? obj.hashCode() : 0)) * 31;
        Integer num = this.idPerusahaan;
        int hashCode6 = (hashCode5 + (num != null ? num.hashCode() : 0)) * 31;
        String str5 = this.namaPerusahaan;
        int hashCode7 = (hashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.emailPerusahaan;
        int hashCode8 = (hashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.kapasitasPerusahaan;
        int hashCode9 = (hashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.deskripsiPerusahaan;
        int hashCode10 = (hashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.kontakPerusahaan;
        int hashCode11 = (hashCode10 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.situsPerusahaan;
        int hashCode12 = (hashCode11 + (str10 != null ? str10.hashCode() : 0)) * 31;
        Integer num2 = this.gajiDari;
        int hashCode13 = (hashCode12 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.gajiSampai;
        int hashCode14 = (hashCode13 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.visibiltyGaji;
        int hashCode15 = (hashCode14 + (num4 != null ? num4.hashCode() : 0)) * 31;
        String str11 = this.tanggal;
        int hashCode16 = (hashCode15 + (str11 != null ? str11.hashCode() : 0)) * 31;
        Integer num5 = this.isBookmark;
        int hashCode17 = (hashCode16 + (num5 != null ? num5.hashCode() : 0)) * 31;
        Integer num6 = this.idBookmark;
        int hashCode18 = (hashCode17 + (num6 != null ? num6.hashCode() : 0)) * 31;
        Integer num7 = this.isApply;
        int hashCode19 = (hashCode18 + (num7 != null ? num7.hashCode() : 0)) * 31;
        Integer num8 = this.id_apply;
        int hashCode20 = (hashCode19 + (num8 != null ? num8.hashCode() : 0)) * 31;
        String str12 = this.workhour;
        int hashCode21 = (hashCode20 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.tipePekerjaan;
        int hashCode22 = (hashCode21 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.seniority;
        int hashCode23 = (hashCode22 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.bidang;
        int hashCode24 = (hashCode23 + (str15 != null ? str15.hashCode() : 0)) * 31;
        String str16 = this.dressCode;
        int hashCode25 = (hashCode24 + (str16 != null ? str16.hashCode() : 0)) * 31;
        Integer num9 = this.minimumPengalaman;
        int hashCode26 = (hashCode25 + (num9 != null ? num9.hashCode() : 0)) * 31;
        Integer num10 = this.applied;
        int hashCode27 = (hashCode26 + (num10 != null ? num10.hashCode() : 0)) * 31;
        List<Alamat_> list = this.alamat;
        int hashCode28 = (hashCode27 + (list != null ? list.hashCode() : 0)) * 31;
        List<Pendidikan_> list2 = this.pendidikan;
        int hashCode29 = (hashCode28 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<Keahlian_> list3 = this.keahlian;
        int hashCode30 = (hashCode29 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<Bahasa_> list4 = this.bahasa;
        int hashCode31 = (hashCode30 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List<Tunjangan> list5 = this.tunjangan;
        int hashCode32 = (hashCode31 + (list5 != null ? list5.hashCode() : 0)) * 31;
        List<gallery> list6 = this.gallery;
        if (list6 != null) {
            i = list6.hashCode();
        }
        return hashCode32 + i;
    }

    public final Integer isApply() {
        return this.isApply;
    }

    public final Integer isBookmark() {
        return this.isBookmark;
    }

    public final void setAlamat(List<Alamat_> list) {
        this.alamat = list;
    }

    public final void setApplied(Integer num) {
        this.applied = num;
    }

    public final void setApply(Integer num) {
        this.isApply = num;
    }

    public final void setBahasa(List<Bahasa_> list) {
        this.bahasa = list;
    }

    public final void setBidang(String str) {
        this.bidang = str;
    }

    public final void setBookmark(Integer num) {
        this.isBookmark = num;
    }

    public final void setDeskripsi(String str) {
        this.deskripsi = str;
    }

    public final void setDeskripsiPerusahaan(String str) {
        this.deskripsiPerusahaan = str;
    }

    public final void setDressCode(String str) {
        this.dressCode = str;
    }

    public final void setEmailPerusahaan(String str) {
        this.emailPerusahaan = str;
    }

    public final void setGajiDari(Integer num) {
        this.gajiDari = num;
    }

    public final void setGajiSampai(Integer num) {
        this.gajiSampai = num;
    }

    public final void setGallery(List<gallery> list) {
        this.gallery = list;
    }

    public final void setHeaderPerusahaan(Object obj) {
        this.headerPerusahaan = obj;
    }

    public final void setIdBookmark(Integer num) {
        this.idBookmark = num;
    }

    public final void setIdLowongan(String str) {
        this.idLowongan = str;
    }

    public final void setIdPerusahaan(Integer num) {
        this.idPerusahaan = num;
    }

    public final void setId_apply(Integer num) {
        this.id_apply = num;
    }

    public final void setJudul(String str) {
        this.judul = str;
    }

    public final void setKapasitasPerusahaan(String str) {
        this.kapasitasPerusahaan = str;
    }

    public final void setKeahlian(List<Keahlian_> list) {
        this.keahlian = list;
    }

    public final void setKontakPerusahaan(String str) {
        this.kontakPerusahaan = str;
    }

    public final void setLogoPerusahaan(String str) {
        this.logoPerusahaan = str;
    }

    public final void setMinimumPengalaman(Integer num) {
        this.minimumPengalaman = num;
    }

    public final void setNamaPerusahaan(String str) {
        this.namaPerusahaan = str;
    }

    public final void setPendidikan(List<Pendidikan_> list) {
        this.pendidikan = list;
    }

    public final void setSeniority(String str) {
        this.seniority = str;
    }

    public final void setSitusPerusahaan(String str) {
        this.situsPerusahaan = str;
    }

    public final void setTanggal(String str) {
        this.tanggal = str;
    }

    public final void setTipePekerjaan(String str) {
        this.tipePekerjaan = str;
    }

    public final void setTunjangan(List<Tunjangan> list) {
        this.tunjangan = list;
    }

    public final void setVisibiltyGaji(Integer num) {
        this.visibiltyGaji = num;
    }

    public final void setWorkhour(String str) {
        this.workhour = str;
    }

    public String toString() {
        StringBuilder s = a.s("Loker(idLowongan=");
        s.append(this.idLowongan);
        s.append(", judul=");
        s.append(this.judul);
        s.append(", deskripsi=");
        s.append(this.deskripsi);
        s.append(", logoPerusahaan=");
        s.append(this.logoPerusahaan);
        s.append(", headerPerusahaan=");
        s.append(this.headerPerusahaan);
        s.append(", idPerusahaan=");
        s.append(this.idPerusahaan);
        s.append(", namaPerusahaan=");
        s.append(this.namaPerusahaan);
        s.append(", emailPerusahaan=");
        s.append(this.emailPerusahaan);
        s.append(", kapasitasPerusahaan=");
        s.append(this.kapasitasPerusahaan);
        s.append(", deskripsiPerusahaan=");
        s.append(this.deskripsiPerusahaan);
        s.append(", kontakPerusahaan=");
        s.append(this.kontakPerusahaan);
        s.append(", situsPerusahaan=");
        s.append(this.situsPerusahaan);
        s.append(", gajiDari=");
        s.append(this.gajiDari);
        s.append(", gajiSampai=");
        s.append(this.gajiSampai);
        s.append(", visibiltyGaji=");
        s.append(this.visibiltyGaji);
        s.append(", tanggal=");
        s.append(this.tanggal);
        s.append(", isBookmark=");
        s.append(this.isBookmark);
        s.append(", idBookmark=");
        s.append(this.idBookmark);
        s.append(", isApply=");
        s.append(this.isApply);
        s.append(", id_apply=");
        s.append(this.id_apply);
        s.append(", workhour=");
        s.append(this.workhour);
        s.append(", tipePekerjaan=");
        s.append(this.tipePekerjaan);
        s.append(", seniority=");
        s.append(this.seniority);
        s.append(", bidang=");
        s.append(this.bidang);
        s.append(", dressCode=");
        s.append(this.dressCode);
        s.append(", minimumPengalaman=");
        s.append(this.minimumPengalaman);
        s.append(", applied=");
        s.append(this.applied);
        s.append(", alamat=");
        s.append(this.alamat);
        s.append(", pendidikan=");
        s.append(this.pendidikan);
        s.append(", keahlian=");
        s.append(this.keahlian);
        s.append(", bahasa=");
        s.append(this.bahasa);
        s.append(", tunjangan=");
        s.append(this.tunjangan);
        s.append(", gallery=");
        s.append(this.gallery);
        s.append(")");
        return s.toString();
    }
}
