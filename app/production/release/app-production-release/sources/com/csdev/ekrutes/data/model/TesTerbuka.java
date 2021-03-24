package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.i;

public final class TesTerbuka {
    @b("id_sesi")
    private final String idSesi;
    @b("url")
    private final String url;

    public TesTerbuka(String str, String str2) {
        if (str == null) {
            i.f("idSesi");
            throw null;
        } else if (str2 != null) {
            this.idSesi = str;
            this.url = str2;
        } else {
            i.f("url");
            throw null;
        }
    }

    public static /* synthetic */ TesTerbuka copy$default(TesTerbuka tesTerbuka, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tesTerbuka.idSesi;
        }
        if ((i & 2) != 0) {
            str2 = tesTerbuka.url;
        }
        return tesTerbuka.copy(str, str2);
    }

    public final String component1() {
        return this.idSesi;
    }

    public final String component2() {
        return this.url;
    }

    public final TesTerbuka copy(String str, String str2) {
        if (str == null) {
            i.f("idSesi");
            throw null;
        } else if (str2 != null) {
            return new TesTerbuka(str, str2);
        } else {
            i.f("url");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TesTerbuka)) {
            return false;
        }
        TesTerbuka tesTerbuka = (TesTerbuka) obj;
        return i.a(this.idSesi, tesTerbuka.idSesi) && i.a(this.url, tesTerbuka.url);
    }

    public final String getIdSesi() {
        return this.idSesi;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.idSesi;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.url;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = a.s("TesTerbuka(idSesi=");
        s.append(this.idSesi);
        s.append(", url=");
        return a.l(s, this.url, ")");
    }
}
