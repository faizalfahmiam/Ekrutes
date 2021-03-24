package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Keahlian_ {
    @b("nama_keahlian")
    private String namaKeahlian;

    public Keahlian_() {
        this(null, 1, null);
    }

    public Keahlian_(String str) {
        this.namaKeahlian = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Keahlian_(String str, int i, f fVar) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ Keahlian_ copy$default(Keahlian_ keahlian_, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = keahlian_.namaKeahlian;
        }
        return keahlian_.copy(str);
    }

    public final String component1() {
        return this.namaKeahlian;
    }

    public final Keahlian_ copy(String str) {
        return new Keahlian_(str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Keahlian_) && i.a(this.namaKeahlian, ((Keahlian_) obj).namaKeahlian);
        }
        return true;
    }

    public final String getNamaKeahlian() {
        return this.namaKeahlian;
    }

    public int hashCode() {
        String str = this.namaKeahlian;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setNamaKeahlian(String str) {
        this.namaKeahlian = str;
    }

    public String toString() {
        return a.l(a.s("Keahlian_(namaKeahlian="), this.namaKeahlian, ")");
    }
}
