package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.i;

public final class KeahlianProfile {
    @b("id_user_keahlian")
    private final String idUserKeahlian;
    @b("nama_keahlian")
    private final String namaKeahlian;
    @b("score_keahlian")
    private final String scoreKeahlian;

    public KeahlianProfile(String str, String str2, String str3) {
        if (str == null) {
            i.f("idUserKeahlian");
            throw null;
        } else if (str2 == null) {
            i.f("namaKeahlian");
            throw null;
        } else if (str3 != null) {
            this.idUserKeahlian = str;
            this.namaKeahlian = str2;
            this.scoreKeahlian = str3;
        } else {
            i.f("scoreKeahlian");
            throw null;
        }
    }

    public static /* synthetic */ KeahlianProfile copy$default(KeahlianProfile keahlianProfile, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = keahlianProfile.idUserKeahlian;
        }
        if ((i & 2) != 0) {
            str2 = keahlianProfile.namaKeahlian;
        }
        if ((i & 4) != 0) {
            str3 = keahlianProfile.scoreKeahlian;
        }
        return keahlianProfile.copy(str, str2, str3);
    }

    public final String component1() {
        return this.idUserKeahlian;
    }

    public final String component2() {
        return this.namaKeahlian;
    }

    public final String component3() {
        return this.scoreKeahlian;
    }

    public final KeahlianProfile copy(String str, String str2, String str3) {
        if (str == null) {
            i.f("idUserKeahlian");
            throw null;
        } else if (str2 == null) {
            i.f("namaKeahlian");
            throw null;
        } else if (str3 != null) {
            return new KeahlianProfile(str, str2, str3);
        } else {
            i.f("scoreKeahlian");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeahlianProfile)) {
            return false;
        }
        KeahlianProfile keahlianProfile = (KeahlianProfile) obj;
        return i.a(this.idUserKeahlian, keahlianProfile.idUserKeahlian) && i.a(this.namaKeahlian, keahlianProfile.namaKeahlian) && i.a(this.scoreKeahlian, keahlianProfile.scoreKeahlian);
    }

    public final String getIdUserKeahlian() {
        return this.idUserKeahlian;
    }

    public final String getNamaKeahlian() {
        return this.namaKeahlian;
    }

    public final String getScoreKeahlian() {
        return this.scoreKeahlian;
    }

    public int hashCode() {
        String str = this.idUserKeahlian;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaKeahlian;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.scoreKeahlian;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        StringBuilder s = a.s("KeahlianProfile(idUserKeahlian=");
        s.append(this.idUserKeahlian);
        s.append(", namaKeahlian=");
        s.append(this.namaKeahlian);
        s.append(", scoreKeahlian=");
        return a.l(s, this.scoreKeahlian, ")");
    }
}
