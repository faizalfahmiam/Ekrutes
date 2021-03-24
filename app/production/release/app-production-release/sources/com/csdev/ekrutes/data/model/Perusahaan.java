package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.i;

public final class Perusahaan {
    @b("id_perusahaan")
    private final String idPerusahaan;
    @b("nama_perusahaan")
    private final String namaPerusahaan;

    public Perusahaan(String str, String str2) {
        if (str == null) {
            i.f("idPerusahaan");
            throw null;
        } else if (str2 != null) {
            this.idPerusahaan = str;
            this.namaPerusahaan = str2;
        } else {
            i.f("namaPerusahaan");
            throw null;
        }
    }

    public static /* synthetic */ Perusahaan copy$default(Perusahaan perusahaan, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = perusahaan.idPerusahaan;
        }
        if ((i & 2) != 0) {
            str2 = perusahaan.namaPerusahaan;
        }
        return perusahaan.copy(str, str2);
    }

    public final String component1() {
        return this.idPerusahaan;
    }

    public final String component2() {
        return this.namaPerusahaan;
    }

    public final Perusahaan copy(String str, String str2) {
        if (str == null) {
            i.f("idPerusahaan");
            throw null;
        } else if (str2 != null) {
            return new Perusahaan(str, str2);
        } else {
            i.f("namaPerusahaan");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Perusahaan)) {
            return false;
        }
        Perusahaan perusahaan = (Perusahaan) obj;
        return i.a(this.idPerusahaan, perusahaan.idPerusahaan) && i.a(this.namaPerusahaan, perusahaan.namaPerusahaan);
    }

    public final String getIdPerusahaan() {
        return this.idPerusahaan;
    }

    public final String getNamaPerusahaan() {
        return this.namaPerusahaan;
    }

    public int hashCode() {
        String str = this.idPerusahaan;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaPerusahaan;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = a.s("Perusahaan(idPerusahaan=");
        s.append(this.idPerusahaan);
        s.append(", namaPerusahaan=");
        return a.l(s, this.namaPerusahaan, ")");
    }
}
