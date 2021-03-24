package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class ListWawancara {
    @b("id_lowongan")
    private final String idLowongan;
    @b("id_undangan")
    private final String idUndangan;
    @b("judul_lowongan")
    private final String judulLowongan;
    @b("nama_perusahaan")
    private final String namaPerusahaan;
    @b("status_aktif")
    private final String statusAktif;
    @b("status_undangan")
    private final String statusUndangan;
    @b("timestamp")
    private final String timestamp;
    @b("waktu_mulai")
    private final String waktuMulai;

    public ListWawancara(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (str == null) {
            i.f("idUndangan");
            throw null;
        } else if (str2 == null) {
            i.f("idLowongan");
            throw null;
        } else if (str3 == null) {
            i.f("statusAktif");
            throw null;
        } else if (str5 == null) {
            i.f("timestamp");
            throw null;
        } else if (str6 == null) {
            i.f("judulLowongan");
            throw null;
        } else if (str7 == null) {
            i.f("waktuMulai");
            throw null;
        } else if (str8 != null) {
            this.idUndangan = str;
            this.idLowongan = str2;
            this.statusAktif = str3;
            this.statusUndangan = str4;
            this.timestamp = str5;
            this.judulLowongan = str6;
            this.waktuMulai = str7;
            this.namaPerusahaan = str8;
        } else {
            i.f("namaPerusahaan");
            throw null;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ListWawancara(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, f fVar) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, str5, str6, str7, str8);
    }

    public static /* synthetic */ ListWawancara copy$default(ListWawancara listWawancara, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        return listWawancara.copy((i & 1) != 0 ? listWawancara.idUndangan : str, (i & 2) != 0 ? listWawancara.idLowongan : str2, (i & 4) != 0 ? listWawancara.statusAktif : str3, (i & 8) != 0 ? listWawancara.statusUndangan : str4, (i & 16) != 0 ? listWawancara.timestamp : str5, (i & 32) != 0 ? listWawancara.judulLowongan : str6, (i & 64) != 0 ? listWawancara.waktuMulai : str7, (i & 128) != 0 ? listWawancara.namaPerusahaan : str8);
    }

    public final String component1() {
        return this.idUndangan;
    }

    public final String component2() {
        return this.idLowongan;
    }

    public final String component3() {
        return this.statusAktif;
    }

    public final String component4() {
        return this.statusUndangan;
    }

    public final String component5() {
        return this.timestamp;
    }

    public final String component6() {
        return this.judulLowongan;
    }

    public final String component7() {
        return this.waktuMulai;
    }

    public final String component8() {
        return this.namaPerusahaan;
    }

    public final ListWawancara copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (str == null) {
            i.f("idUndangan");
            throw null;
        } else if (str2 == null) {
            i.f("idLowongan");
            throw null;
        } else if (str3 == null) {
            i.f("statusAktif");
            throw null;
        } else if (str5 == null) {
            i.f("timestamp");
            throw null;
        } else if (str6 == null) {
            i.f("judulLowongan");
            throw null;
        } else if (str7 == null) {
            i.f("waktuMulai");
            throw null;
        } else if (str8 != null) {
            return new ListWawancara(str, str2, str3, str4, str5, str6, str7, str8);
        } else {
            i.f("namaPerusahaan");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListWawancara)) {
            return false;
        }
        ListWawancara listWawancara = (ListWawancara) obj;
        return i.a(this.idUndangan, listWawancara.idUndangan) && i.a(this.idLowongan, listWawancara.idLowongan) && i.a(this.statusAktif, listWawancara.statusAktif) && i.a(this.statusUndangan, listWawancara.statusUndangan) && i.a(this.timestamp, listWawancara.timestamp) && i.a(this.judulLowongan, listWawancara.judulLowongan) && i.a(this.waktuMulai, listWawancara.waktuMulai) && i.a(this.namaPerusahaan, listWawancara.namaPerusahaan);
    }

    public final String getIdLowongan() {
        return this.idLowongan;
    }

    public final String getIdUndangan() {
        return this.idUndangan;
    }

    public final String getJudulLowongan() {
        return this.judulLowongan;
    }

    public final String getNamaPerusahaan() {
        return this.namaPerusahaan;
    }

    public final String getStatusAktif() {
        return this.statusAktif;
    }

    public final String getStatusUndangan() {
        return this.statusUndangan;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getWaktuMulai() {
        return this.waktuMulai;
    }

    public int hashCode() {
        String str = this.idUndangan;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.idLowongan;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.statusAktif;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.statusUndangan;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.timestamp;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.judulLowongan;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.waktuMulai;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.namaPerusahaan;
        if (str8 != null) {
            i = str8.hashCode();
        }
        return hashCode7 + i;
    }

    public String toString() {
        StringBuilder s = a.s("ListWawancara(idUndangan=");
        s.append(this.idUndangan);
        s.append(", idLowongan=");
        s.append(this.idLowongan);
        s.append(", statusAktif=");
        s.append(this.statusAktif);
        s.append(", statusUndangan=");
        s.append(this.statusUndangan);
        s.append(", timestamp=");
        s.append(this.timestamp);
        s.append(", judulLowongan=");
        s.append(this.judulLowongan);
        s.append(", waktuMulai=");
        s.append(this.waktuMulai);
        s.append(", namaPerusahaan=");
        return a.l(s, this.namaPerusahaan, ")");
    }
}
