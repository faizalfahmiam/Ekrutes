package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class Tunjangan {
    @b("tunjangan")
    private String tunjangan;

    public Tunjangan() {
        this(null, 1, null);
    }

    public Tunjangan(String str) {
        this.tunjangan = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Tunjangan(String str, int i, f fVar) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ Tunjangan copy$default(Tunjangan tunjangan2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tunjangan2.tunjangan;
        }
        return tunjangan2.copy(str);
    }

    public final String component1() {
        return this.tunjangan;
    }

    public final Tunjangan copy(String str) {
        return new Tunjangan(str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Tunjangan) && i.a(this.tunjangan, ((Tunjangan) obj).tunjangan);
        }
        return true;
    }

    public final String getTunjangan() {
        return this.tunjangan;
    }

    public int hashCode() {
        String str = this.tunjangan;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setTunjangan(String str) {
        this.tunjangan = str;
    }

    public String toString() {
        return a.l(a.s("Tunjangan(tunjangan="), this.tunjangan, ")");
    }
}
