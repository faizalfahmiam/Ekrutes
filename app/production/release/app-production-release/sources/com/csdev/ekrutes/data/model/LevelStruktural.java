package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.i;

public final class LevelStruktural {
    @b("id_level")
    private final String idLevel;
    @b("nama_level")
    private final String namaLevel;

    public LevelStruktural(String str, String str2) {
        if (str == null) {
            i.f("idLevel");
            throw null;
        } else if (str2 != null) {
            this.idLevel = str;
            this.namaLevel = str2;
        } else {
            i.f("namaLevel");
            throw null;
        }
    }

    public static /* synthetic */ LevelStruktural copy$default(LevelStruktural levelStruktural, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = levelStruktural.idLevel;
        }
        if ((i & 2) != 0) {
            str2 = levelStruktural.namaLevel;
        }
        return levelStruktural.copy(str, str2);
    }

    public final String component1() {
        return this.idLevel;
    }

    public final String component2() {
        return this.namaLevel;
    }

    public final LevelStruktural copy(String str, String str2) {
        if (str == null) {
            i.f("idLevel");
            throw null;
        } else if (str2 != null) {
            return new LevelStruktural(str, str2);
        } else {
            i.f("namaLevel");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LevelStruktural)) {
            return false;
        }
        LevelStruktural levelStruktural = (LevelStruktural) obj;
        return i.a(this.idLevel, levelStruktural.idLevel) && i.a(this.namaLevel, levelStruktural.namaLevel);
    }

    public final String getIdLevel() {
        return this.idLevel;
    }

    public final String getNamaLevel() {
        return this.namaLevel;
    }

    public int hashCode() {
        String str = this.idLevel;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaLevel;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = a.s("LevelStruktural(idLevel=");
        s.append(this.idLevel);
        s.append(", namaLevel=");
        return a.l(s, this.namaLevel, ")");
    }
}
