package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class infoLamaranUser {
    @b("cv")
    private String cv;
    @b("email")
    private String email;
    @b("gaji")
    private String gaji;
    @b("id_user")
    private Integer idUser;
    @b("jenis_kelamin")
    private Integer jenisKelamin;
    @b("nama_lengkap")
    private String namaLengkap;
    @b("notelpon")
    private String notelpon;
    @b("pendidikan")
    private String pendidikan;
    @b("pengalaman")
    private String pengalaman;
    @b("umur")
    private Integer umur;
    @b("url_foto_profile")
    private String urlFotoProfile;
    @b("url_foto_thumbnail")
    private String urlFotoThumbnail;

    public infoLamaranUser() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public infoLamaranUser(Integer num, String str, String str2, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.idUser = num;
        this.namaLengkap = str;
        this.email = str2;
        this.jenisKelamin = num2;
        this.umur = num3;
        this.notelpon = str3;
        this.pendidikan = str4;
        this.pengalaman = str5;
        this.gaji = str6;
        this.cv = str7;
        this.urlFotoThumbnail = str8;
        this.urlFotoProfile = str9;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ infoLamaranUser(Integer num, String str, String str2, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) == 0 ? str9 : null);
    }

    public static /* synthetic */ infoLamaranUser copy$default(infoLamaranUser infolamaranuser, Integer num, String str, String str2, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        return infolamaranuser.copy((i & 1) != 0 ? infolamaranuser.idUser : num, (i & 2) != 0 ? infolamaranuser.namaLengkap : str, (i & 4) != 0 ? infolamaranuser.email : str2, (i & 8) != 0 ? infolamaranuser.jenisKelamin : num2, (i & 16) != 0 ? infolamaranuser.umur : num3, (i & 32) != 0 ? infolamaranuser.notelpon : str3, (i & 64) != 0 ? infolamaranuser.pendidikan : str4, (i & 128) != 0 ? infolamaranuser.pengalaman : str5, (i & 256) != 0 ? infolamaranuser.gaji : str6, (i & 512) != 0 ? infolamaranuser.cv : str7, (i & 1024) != 0 ? infolamaranuser.urlFotoThumbnail : str8, (i & 2048) != 0 ? infolamaranuser.urlFotoProfile : str9);
    }

    public final Integer component1() {
        return this.idUser;
    }

    public final String component10() {
        return this.cv;
    }

    public final String component11() {
        return this.urlFotoThumbnail;
    }

    public final String component12() {
        return this.urlFotoProfile;
    }

    public final String component2() {
        return this.namaLengkap;
    }

    public final String component3() {
        return this.email;
    }

    public final Integer component4() {
        return this.jenisKelamin;
    }

    public final Integer component5() {
        return this.umur;
    }

    public final String component6() {
        return this.notelpon;
    }

    public final String component7() {
        return this.pendidikan;
    }

    public final String component8() {
        return this.pengalaman;
    }

    public final String component9() {
        return this.gaji;
    }

    public final infoLamaranUser copy(Integer num, String str, String str2, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        return new infoLamaranUser(num, str, str2, num2, num3, str3, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof infoLamaranUser)) {
            return false;
        }
        infoLamaranUser infolamaranuser = (infoLamaranUser) obj;
        return i.a(this.idUser, infolamaranuser.idUser) && i.a(this.namaLengkap, infolamaranuser.namaLengkap) && i.a(this.email, infolamaranuser.email) && i.a(this.jenisKelamin, infolamaranuser.jenisKelamin) && i.a(this.umur, infolamaranuser.umur) && i.a(this.notelpon, infolamaranuser.notelpon) && i.a(this.pendidikan, infolamaranuser.pendidikan) && i.a(this.pengalaman, infolamaranuser.pengalaman) && i.a(this.gaji, infolamaranuser.gaji) && i.a(this.cv, infolamaranuser.cv) && i.a(this.urlFotoThumbnail, infolamaranuser.urlFotoThumbnail) && i.a(this.urlFotoProfile, infolamaranuser.urlFotoProfile);
    }

    public final String getCv() {
        return this.cv;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getGaji() {
        return this.gaji;
    }

    public final Integer getIdUser() {
        return this.idUser;
    }

    public final Integer getJenisKelamin() {
        return this.jenisKelamin;
    }

    public final String getNamaLengkap() {
        return this.namaLengkap;
    }

    public final String getNotelpon() {
        return this.notelpon;
    }

    public final String getPendidikan() {
        return this.pendidikan;
    }

    public final String getPengalaman() {
        return this.pengalaman;
    }

    public final Integer getUmur() {
        return this.umur;
    }

    public final String getUrlFotoProfile() {
        return this.urlFotoProfile;
    }

    public final String getUrlFotoThumbnail() {
        return this.urlFotoThumbnail;
    }

    public int hashCode() {
        Integer num = this.idUser;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.namaLengkap;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.email;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num2 = this.jenisKelamin;
        int hashCode4 = (hashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.umur;
        int hashCode5 = (hashCode4 + (num3 != null ? num3.hashCode() : 0)) * 31;
        String str3 = this.notelpon;
        int hashCode6 = (hashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.pendidikan;
        int hashCode7 = (hashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.pengalaman;
        int hashCode8 = (hashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.gaji;
        int hashCode9 = (hashCode8 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.cv;
        int hashCode10 = (hashCode9 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.urlFotoThumbnail;
        int hashCode11 = (hashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.urlFotoProfile;
        if (str9 != null) {
            i = str9.hashCode();
        }
        return hashCode11 + i;
    }

    public final void setCv(String str) {
        this.cv = str;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final void setGaji(String str) {
        this.gaji = str;
    }

    public final void setIdUser(Integer num) {
        this.idUser = num;
    }

    public final void setJenisKelamin(Integer num) {
        this.jenisKelamin = num;
    }

    public final void setNamaLengkap(String str) {
        this.namaLengkap = str;
    }

    public final void setNotelpon(String str) {
        this.notelpon = str;
    }

    public final void setPendidikan(String str) {
        this.pendidikan = str;
    }

    public final void setPengalaman(String str) {
        this.pengalaman = str;
    }

    public final void setUmur(Integer num) {
        this.umur = num;
    }

    public final void setUrlFotoProfile(String str) {
        this.urlFotoProfile = str;
    }

    public final void setUrlFotoThumbnail(String str) {
        this.urlFotoThumbnail = str;
    }

    public String toString() {
        StringBuilder s = a.s("infoLamaranUser(idUser=");
        s.append(this.idUser);
        s.append(", namaLengkap=");
        s.append(this.namaLengkap);
        s.append(", email=");
        s.append(this.email);
        s.append(", jenisKelamin=");
        s.append(this.jenisKelamin);
        s.append(", umur=");
        s.append(this.umur);
        s.append(", notelpon=");
        s.append(this.notelpon);
        s.append(", pendidikan=");
        s.append(this.pendidikan);
        s.append(", pengalaman=");
        s.append(this.pengalaman);
        s.append(", gaji=");
        s.append(this.gaji);
        s.append(", cv=");
        s.append(this.cv);
        s.append(", urlFotoThumbnail=");
        s.append(this.urlFotoThumbnail);
        s.append(", urlFotoProfile=");
        return a.l(s, this.urlFotoProfile, ")");
    }
}
