package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Auth {
    @b("nama_cv")
    private final String namaCv;
    @b("url_cv")
    private final String urlCv;

    public Auth(String str, String str2) {
        if (str2 != null) {
            this.urlCv = str;
            this.namaCv = str2;
            return;
        }
        i.f("namaCv");
        throw null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Auth(String str, String str2, int i, f fVar) {
        this((i & 1) != 0 ? null : str, str2);
    }

    public static /* synthetic */ Auth copy$default(Auth auth, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = auth.urlCv;
        }
        if ((i & 2) != 0) {
            str2 = auth.namaCv;
        }
        return auth.copy(str, str2);
    }

    public final String component1() {
        return this.urlCv;
    }

    public final String component2() {
        return this.namaCv;
    }

    public final Auth copy(String str, String str2) {
        if (str2 != null) {
            return new Auth(str, str2);
        }
        i.f("namaCv");
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Auth)) {
            return false;
        }
        Auth auth = (Auth) obj;
        return i.a(this.urlCv, auth.urlCv) && i.a(this.namaCv, auth.namaCv);
    }

    public final String getNamaCv() {
        return this.namaCv;
    }

    public final String getUrlCv() {
        return this.urlCv;
    }

    public int hashCode() {
        String str = this.urlCv;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaCv;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = a.s("Auth(urlCv=");
        s.append(this.urlCv);
        s.append(", namaCv=");
        return a.l(s, this.namaCv, ")");
    }
}
