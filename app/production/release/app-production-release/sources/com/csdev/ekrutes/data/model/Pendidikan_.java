package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Pendidikan_ {
    @b("kualifikasi")
    private String kualifikasi;
    @b("nama_program_studi")
    private String namaProgramStudi;

    public Pendidikan_() {
        this(null, null, 3, null);
    }

    public Pendidikan_(String str, String str2) {
        this.kualifikasi = str;
        this.namaProgramStudi = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Pendidikan_(String str, String str2, int i, f fVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ Pendidikan_ copy$default(Pendidikan_ pendidikan_, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pendidikan_.kualifikasi;
        }
        if ((i & 2) != 0) {
            str2 = pendidikan_.namaProgramStudi;
        }
        return pendidikan_.copy(str, str2);
    }

    public final String component1() {
        return this.kualifikasi;
    }

    public final String component2() {
        return this.namaProgramStudi;
    }

    public final Pendidikan_ copy(String str, String str2) {
        return new Pendidikan_(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pendidikan_)) {
            return false;
        }
        Pendidikan_ pendidikan_ = (Pendidikan_) obj;
        return i.a(this.kualifikasi, pendidikan_.kualifikasi) && i.a(this.namaProgramStudi, pendidikan_.namaProgramStudi);
    }

    public final String getKualifikasi() {
        return this.kualifikasi;
    }

    public final String getNamaProgramStudi() {
        return this.namaProgramStudi;
    }

    public int hashCode() {
        String str = this.kualifikasi;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaProgramStudi;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public final void setKualifikasi(String str) {
        this.kualifikasi = str;
    }

    public final void setNamaProgramStudi(String str) {
        this.namaProgramStudi = str;
    }

    public String toString() {
        StringBuilder s = a.s("Pendidikan_(kualifikasi=");
        s.append(this.kualifikasi);
        s.append(", namaProgramStudi=");
        return a.l(s, this.namaProgramStudi, ")");
    }
}
