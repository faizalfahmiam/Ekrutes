package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class Bahasa_ {
    @b("nama_bahasa")
    private String namaBahasa;

    public Bahasa_() {
        this(null, 1, null);
    }

    public Bahasa_(String str) {
        this.namaBahasa = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Bahasa_(String str, int i, f fVar) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ Bahasa_ copy$default(Bahasa_ bahasa_, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bahasa_.namaBahasa;
        }
        return bahasa_.copy(str);
    }

    public final String component1() {
        return this.namaBahasa;
    }

    public final Bahasa_ copy(String str) {
        return new Bahasa_(str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Bahasa_) && i.a(this.namaBahasa, ((Bahasa_) obj).namaBahasa);
        }
        return true;
    }

    public final String getNamaBahasa() {
        return this.namaBahasa;
    }

    public int hashCode() {
        String str = this.namaBahasa;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setNamaBahasa(String str) {
        this.namaBahasa = str;
    }

    public String toString() {
        return a.l(a.s("Bahasa_(namaBahasa="), this.namaBahasa, ")");
    }
}
