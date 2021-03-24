package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class PerusahaanEvent {
    @b("bidang_industri")
    private String bidangIndustri;
    @b("id_perusahaan")
    private String idPerusahaan;
    @b("nama_perusahaan")
    private String namaPerusahaan;
    @b("url_logo")
    private String urlLogo;

    public PerusahaanEvent() {
        this(null, null, null, null, 15, null);
    }

    public PerusahaanEvent(String str, String str2, String str3, String str4) {
        this.idPerusahaan = str;
        this.namaPerusahaan = str2;
        this.bidangIndustri = str3;
        this.urlLogo = str4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PerusahaanEvent(String str, String str2, String str3, String str4, int i, f fVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ PerusahaanEvent copy$default(PerusahaanEvent perusahaanEvent, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = perusahaanEvent.idPerusahaan;
        }
        if ((i & 2) != 0) {
            str2 = perusahaanEvent.namaPerusahaan;
        }
        if ((i & 4) != 0) {
            str3 = perusahaanEvent.bidangIndustri;
        }
        if ((i & 8) != 0) {
            str4 = perusahaanEvent.urlLogo;
        }
        return perusahaanEvent.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.idPerusahaan;
    }

    public final String component2() {
        return this.namaPerusahaan;
    }

    public final String component3() {
        return this.bidangIndustri;
    }

    public final String component4() {
        return this.urlLogo;
    }

    public final PerusahaanEvent copy(String str, String str2, String str3, String str4) {
        return new PerusahaanEvent(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PerusahaanEvent)) {
            return false;
        }
        PerusahaanEvent perusahaanEvent = (PerusahaanEvent) obj;
        return i.a(this.idPerusahaan, perusahaanEvent.idPerusahaan) && i.a(this.namaPerusahaan, perusahaanEvent.namaPerusahaan) && i.a(this.bidangIndustri, perusahaanEvent.bidangIndustri) && i.a(this.urlLogo, perusahaanEvent.urlLogo);
    }

    public final String getBidangIndustri() {
        return this.bidangIndustri;
    }

    public final String getIdPerusahaan() {
        return this.idPerusahaan;
    }

    public final String getNamaPerusahaan() {
        return this.namaPerusahaan;
    }

    public final String getUrlLogo() {
        return this.urlLogo;
    }

    public int hashCode() {
        String str = this.idPerusahaan;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaPerusahaan;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.bidangIndustri;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.urlLogo;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode3 + i;
    }

    public final void setBidangIndustri(String str) {
        this.bidangIndustri = str;
    }

    public final void setIdPerusahaan(String str) {
        this.idPerusahaan = str;
    }

    public final void setNamaPerusahaan(String str) {
        this.namaPerusahaan = str;
    }

    public final void setUrlLogo(String str) {
        this.urlLogo = str;
    }

    public String toString() {
        StringBuilder s = a.s("PerusahaanEvent(idPerusahaan=");
        s.append(this.idPerusahaan);
        s.append(", namaPerusahaan=");
        s.append(this.namaPerusahaan);
        s.append(", bidangIndustri=");
        s.append(this.bidangIndustri);
        s.append(", urlLogo=");
        return a.l(s, this.urlLogo, ")");
    }
}
