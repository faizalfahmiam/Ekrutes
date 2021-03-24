package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.i;

public final class Posisi {
    @b("id_posisi")
    private final String idPosisi;
    @b("posisi")
    private final String posisi;

    public Posisi(String str, String str2) {
        if (str == null) {
            i.f("idPosisi");
            throw null;
        } else if (str2 != null) {
            this.idPosisi = str;
            this.posisi = str2;
        } else {
            i.f("posisi");
            throw null;
        }
    }

    public static /* synthetic */ Posisi copy$default(Posisi posisi2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = posisi2.idPosisi;
        }
        if ((i & 2) != 0) {
            str2 = posisi2.posisi;
        }
        return posisi2.copy(str, str2);
    }

    public final String component1() {
        return this.idPosisi;
    }

    public final String component2() {
        return this.posisi;
    }

    public final Posisi copy(String str, String str2) {
        if (str == null) {
            i.f("idPosisi");
            throw null;
        } else if (str2 != null) {
            return new Posisi(str, str2);
        } else {
            i.f("posisi");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Posisi)) {
            return false;
        }
        Posisi posisi2 = (Posisi) obj;
        return i.a(this.idPosisi, posisi2.idPosisi) && i.a(this.posisi, posisi2.posisi);
    }

    public final String getIdPosisi() {
        return this.idPosisi;
    }

    public final String getPosisi() {
        return this.posisi;
    }

    public int hashCode() {
        String str = this.idPosisi;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.posisi;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = a.s("Posisi(idPosisi=");
        s.append(this.idPosisi);
        s.append(", posisi=");
        return a.l(s, this.posisi, ")");
    }
}
