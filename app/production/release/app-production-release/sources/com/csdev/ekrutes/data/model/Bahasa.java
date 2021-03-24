package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Bahasa {
    @b("id_bahasa_ref")
    private Integer idBahasaRef;
    @b("kode")
    private String kode;
    @b("nama_bahasa")
    private String namaBahasa;

    public Bahasa() {
        this(null, null, null, 7, null);
    }

    public Bahasa(Integer num, String str, String str2) {
        this.idBahasaRef = num;
        this.namaBahasa = str;
        this.kode = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Bahasa(Integer num, String str, String str2, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ Bahasa copy$default(Bahasa bahasa, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = bahasa.idBahasaRef;
        }
        if ((i & 2) != 0) {
            str = bahasa.namaBahasa;
        }
        if ((i & 4) != 0) {
            str2 = bahasa.kode;
        }
        return bahasa.copy(num, str, str2);
    }

    public final Integer component1() {
        return this.idBahasaRef;
    }

    public final String component2() {
        return this.namaBahasa;
    }

    public final String component3() {
        return this.kode;
    }

    public final Bahasa copy(Integer num, String str, String str2) {
        return new Bahasa(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bahasa)) {
            return false;
        }
        Bahasa bahasa = (Bahasa) obj;
        return i.a(this.idBahasaRef, bahasa.idBahasaRef) && i.a(this.namaBahasa, bahasa.namaBahasa) && i.a(this.kode, bahasa.kode);
    }

    public final Integer getIdBahasaRef() {
        return this.idBahasaRef;
    }

    public final String getKode() {
        return this.kode;
    }

    public final String getNamaBahasa() {
        return this.namaBahasa;
    }

    public int hashCode() {
        Integer num = this.idBahasaRef;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.namaBahasa;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.kode;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    public final void setIdBahasaRef(Integer num) {
        this.idBahasaRef = num;
    }

    public final void setKode(String str) {
        this.kode = str;
    }

    public final void setNamaBahasa(String str) {
        this.namaBahasa = str;
    }

    public String toString() {
        StringBuilder s = a.s("Bahasa(idBahasaRef=");
        s.append(this.idBahasaRef);
        s.append(", namaBahasa=");
        s.append(this.namaBahasa);
        s.append(", kode=");
        return a.l(s, this.kode, ")");
    }
}
