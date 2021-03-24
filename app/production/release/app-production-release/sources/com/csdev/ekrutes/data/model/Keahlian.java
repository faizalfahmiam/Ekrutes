package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Keahlian {
    @b("id_keahlian_ref")
    private Integer idKeahlianRef;
    @b("nama_keahlian")
    private String namaKeahlian;

    public Keahlian() {
        this(null, null, 3, null);
    }

    public Keahlian(Integer num, String str) {
        this.idKeahlianRef = num;
        this.namaKeahlian = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Keahlian(Integer num, String str, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str);
    }

    public static /* synthetic */ Keahlian copy$default(Keahlian keahlian, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = keahlian.idKeahlianRef;
        }
        if ((i & 2) != 0) {
            str = keahlian.namaKeahlian;
        }
        return keahlian.copy(num, str);
    }

    public final Integer component1() {
        return this.idKeahlianRef;
    }

    public final String component2() {
        return this.namaKeahlian;
    }

    public final Keahlian copy(Integer num, String str) {
        return new Keahlian(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Keahlian)) {
            return false;
        }
        Keahlian keahlian = (Keahlian) obj;
        return i.a(this.idKeahlianRef, keahlian.idKeahlianRef) && i.a(this.namaKeahlian, keahlian.namaKeahlian);
    }

    public final Integer getIdKeahlianRef() {
        return this.idKeahlianRef;
    }

    public final String getNamaKeahlian() {
        return this.namaKeahlian;
    }

    public int hashCode() {
        Integer num = this.idKeahlianRef;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.namaKeahlian;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public final void setIdKeahlianRef(Integer num) {
        this.idKeahlianRef = num;
    }

    public final void setNamaKeahlian(String str) {
        this.namaKeahlian = str;
    }

    public String toString() {
        StringBuilder s = a.s("Keahlian(idKeahlianRef=");
        s.append(this.idKeahlianRef);
        s.append(", namaKeahlian=");
        return a.l(s, this.namaKeahlian, ")");
    }
}
