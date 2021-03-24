package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class lokasiHarapan {
    @b("id_user_lokasi_harapan")
    private Integer idUserLokasiHarapan;
    @b("nama_kota")
    private String namaKota;
    @b("nama_provinsi")
    private String namaProvinsi;

    public lokasiHarapan() {
        this(null, null, null, 7, null);
    }

    public lokasiHarapan(Integer num, String str, String str2) {
        this.idUserLokasiHarapan = num;
        this.namaProvinsi = str;
        this.namaKota = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lokasiHarapan(Integer num, String str, String str2, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ lokasiHarapan copy$default(lokasiHarapan lokasiharapan, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = lokasiharapan.idUserLokasiHarapan;
        }
        if ((i & 2) != 0) {
            str = lokasiharapan.namaProvinsi;
        }
        if ((i & 4) != 0) {
            str2 = lokasiharapan.namaKota;
        }
        return lokasiharapan.copy(num, str, str2);
    }

    public final Integer component1() {
        return this.idUserLokasiHarapan;
    }

    public final String component2() {
        return this.namaProvinsi;
    }

    public final String component3() {
        return this.namaKota;
    }

    public final lokasiHarapan copy(Integer num, String str, String str2) {
        return new lokasiHarapan(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lokasiHarapan)) {
            return false;
        }
        lokasiHarapan lokasiharapan = (lokasiHarapan) obj;
        return i.a(this.idUserLokasiHarapan, lokasiharapan.idUserLokasiHarapan) && i.a(this.namaProvinsi, lokasiharapan.namaProvinsi) && i.a(this.namaKota, lokasiharapan.namaKota);
    }

    public final Integer getIdUserLokasiHarapan() {
        return this.idUserLokasiHarapan;
    }

    public final String getNamaKota() {
        return this.namaKota;
    }

    public final String getNamaProvinsi() {
        return this.namaProvinsi;
    }

    public int hashCode() {
        Integer num = this.idUserLokasiHarapan;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.namaProvinsi;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.namaKota;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    public final void setIdUserLokasiHarapan(Integer num) {
        this.idUserLokasiHarapan = num;
    }

    public final void setNamaKota(String str) {
        this.namaKota = str;
    }

    public final void setNamaProvinsi(String str) {
        this.namaProvinsi = str;
    }

    public String toString() {
        StringBuilder s = a.s("lokasiHarapan(idUserLokasiHarapan=");
        s.append(this.idUserLokasiHarapan);
        s.append(", namaProvinsi=");
        s.append(this.namaProvinsi);
        s.append(", namaKota=");
        return a.l(s, this.namaKota, ")");
    }
}
