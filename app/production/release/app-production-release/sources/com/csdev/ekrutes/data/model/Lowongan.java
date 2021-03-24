package com.csdev.ekrutes.data.model;

import java.util.List;
import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Lowongan {
    @b("alamat")
    private List<Alamat> alamat;
    @b("gaji_dari")
    private Integer gajiDari;
    @b("gaji_sampai")
    private Integer gajiSampai;
    @b("id_bookmark")
    private Integer idBookmark;
    @b("id_lowongan")
    private Integer idLowongan;
    @b("is_bookmark")
    private Integer isBookmark;
    @b("judul")
    private String judul;
    @b("url_logo")
    private Object logoPerusahaan;
    @b("nama_perusahaan")
    private String namaPerusahaan;
    @b("tanggal")
    private String tanggal;
    @b("visibility_gaji")
    private Integer visibilityGaji;

    public Lowongan() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public Lowongan(Integer num, String str, Object obj, String str2, List<Alamat> list, Integer num2, Integer num3, String str3, Integer num4, Integer num5, Integer num6) {
        this.idLowongan = num;
        this.judul = str;
        this.logoPerusahaan = obj;
        this.namaPerusahaan = str2;
        this.alamat = list;
        this.gajiDari = num2;
        this.gajiSampai = num3;
        this.tanggal = str3;
        this.isBookmark = num4;
        this.visibilityGaji = num5;
        this.idBookmark = num6;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Lowongan(Integer num, String str, Object obj, String str2, List list, Integer num2, Integer num3, String str3, Integer num4, Integer num5, Integer num6, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : num3, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : num4, (i & 512) != 0 ? null : num5, (i & 1024) == 0 ? num6 : null);
    }

    public static /* synthetic */ Lowongan copy$default(Lowongan lowongan, Integer num, String str, Object obj, String str2, List list, Integer num2, Integer num3, String str3, Integer num4, Integer num5, Integer num6, int i, Object obj2) {
        return lowongan.copy((i & 1) != 0 ? lowongan.idLowongan : num, (i & 2) != 0 ? lowongan.judul : str, (i & 4) != 0 ? lowongan.logoPerusahaan : obj, (i & 8) != 0 ? lowongan.namaPerusahaan : str2, (i & 16) != 0 ? lowongan.alamat : list, (i & 32) != 0 ? lowongan.gajiDari : num2, (i & 64) != 0 ? lowongan.gajiSampai : num3, (i & 128) != 0 ? lowongan.tanggal : str3, (i & 256) != 0 ? lowongan.isBookmark : num4, (i & 512) != 0 ? lowongan.visibilityGaji : num5, (i & 1024) != 0 ? lowongan.idBookmark : num6);
    }

    public final Integer component1() {
        return this.idLowongan;
    }

    public final Integer component10() {
        return this.visibilityGaji;
    }

    public final Integer component11() {
        return this.idBookmark;
    }

    public final String component2() {
        return this.judul;
    }

    public final Object component3() {
        return this.logoPerusahaan;
    }

    public final String component4() {
        return this.namaPerusahaan;
    }

    public final List<Alamat> component5() {
        return this.alamat;
    }

    public final Integer component6() {
        return this.gajiDari;
    }

    public final Integer component7() {
        return this.gajiSampai;
    }

    public final String component8() {
        return this.tanggal;
    }

    public final Integer component9() {
        return this.isBookmark;
    }

    public final Lowongan copy(Integer num, String str, Object obj, String str2, List<Alamat> list, Integer num2, Integer num3, String str3, Integer num4, Integer num5, Integer num6) {
        return new Lowongan(num, str, obj, str2, list, num2, num3, str3, num4, num5, num6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lowongan)) {
            return false;
        }
        Lowongan lowongan = (Lowongan) obj;
        return i.a(this.idLowongan, lowongan.idLowongan) && i.a(this.judul, lowongan.judul) && i.a(this.logoPerusahaan, lowongan.logoPerusahaan) && i.a(this.namaPerusahaan, lowongan.namaPerusahaan) && i.a(this.alamat, lowongan.alamat) && i.a(this.gajiDari, lowongan.gajiDari) && i.a(this.gajiSampai, lowongan.gajiSampai) && i.a(this.tanggal, lowongan.tanggal) && i.a(this.isBookmark, lowongan.isBookmark) && i.a(this.visibilityGaji, lowongan.visibilityGaji) && i.a(this.idBookmark, lowongan.idBookmark);
    }

    public final List<Alamat> getAlamat() {
        return this.alamat;
    }

    public final Integer getGajiDari() {
        return this.gajiDari;
    }

    public final Integer getGajiSampai() {
        return this.gajiSampai;
    }

    public final Integer getIdBookmark() {
        return this.idBookmark;
    }

    public final Integer getIdLowongan() {
        return this.idLowongan;
    }

    public final String getJudul() {
        return this.judul;
    }

    public final Object getLogoPerusahaan() {
        return this.logoPerusahaan;
    }

    public final String getNamaPerusahaan() {
        return this.namaPerusahaan;
    }

    public final String getTanggal() {
        return this.tanggal;
    }

    public final Integer getVisibilityGaji() {
        return this.visibilityGaji;
    }

    public int hashCode() {
        Integer num = this.idLowongan;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.judul;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        Object obj = this.logoPerusahaan;
        int hashCode3 = (hashCode2 + (obj != null ? obj.hashCode() : 0)) * 31;
        String str2 = this.namaPerusahaan;
        int hashCode4 = (hashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<Alamat> list = this.alamat;
        int hashCode5 = (hashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        Integer num2 = this.gajiDari;
        int hashCode6 = (hashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.gajiSampai;
        int hashCode7 = (hashCode6 + (num3 != null ? num3.hashCode() : 0)) * 31;
        String str3 = this.tanggal;
        int hashCode8 = (hashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num4 = this.isBookmark;
        int hashCode9 = (hashCode8 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.visibilityGaji;
        int hashCode10 = (hashCode9 + (num5 != null ? num5.hashCode() : 0)) * 31;
        Integer num6 = this.idBookmark;
        if (num6 != null) {
            i = num6.hashCode();
        }
        return hashCode10 + i;
    }

    public final Integer isBookmark() {
        return this.isBookmark;
    }

    public final void setAlamat(List<Alamat> list) {
        this.alamat = list;
    }

    public final void setBookmark(Integer num) {
        this.isBookmark = num;
    }

    public final void setGajiDari(Integer num) {
        this.gajiDari = num;
    }

    public final void setGajiSampai(Integer num) {
        this.gajiSampai = num;
    }

    public final void setIdBookmark(Integer num) {
        this.idBookmark = num;
    }

    public final void setIdLowongan(Integer num) {
        this.idLowongan = num;
    }

    public final void setJudul(String str) {
        this.judul = str;
    }

    public final void setLogoPerusahaan(Object obj) {
        this.logoPerusahaan = obj;
    }

    public final void setNamaPerusahaan(String str) {
        this.namaPerusahaan = str;
    }

    public final void setTanggal(String str) {
        this.tanggal = str;
    }

    public final void setVisibilityGaji(Integer num) {
        this.visibilityGaji = num;
    }

    public String toString() {
        StringBuilder s = a.s("Lowongan(idLowongan=");
        s.append(this.idLowongan);
        s.append(", judul=");
        s.append(this.judul);
        s.append(", logoPerusahaan=");
        s.append(this.logoPerusahaan);
        s.append(", namaPerusahaan=");
        s.append(this.namaPerusahaan);
        s.append(", alamat=");
        s.append(this.alamat);
        s.append(", gajiDari=");
        s.append(this.gajiDari);
        s.append(", gajiSampai=");
        s.append(this.gajiSampai);
        s.append(", tanggal=");
        s.append(this.tanggal);
        s.append(", isBookmark=");
        s.append(this.isBookmark);
        s.append(", visibilityGaji=");
        s.append(this.visibilityGaji);
        s.append(", idBookmark=");
        s.append(this.idBookmark);
        s.append(")");
        return s.toString();
    }
}
