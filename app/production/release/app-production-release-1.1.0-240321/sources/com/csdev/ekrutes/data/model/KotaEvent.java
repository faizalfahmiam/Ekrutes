package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class KotaEvent {
    @b("id_kota")
    private String idKota;
    @b("id_provinsi")
    private String idProvinsi;
    @b("nama_kota")
    private String namaKota;
    @b("nama_provinsi")
    private String namaProvinsi;

    public KotaEvent() {
        this(null, null, null, null, 15, null);
    }

    public KotaEvent(String str, String str2, String str3, String str4) {
        this.idKota = str;
        this.namaKota = str2;
        this.idProvinsi = str3;
        this.namaProvinsi = str4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KotaEvent(String str, String str2, String str3, String str4, int i, f fVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ KotaEvent copy$default(KotaEvent kotaEvent, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kotaEvent.idKota;
        }
        if ((i & 2) != 0) {
            str2 = kotaEvent.namaKota;
        }
        if ((i & 4) != 0) {
            str3 = kotaEvent.idProvinsi;
        }
        if ((i & 8) != 0) {
            str4 = kotaEvent.namaProvinsi;
        }
        return kotaEvent.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.idKota;
    }

    public final String component2() {
        return this.namaKota;
    }

    public final String component3() {
        return this.idProvinsi;
    }

    public final String component4() {
        return this.namaProvinsi;
    }

    public final KotaEvent copy(String str, String str2, String str3, String str4) {
        return new KotaEvent(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KotaEvent)) {
            return false;
        }
        KotaEvent kotaEvent = (KotaEvent) obj;
        return i.a(this.idKota, kotaEvent.idKota) && i.a(this.namaKota, kotaEvent.namaKota) && i.a(this.idProvinsi, kotaEvent.idProvinsi) && i.a(this.namaProvinsi, kotaEvent.namaProvinsi);
    }

    public final String getIdKota() {
        return this.idKota;
    }

    public final String getIdProvinsi() {
        return this.idProvinsi;
    }

    public final String getNamaKota() {
        return this.namaKota;
    }

    public final String getNamaProvinsi() {
        return this.namaProvinsi;
    }

    public int hashCode() {
        String str = this.idKota;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaKota;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.idProvinsi;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.namaProvinsi;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode3 + i;
    }

    public final void setIdKota(String str) {
        this.idKota = str;
    }

    public final void setIdProvinsi(String str) {
        this.idProvinsi = str;
    }

    public final void setNamaKota(String str) {
        this.namaKota = str;
    }

    public final void setNamaProvinsi(String str) {
        this.namaProvinsi = str;
    }

    public String toString() {
        StringBuilder s = a.s("KotaEvent(idKota=");
        s.append(this.idKota);
        s.append(", namaKota=");
        s.append(this.namaKota);
        s.append(", idProvinsi=");
        s.append(this.idProvinsi);
        s.append(", namaProvinsi=");
        return a.l(s, this.namaProvinsi, ")");
    }
}
