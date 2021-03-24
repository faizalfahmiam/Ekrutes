package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class AlamatEvent {
    @b("alamat")
    private String alamat;

    public AlamatEvent() {
        this(null, 1, null);
    }

    public AlamatEvent(String str) {
        this.alamat = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AlamatEvent(String str, int i, f fVar) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ AlamatEvent copy$default(AlamatEvent alamatEvent, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = alamatEvent.alamat;
        }
        return alamatEvent.copy(str);
    }

    public final String component1() {
        return this.alamat;
    }

    public final AlamatEvent copy(String str) {
        return new AlamatEvent(str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof AlamatEvent) && i.a(this.alamat, ((AlamatEvent) obj).alamat);
        }
        return true;
    }

    public final String getAlamat() {
        return this.alamat;
    }

    public int hashCode() {
        String str = this.alamat;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setAlamat(String str) {
        this.alamat = str;
    }

    public String toString() {
        return a.l(a.s("AlamatEvent(alamat="), this.alamat, ")");
    }
}
