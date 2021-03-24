package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class LowonganEvent {
    @b("id_lowongan")
    private String idLowongan;
    @b("judul")
    private String judul;
    @b("logo_perusahaan")
    private String logoPerusahaan;
    @b("lokasi_lowongan")
    private String lokasiLowongan;

    public LowonganEvent() {
        this(null, null, null, null, 15, null);
    }

    public LowonganEvent(String str, String str2, String str3, String str4) {
        this.idLowongan = str;
        this.judul = str2;
        this.logoPerusahaan = str3;
        this.lokasiLowongan = str4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LowonganEvent(String str, String str2, String str3, String str4, int i, f fVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ LowonganEvent copy$default(LowonganEvent lowonganEvent, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lowonganEvent.idLowongan;
        }
        if ((i & 2) != 0) {
            str2 = lowonganEvent.judul;
        }
        if ((i & 4) != 0) {
            str3 = lowonganEvent.logoPerusahaan;
        }
        if ((i & 8) != 0) {
            str4 = lowonganEvent.lokasiLowongan;
        }
        return lowonganEvent.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.idLowongan;
    }

    public final String component2() {
        return this.judul;
    }

    public final String component3() {
        return this.logoPerusahaan;
    }

    public final String component4() {
        return this.lokasiLowongan;
    }

    public final LowonganEvent copy(String str, String str2, String str3, String str4) {
        return new LowonganEvent(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LowonganEvent)) {
            return false;
        }
        LowonganEvent lowonganEvent = (LowonganEvent) obj;
        return i.a(this.idLowongan, lowonganEvent.idLowongan) && i.a(this.judul, lowonganEvent.judul) && i.a(this.logoPerusahaan, lowonganEvent.logoPerusahaan) && i.a(this.lokasiLowongan, lowonganEvent.lokasiLowongan);
    }

    public final String getIdLowongan() {
        return this.idLowongan;
    }

    public final String getJudul() {
        return this.judul;
    }

    public final String getLogoPerusahaan() {
        return this.logoPerusahaan;
    }

    public final String getLokasiLowongan() {
        return this.lokasiLowongan;
    }

    public int hashCode() {
        String str = this.idLowongan;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.judul;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.logoPerusahaan;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.lokasiLowongan;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode3 + i;
    }

    public final void setIdLowongan(String str) {
        this.idLowongan = str;
    }

    public final void setJudul(String str) {
        this.judul = str;
    }

    public final void setLogoPerusahaan(String str) {
        this.logoPerusahaan = str;
    }

    public final void setLokasiLowongan(String str) {
        this.lokasiLowongan = str;
    }

    public String toString() {
        StringBuilder s = a.s("LowonganEvent(idLowongan=");
        s.append(this.idLowongan);
        s.append(", judul=");
        s.append(this.judul);
        s.append(", logoPerusahaan=");
        s.append(this.logoPerusahaan);
        s.append(", lokasiLowongan=");
        return a.l(s, this.lokasiLowongan, ")");
    }
}
