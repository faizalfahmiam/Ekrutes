package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Alamat_ {
    @b("nama_kota")
    private String namaKota;

    public Alamat_() {
        this(null, 1, null);
    }

    public Alamat_(String str) {
        this.namaKota = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Alamat_(String str, int i, f fVar) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ Alamat_ copy$default(Alamat_ alamat_, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = alamat_.namaKota;
        }
        return alamat_.copy(str);
    }

    public final String component1() {
        return this.namaKota;
    }

    public final Alamat_ copy(String str) {
        return new Alamat_(str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Alamat_) && i.a(this.namaKota, ((Alamat_) obj).namaKota);
        }
        return true;
    }

    public final String getNamaKota() {
        return this.namaKota;
    }

    public int hashCode() {
        String str = this.namaKota;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setNamaKota(String str) {
        this.namaKota = str;
    }

    public String toString() {
        return a.l(a.s("Alamat_(namaKota="), this.namaKota, ")");
    }
}
