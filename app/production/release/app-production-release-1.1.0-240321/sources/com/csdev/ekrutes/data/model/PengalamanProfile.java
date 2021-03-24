package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class PengalamanProfile {
    @b("akhir_bekerja")
    private final String akhirBekerja;
    @b("deskripsi")
    private final String deskripsi;
    @b("id_user_pengalaman")
    private final String idUserPengalaman;
    @b("mulai_bekerja")
    private final String mulaiBekerja;
    @b("nama_perusahaan")
    private final String namaPerusahaan;
    @b("nominal")
    private final String nominal;
    @b("posisi_kerja")
    private final String posisiKerja;
    @b("status_kerja")
    private final String statusKerja;
    @b("url_logo")
    private final String urlLogo;

    public PengalamanProfile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        if (str == null) {
            i.f("idUserPengalaman");
            throw null;
        } else if (str2 == null) {
            i.f("deskripsi");
            throw null;
        } else if (str4 == null) {
            i.f("mulaiBekerja");
            throw null;
        } else if (str5 == null) {
            i.f("akhirBekerja");
            throw null;
        } else if (str6 == null) {
            i.f("statusKerja");
            throw null;
        } else if (str7 == null) {
            i.f("namaPerusahaan");
            throw null;
        } else if (str8 == null) {
            i.f("urlLogo");
            throw null;
        } else if (str9 != null) {
            this.idUserPengalaman = str;
            this.deskripsi = str2;
            this.nominal = str3;
            this.mulaiBekerja = str4;
            this.akhirBekerja = str5;
            this.statusKerja = str6;
            this.namaPerusahaan = str7;
            this.urlLogo = str8;
            this.posisiKerja = str9;
        } else {
            i.f("posisiKerja");
            throw null;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PengalamanProfile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, f fVar) {
        this(str, str2, (i & 4) != 0 ? null : str3, str4, str5, str6, str7, str8, str9);
    }

    public static /* synthetic */ PengalamanProfile copy$default(PengalamanProfile pengalamanProfile, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        return pengalamanProfile.copy((i & 1) != 0 ? pengalamanProfile.idUserPengalaman : str, (i & 2) != 0 ? pengalamanProfile.deskripsi : str2, (i & 4) != 0 ? pengalamanProfile.nominal : str3, (i & 8) != 0 ? pengalamanProfile.mulaiBekerja : str4, (i & 16) != 0 ? pengalamanProfile.akhirBekerja : str5, (i & 32) != 0 ? pengalamanProfile.statusKerja : str6, (i & 64) != 0 ? pengalamanProfile.namaPerusahaan : str7, (i & 128) != 0 ? pengalamanProfile.urlLogo : str8, (i & 256) != 0 ? pengalamanProfile.posisiKerja : str9);
    }

    public final String component1() {
        return this.idUserPengalaman;
    }

    public final String component2() {
        return this.deskripsi;
    }

    public final String component3() {
        return this.nominal;
    }

    public final String component4() {
        return this.mulaiBekerja;
    }

    public final String component5() {
        return this.akhirBekerja;
    }

    public final String component6() {
        return this.statusKerja;
    }

    public final String component7() {
        return this.namaPerusahaan;
    }

    public final String component8() {
        return this.urlLogo;
    }

    public final String component9() {
        return this.posisiKerja;
    }

    public final PengalamanProfile copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        if (str == null) {
            i.f("idUserPengalaman");
            throw null;
        } else if (str2 == null) {
            i.f("deskripsi");
            throw null;
        } else if (str4 == null) {
            i.f("mulaiBekerja");
            throw null;
        } else if (str5 == null) {
            i.f("akhirBekerja");
            throw null;
        } else if (str6 == null) {
            i.f("statusKerja");
            throw null;
        } else if (str7 == null) {
            i.f("namaPerusahaan");
            throw null;
        } else if (str8 == null) {
            i.f("urlLogo");
            throw null;
        } else if (str9 != null) {
            return new PengalamanProfile(str, str2, str3, str4, str5, str6, str7, str8, str9);
        } else {
            i.f("posisiKerja");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PengalamanProfile)) {
            return false;
        }
        PengalamanProfile pengalamanProfile = (PengalamanProfile) obj;
        return i.a(this.idUserPengalaman, pengalamanProfile.idUserPengalaman) && i.a(this.deskripsi, pengalamanProfile.deskripsi) && i.a(this.nominal, pengalamanProfile.nominal) && i.a(this.mulaiBekerja, pengalamanProfile.mulaiBekerja) && i.a(this.akhirBekerja, pengalamanProfile.akhirBekerja) && i.a(this.statusKerja, pengalamanProfile.statusKerja) && i.a(this.namaPerusahaan, pengalamanProfile.namaPerusahaan) && i.a(this.urlLogo, pengalamanProfile.urlLogo) && i.a(this.posisiKerja, pengalamanProfile.posisiKerja);
    }

    public final String getAkhirBekerja() {
        return this.akhirBekerja;
    }

    public final String getDeskripsi() {
        return this.deskripsi;
    }

    public final String getIdUserPengalaman() {
        return this.idUserPengalaman;
    }

    public final String getMulaiBekerja() {
        return this.mulaiBekerja;
    }

    public final String getNamaPerusahaan() {
        return this.namaPerusahaan;
    }

    public final String getNominal() {
        return this.nominal;
    }

    public final String getPosisiKerja() {
        return this.posisiKerja;
    }

    public final String getStatusKerja() {
        return this.statusKerja;
    }

    public final String getUrlLogo() {
        return this.urlLogo;
    }

    public int hashCode() {
        String str = this.idUserPengalaman;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.deskripsi;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.nominal;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.mulaiBekerja;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.akhirBekerja;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.statusKerja;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.namaPerusahaan;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.urlLogo;
        int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.posisiKerja;
        if (str9 != null) {
            i = str9.hashCode();
        }
        return hashCode8 + i;
    }

    public String toString() {
        StringBuilder s = a.s("PengalamanProfile(idUserPengalaman=");
        s.append(this.idUserPengalaman);
        s.append(", deskripsi=");
        s.append(this.deskripsi);
        s.append(", nominal=");
        s.append(this.nominal);
        s.append(", mulaiBekerja=");
        s.append(this.mulaiBekerja);
        s.append(", akhirBekerja=");
        s.append(this.akhirBekerja);
        s.append(", statusKerja=");
        s.append(this.statusKerja);
        s.append(", namaPerusahaan=");
        s.append(this.namaPerusahaan);
        s.append(", urlLogo=");
        s.append(this.urlLogo);
        s.append(", posisiKerja=");
        return a.l(s, this.posisiKerja, ")");
    }
}
