package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.i;

public final class UndanganTes {
    @b("id_perusahaan")
    private final String idPerusahaan;
    @b("id_sesi")
    private final String idSesi;
    @b("judul")
    private final String judul;
    @b("nama_perusahaan")
    private final String namaPerusahaan;
    @b("status_tes")
    private final String statusTes;
    @b("url")
    private final String url;
    @b("waktu_diundang")
    private final String waktuDiundang;
    @b("waktu_mulai")
    private final String waktuMulai;
    @b("waktu_selesai")
    private final String waktuSelesai;

    public UndanganTes(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        if (str == null) {
            i.f("idSesi");
            throw null;
        } else if (str2 == null) {
            i.f("idPerusahaan");
            throw null;
        } else if (str3 == null) {
            i.f("namaPerusahaan");
            throw null;
        } else if (str4 == null) {
            i.f("judul");
            throw null;
        } else if (str5 == null) {
            i.f("waktuMulai");
            throw null;
        } else if (str6 == null) {
            i.f("waktuSelesai");
            throw null;
        } else if (str7 == null) {
            i.f("waktuDiundang");
            throw null;
        } else if (str8 == null) {
            i.f("statusTes");
            throw null;
        } else if (str9 != null) {
            this.idSesi = str;
            this.idPerusahaan = str2;
            this.namaPerusahaan = str3;
            this.judul = str4;
            this.waktuMulai = str5;
            this.waktuSelesai = str6;
            this.waktuDiundang = str7;
            this.statusTes = str8;
            this.url = str9;
        } else {
            i.f("url");
            throw null;
        }
    }

    public static /* synthetic */ UndanganTes copy$default(UndanganTes undanganTes, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        return undanganTes.copy((i & 1) != 0 ? undanganTes.idSesi : str, (i & 2) != 0 ? undanganTes.idPerusahaan : str2, (i & 4) != 0 ? undanganTes.namaPerusahaan : str3, (i & 8) != 0 ? undanganTes.judul : str4, (i & 16) != 0 ? undanganTes.waktuMulai : str5, (i & 32) != 0 ? undanganTes.waktuSelesai : str6, (i & 64) != 0 ? undanganTes.waktuDiundang : str7, (i & 128) != 0 ? undanganTes.statusTes : str8, (i & 256) != 0 ? undanganTes.url : str9);
    }

    public final String component1() {
        return this.idSesi;
    }

    public final String component2() {
        return this.idPerusahaan;
    }

    public final String component3() {
        return this.namaPerusahaan;
    }

    public final String component4() {
        return this.judul;
    }

    public final String component5() {
        return this.waktuMulai;
    }

    public final String component6() {
        return this.waktuSelesai;
    }

    public final String component7() {
        return this.waktuDiundang;
    }

    public final String component8() {
        return this.statusTes;
    }

    public final String component9() {
        return this.url;
    }

    public final UndanganTes copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        if (str == null) {
            i.f("idSesi");
            throw null;
        } else if (str2 == null) {
            i.f("idPerusahaan");
            throw null;
        } else if (str3 == null) {
            i.f("namaPerusahaan");
            throw null;
        } else if (str4 == null) {
            i.f("judul");
            throw null;
        } else if (str5 == null) {
            i.f("waktuMulai");
            throw null;
        } else if (str6 == null) {
            i.f("waktuSelesai");
            throw null;
        } else if (str7 == null) {
            i.f("waktuDiundang");
            throw null;
        } else if (str8 == null) {
            i.f("statusTes");
            throw null;
        } else if (str9 != null) {
            return new UndanganTes(str, str2, str3, str4, str5, str6, str7, str8, str9);
        } else {
            i.f("url");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UndanganTes)) {
            return false;
        }
        UndanganTes undanganTes = (UndanganTes) obj;
        return i.a(this.idSesi, undanganTes.idSesi) && i.a(this.idPerusahaan, undanganTes.idPerusahaan) && i.a(this.namaPerusahaan, undanganTes.namaPerusahaan) && i.a(this.judul, undanganTes.judul) && i.a(this.waktuMulai, undanganTes.waktuMulai) && i.a(this.waktuSelesai, undanganTes.waktuSelesai) && i.a(this.waktuDiundang, undanganTes.waktuDiundang) && i.a(this.statusTes, undanganTes.statusTes) && i.a(this.url, undanganTes.url);
    }

    public final String getIdPerusahaan() {
        return this.idPerusahaan;
    }

    public final String getIdSesi() {
        return this.idSesi;
    }

    public final String getJudul() {
        return this.judul;
    }

    public final String getNamaPerusahaan() {
        return this.namaPerusahaan;
    }

    public final String getStatusTes() {
        return this.statusTes;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getWaktuDiundang() {
        return this.waktuDiundang;
    }

    public final String getWaktuMulai() {
        return this.waktuMulai;
    }

    public final String getWaktuSelesai() {
        return this.waktuSelesai;
    }

    public int hashCode() {
        String str = this.idSesi;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.idPerusahaan;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.namaPerusahaan;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.judul;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.waktuMulai;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.waktuSelesai;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.waktuDiundang;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.statusTes;
        int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.url;
        if (str9 != null) {
            i = str9.hashCode();
        }
        return hashCode8 + i;
    }

    public String toString() {
        StringBuilder s = a.s("UndanganTes(idSesi=");
        s.append(this.idSesi);
        s.append(", idPerusahaan=");
        s.append(this.idPerusahaan);
        s.append(", namaPerusahaan=");
        s.append(this.namaPerusahaan);
        s.append(", judul=");
        s.append(this.judul);
        s.append(", waktuMulai=");
        s.append(this.waktuMulai);
        s.append(", waktuSelesai=");
        s.append(this.waktuSelesai);
        s.append(", waktuDiundang=");
        s.append(this.waktuDiundang);
        s.append(", statusTes=");
        s.append(this.statusTes);
        s.append(", url=");
        return a.l(s, this.url, ")");
    }
}
