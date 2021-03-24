package com.csdev.ekrutes.data.model;

import java.util.List;
import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Skor {
    @b("dominan")
    private Integer dominan;
    @b("facet")
    private List<Facet> facet;
    @b("hasil")
    private String hasil;
    @b("id_kategori")
    private Integer idKategori;
    @b("nama_kategori")
    private String namaKategori;
    @b("skor")
    private Double skor;
    @b("url_icon")
    private String urlIcon;

    public Skor() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public Skor(Integer num, String str, String str2, List<Facet> list, Integer num2, Double d, String str3) {
        this.idKategori = num;
        this.namaKategori = str;
        this.urlIcon = str2;
        this.facet = list;
        this.dominan = num2;
        this.skor = d;
        this.hasil = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Skor(Integer num, String str, String str2, List list, Integer num2, Double d, String str3, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : d, (i & 64) != 0 ? null : str3);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.csdev.ekrutes.data.model.Skor */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Skor copy$default(Skor skor2, Integer num, String str, String str2, List list, Integer num2, Double d, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = skor2.idKategori;
        }
        if ((i & 2) != 0) {
            str = skor2.namaKategori;
        }
        if ((i & 4) != 0) {
            str2 = skor2.urlIcon;
        }
        if ((i & 8) != 0) {
            list = skor2.facet;
        }
        if ((i & 16) != 0) {
            num2 = skor2.dominan;
        }
        if ((i & 32) != 0) {
            d = skor2.skor;
        }
        if ((i & 64) != 0) {
            str3 = skor2.hasil;
        }
        return skor2.copy(num, str, str2, list, num2, d, str3);
    }

    public final Integer component1() {
        return this.idKategori;
    }

    public final String component2() {
        return this.namaKategori;
    }

    public final String component3() {
        return this.urlIcon;
    }

    public final List<Facet> component4() {
        return this.facet;
    }

    public final Integer component5() {
        return this.dominan;
    }

    public final Double component6() {
        return this.skor;
    }

    public final String component7() {
        return this.hasil;
    }

    public final Skor copy(Integer num, String str, String str2, List<Facet> list, Integer num2, Double d, String str3) {
        return new Skor(num, str, str2, list, num2, d, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Skor)) {
            return false;
        }
        Skor skor2 = (Skor) obj;
        return i.a(this.idKategori, skor2.idKategori) && i.a(this.namaKategori, skor2.namaKategori) && i.a(this.urlIcon, skor2.urlIcon) && i.a(this.facet, skor2.facet) && i.a(this.dominan, skor2.dominan) && i.a(this.skor, skor2.skor) && i.a(this.hasil, skor2.hasil);
    }

    public final Integer getDominan() {
        return this.dominan;
    }

    public final List<Facet> getFacet() {
        return this.facet;
    }

    public final String getHasil() {
        return this.hasil;
    }

    public final Integer getIdKategori() {
        return this.idKategori;
    }

    public final String getNamaKategori() {
        return this.namaKategori;
    }

    public final Double getSkor() {
        return this.skor;
    }

    public final String getUrlIcon() {
        return this.urlIcon;
    }

    public int hashCode() {
        Integer num = this.idKategori;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.namaKategori;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.urlIcon;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<Facet> list = this.facet;
        int hashCode4 = (hashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        Integer num2 = this.dominan;
        int hashCode5 = (hashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Double d = this.skor;
        int hashCode6 = (hashCode5 + (d != null ? d.hashCode() : 0)) * 31;
        String str3 = this.hasil;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode6 + i;
    }

    public final void setDominan(Integer num) {
        this.dominan = num;
    }

    public final void setFacet(List<Facet> list) {
        this.facet = list;
    }

    public final void setHasil(String str) {
        this.hasil = str;
    }

    public final void setIdKategori(Integer num) {
        this.idKategori = num;
    }

    public final void setNamaKategori(String str) {
        this.namaKategori = str;
    }

    public final void setSkor(Double d) {
        this.skor = d;
    }

    public final void setUrlIcon(String str) {
        this.urlIcon = str;
    }

    public String toString() {
        StringBuilder s = a.s("Skor(idKategori=");
        s.append(this.idKategori);
        s.append(", namaKategori=");
        s.append(this.namaKategori);
        s.append(", urlIcon=");
        s.append(this.urlIcon);
        s.append(", facet=");
        s.append(this.facet);
        s.append(", dominan=");
        s.append(this.dominan);
        s.append(", skor=");
        s.append(this.skor);
        s.append(", hasil=");
        return a.l(s, this.hasil, ")");
    }
}
