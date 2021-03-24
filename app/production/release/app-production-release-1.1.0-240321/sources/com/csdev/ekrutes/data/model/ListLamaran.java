package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.i;

public final class ListLamaran {
    @b("applied")
    private final String applied;
    @b("id_apply")
    private final String idApply;
    @b("id_lowongan")
    private final String idLowongan;
    @b("judul_lowongan")
    private final String judulLowongan;
    @b("logo_perusahaan")
    private final String logoPerusahaan;
    @b("nama_perusahaan")
    private final String namaPerusahaan;
    @b("process")
    private final String process;
    @b("status_aktif")
    private final String statusAktif;
    @b("status_lamaran")
    private final String statusLamaran;
    @b("tgl_apply")
    private final String tglApply;

    public ListLamaran(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        if (str == null) {
            i.f("idApply");
            throw null;
        } else if (str2 == null) {
            i.f("idLowongan");
            throw null;
        } else if (str3 == null) {
            i.f("namaPerusahaan");
            throw null;
        } else if (str4 == null) {
            i.f("logoPerusahaan");
            throw null;
        } else if (str5 == null) {
            i.f("judulLowongan");
            throw null;
        } else if (str6 == null) {
            i.f("applied");
            throw null;
        } else if (str7 == null) {
            i.f("process");
            throw null;
        } else if (str8 == null) {
            i.f("tglApply");
            throw null;
        } else if (str9 == null) {
            i.f("statusAktif");
            throw null;
        } else if (str10 != null) {
            this.idApply = str;
            this.idLowongan = str2;
            this.namaPerusahaan = str3;
            this.logoPerusahaan = str4;
            this.judulLowongan = str5;
            this.applied = str6;
            this.process = str7;
            this.tglApply = str8;
            this.statusAktif = str9;
            this.statusLamaran = str10;
        } else {
            i.f("statusLamaran");
            throw null;
        }
    }

    public static /* synthetic */ ListLamaran copy$default(ListLamaran listLamaran, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
        return listLamaran.copy((i & 1) != 0 ? listLamaran.idApply : str, (i & 2) != 0 ? listLamaran.idLowongan : str2, (i & 4) != 0 ? listLamaran.namaPerusahaan : str3, (i & 8) != 0 ? listLamaran.logoPerusahaan : str4, (i & 16) != 0 ? listLamaran.judulLowongan : str5, (i & 32) != 0 ? listLamaran.applied : str6, (i & 64) != 0 ? listLamaran.process : str7, (i & 128) != 0 ? listLamaran.tglApply : str8, (i & 256) != 0 ? listLamaran.statusAktif : str9, (i & 512) != 0 ? listLamaran.statusLamaran : str10);
    }

    public final String component1() {
        return this.idApply;
    }

    public final String component10() {
        return this.statusLamaran;
    }

    public final String component2() {
        return this.idLowongan;
    }

    public final String component3() {
        return this.namaPerusahaan;
    }

    public final String component4() {
        return this.logoPerusahaan;
    }

    public final String component5() {
        return this.judulLowongan;
    }

    public final String component6() {
        return this.applied;
    }

    public final String component7() {
        return this.process;
    }

    public final String component8() {
        return this.tglApply;
    }

    public final String component9() {
        return this.statusAktif;
    }

    public final ListLamaran copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        if (str == null) {
            i.f("idApply");
            throw null;
        } else if (str2 == null) {
            i.f("idLowongan");
            throw null;
        } else if (str3 == null) {
            i.f("namaPerusahaan");
            throw null;
        } else if (str4 == null) {
            i.f("logoPerusahaan");
            throw null;
        } else if (str5 == null) {
            i.f("judulLowongan");
            throw null;
        } else if (str6 == null) {
            i.f("applied");
            throw null;
        } else if (str7 == null) {
            i.f("process");
            throw null;
        } else if (str8 == null) {
            i.f("tglApply");
            throw null;
        } else if (str9 == null) {
            i.f("statusAktif");
            throw null;
        } else if (str10 != null) {
            return new ListLamaran(str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
        } else {
            i.f("statusLamaran");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListLamaran)) {
            return false;
        }
        ListLamaran listLamaran = (ListLamaran) obj;
        return i.a(this.idApply, listLamaran.idApply) && i.a(this.idLowongan, listLamaran.idLowongan) && i.a(this.namaPerusahaan, listLamaran.namaPerusahaan) && i.a(this.logoPerusahaan, listLamaran.logoPerusahaan) && i.a(this.judulLowongan, listLamaran.judulLowongan) && i.a(this.applied, listLamaran.applied) && i.a(this.process, listLamaran.process) && i.a(this.tglApply, listLamaran.tglApply) && i.a(this.statusAktif, listLamaran.statusAktif) && i.a(this.statusLamaran, listLamaran.statusLamaran);
    }

    public final String getApplied() {
        return this.applied;
    }

    public final String getIdApply() {
        return this.idApply;
    }

    public final String getIdLowongan() {
        return this.idLowongan;
    }

    public final String getJudulLowongan() {
        return this.judulLowongan;
    }

    public final String getLogoPerusahaan() {
        return this.logoPerusahaan;
    }

    public final String getNamaPerusahaan() {
        return this.namaPerusahaan;
    }

    public final String getProcess() {
        return this.process;
    }

    public final String getStatusAktif() {
        return this.statusAktif;
    }

    public final String getStatusLamaran() {
        return this.statusLamaran;
    }

    public final String getTglApply() {
        return this.tglApply;
    }

    public int hashCode() {
        String str = this.idApply;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.idLowongan;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.namaPerusahaan;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.logoPerusahaan;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.judulLowongan;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.applied;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.process;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.tglApply;
        int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.statusAktif;
        int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.statusLamaran;
        if (str10 != null) {
            i = str10.hashCode();
        }
        return hashCode9 + i;
    }

    public String toString() {
        StringBuilder s = a.s("ListLamaran(idApply=");
        s.append(this.idApply);
        s.append(", idLowongan=");
        s.append(this.idLowongan);
        s.append(", namaPerusahaan=");
        s.append(this.namaPerusahaan);
        s.append(", logoPerusahaan=");
        s.append(this.logoPerusahaan);
        s.append(", judulLowongan=");
        s.append(this.judulLowongan);
        s.append(", applied=");
        s.append(this.applied);
        s.append(", process=");
        s.append(this.process);
        s.append(", tglApply=");
        s.append(this.tglApply);
        s.append(", statusAktif=");
        s.append(this.statusAktif);
        s.append(", statusLamaran=");
        return a.l(s, this.statusLamaran, ")");
    }
}
