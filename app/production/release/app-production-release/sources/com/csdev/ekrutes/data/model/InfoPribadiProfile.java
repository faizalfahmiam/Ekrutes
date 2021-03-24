package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class InfoPribadiProfile {
    @b("alamat_lengkap")
    private final String alamatLengkap;
    @b("email")
    private final String email;
    @b("gaji_harapan")
    private final String gajiHarapan;
    @b("id_user")
    private final String idUser;
    @b("kode_pos")
    private final String kodePos;
    @b("lokasi_harapan")
    private final String lokasiHarapan;
    @b("nama_lengkap")
    private final String namaLengkap;
    @b("notelpon")
    private final String notelpon;
    @b("posisi")
    private final String posisi;
    @b("umur")
    private final String umur;
    @b("url_foto")
    private final String urlFotoProfile;
    @b("url_foto_thumbnail")
    private final String urlFotoThumbnail;

    public InfoPribadiProfile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        if (str == null) {
            i.f("idUser");
            throw null;
        } else if (str2 == null) {
            i.f("namaLengkap");
            throw null;
        } else if (str4 == null) {
            i.f("umur");
            throw null;
        } else if (str6 == null) {
            i.f("lokasiHarapan");
            throw null;
        } else if (str8 == null) {
            i.f("kodePos");
            throw null;
        } else if (str9 == null) {
            i.f("email");
            throw null;
        } else if (str10 == null) {
            i.f("notelpon");
            throw null;
        } else if (str11 == null) {
            i.f("urlFotoThumbnail");
            throw null;
        } else if (str12 != null) {
            this.idUser = str;
            this.namaLengkap = str2;
            this.posisi = str3;
            this.umur = str4;
            this.gajiHarapan = str5;
            this.lokasiHarapan = str6;
            this.alamatLengkap = str7;
            this.kodePos = str8;
            this.email = str9;
            this.notelpon = str10;
            this.urlFotoThumbnail = str11;
            this.urlFotoProfile = str12;
        } else {
            i.f("urlFotoProfile");
            throw null;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InfoPribadiProfile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, f fVar) {
        this(str, str2, (i & 4) != 0 ? null : str3, str4, (i & 16) != 0 ? null : str5, str6, (i & 64) != 0 ? null : str7, str8, str9, str10, str11, str12);
    }

    public static /* synthetic */ InfoPribadiProfile copy$default(InfoPribadiProfile infoPribadiProfile, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, Object obj) {
        return infoPribadiProfile.copy((i & 1) != 0 ? infoPribadiProfile.idUser : str, (i & 2) != 0 ? infoPribadiProfile.namaLengkap : str2, (i & 4) != 0 ? infoPribadiProfile.posisi : str3, (i & 8) != 0 ? infoPribadiProfile.umur : str4, (i & 16) != 0 ? infoPribadiProfile.gajiHarapan : str5, (i & 32) != 0 ? infoPribadiProfile.lokasiHarapan : str6, (i & 64) != 0 ? infoPribadiProfile.alamatLengkap : str7, (i & 128) != 0 ? infoPribadiProfile.kodePos : str8, (i & 256) != 0 ? infoPribadiProfile.email : str9, (i & 512) != 0 ? infoPribadiProfile.notelpon : str10, (i & 1024) != 0 ? infoPribadiProfile.urlFotoThumbnail : str11, (i & 2048) != 0 ? infoPribadiProfile.urlFotoProfile : str12);
    }

    public final String component1() {
        return this.idUser;
    }

    public final String component10() {
        return this.notelpon;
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
        return this.posisi;
    }

    public final String component4() {
        return this.umur;
    }

    public final String component5() {
        return this.gajiHarapan;
    }

    public final String component6() {
        return this.lokasiHarapan;
    }

    public final String component7() {
        return this.alamatLengkap;
    }

    public final String component8() {
        return this.kodePos;
    }

    public final String component9() {
        return this.email;
    }

    public final InfoPribadiProfile copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        if (str == null) {
            i.f("idUser");
            throw null;
        } else if (str2 == null) {
            i.f("namaLengkap");
            throw null;
        } else if (str4 == null) {
            i.f("umur");
            throw null;
        } else if (str6 == null) {
            i.f("lokasiHarapan");
            throw null;
        } else if (str8 == null) {
            i.f("kodePos");
            throw null;
        } else if (str9 == null) {
            i.f("email");
            throw null;
        } else if (str10 == null) {
            i.f("notelpon");
            throw null;
        } else if (str11 == null) {
            i.f("urlFotoThumbnail");
            throw null;
        } else if (str12 != null) {
            return new InfoPribadiProfile(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
        } else {
            i.f("urlFotoProfile");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfoPribadiProfile)) {
            return false;
        }
        InfoPribadiProfile infoPribadiProfile = (InfoPribadiProfile) obj;
        return i.a(this.idUser, infoPribadiProfile.idUser) && i.a(this.namaLengkap, infoPribadiProfile.namaLengkap) && i.a(this.posisi, infoPribadiProfile.posisi) && i.a(this.umur, infoPribadiProfile.umur) && i.a(this.gajiHarapan, infoPribadiProfile.gajiHarapan) && i.a(this.lokasiHarapan, infoPribadiProfile.lokasiHarapan) && i.a(this.alamatLengkap, infoPribadiProfile.alamatLengkap) && i.a(this.kodePos, infoPribadiProfile.kodePos) && i.a(this.email, infoPribadiProfile.email) && i.a(this.notelpon, infoPribadiProfile.notelpon) && i.a(this.urlFotoThumbnail, infoPribadiProfile.urlFotoThumbnail) && i.a(this.urlFotoProfile, infoPribadiProfile.urlFotoProfile);
    }

    public final String getAlamatLengkap() {
        return this.alamatLengkap;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getGajiHarapan() {
        return this.gajiHarapan;
    }

    public final String getIdUser() {
        return this.idUser;
    }

    public final String getKodePos() {
        return this.kodePos;
    }

    public final String getLokasiHarapan() {
        return this.lokasiHarapan;
    }

    public final String getNamaLengkap() {
        return this.namaLengkap;
    }

    public final String getNotelpon() {
        return this.notelpon;
    }

    public final String getPosisi() {
        return this.posisi;
    }

    public final String getUmur() {
        return this.umur;
    }

    public final String getUrlFotoProfile() {
        return this.urlFotoProfile;
    }

    public final String getUrlFotoThumbnail() {
        return this.urlFotoThumbnail;
    }

    public int hashCode() {
        String str = this.idUser;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaLengkap;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.posisi;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.umur;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.gajiHarapan;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.lokasiHarapan;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.alamatLengkap;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.kodePos;
        int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.email;
        int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.notelpon;
        int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.urlFotoThumbnail;
        int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.urlFotoProfile;
        if (str12 != null) {
            i = str12.hashCode();
        }
        return hashCode11 + i;
    }

    public String toString() {
        StringBuilder s = a.s("InfoPribadiProfile(idUser=");
        s.append(this.idUser);
        s.append(", namaLengkap=");
        s.append(this.namaLengkap);
        s.append(", posisi=");
        s.append(this.posisi);
        s.append(", umur=");
        s.append(this.umur);
        s.append(", gajiHarapan=");
        s.append(this.gajiHarapan);
        s.append(", lokasiHarapan=");
        s.append(this.lokasiHarapan);
        s.append(", alamatLengkap=");
        s.append(this.alamatLengkap);
        s.append(", kodePos=");
        s.append(this.kodePos);
        s.append(", email=");
        s.append(this.email);
        s.append(", notelpon=");
        s.append(this.notelpon);
        s.append(", urlFotoThumbnail=");
        s.append(this.urlFotoThumbnail);
        s.append(", urlFotoProfile=");
        return a.l(s, this.urlFotoProfile, ")");
    }
}
