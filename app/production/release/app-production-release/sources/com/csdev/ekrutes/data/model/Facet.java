package com.csdev.ekrutes.data.model;

import java.util.List;
import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Facet {
    @b("bobot_maksimum")
    private Integer bobotMaksimum;
    @b("id_facet")
    private Integer idFacet;
    @b("nama_facet_1")
    private String namaFacet1;
    @b("nama_facet_2")
    private String namaFacet2;
    @b("skor")
    private String skor;
    @b("sub_facet")
    private List<SubFacet> subFacet;

    public Facet() {
        this(null, null, null, null, null, null, 63, null);
    }

    public Facet(Integer num, String str, String str2, String str3, Integer num2, List<SubFacet> list) {
        this.idFacet = num;
        this.namaFacet1 = str;
        this.namaFacet2 = str2;
        this.skor = str3;
        this.bobotMaksimum = num2;
        this.subFacet = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Facet(Integer num, String str, String str2, String str3, Integer num2, List list, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : list);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.csdev.ekrutes.data.model.Facet */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Facet copy$default(Facet facet, Integer num, String str, String str2, String str3, Integer num2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = facet.idFacet;
        }
        if ((i & 2) != 0) {
            str = facet.namaFacet1;
        }
        if ((i & 4) != 0) {
            str2 = facet.namaFacet2;
        }
        if ((i & 8) != 0) {
            str3 = facet.skor;
        }
        if ((i & 16) != 0) {
            num2 = facet.bobotMaksimum;
        }
        if ((i & 32) != 0) {
            list = facet.subFacet;
        }
        return facet.copy(num, str, str2, str3, num2, list);
    }

    public final Integer component1() {
        return this.idFacet;
    }

    public final String component2() {
        return this.namaFacet1;
    }

    public final String component3() {
        return this.namaFacet2;
    }

    public final String component4() {
        return this.skor;
    }

    public final Integer component5() {
        return this.bobotMaksimum;
    }

    public final List<SubFacet> component6() {
        return this.subFacet;
    }

    public final Facet copy(Integer num, String str, String str2, String str3, Integer num2, List<SubFacet> list) {
        return new Facet(num, str, str2, str3, num2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Facet)) {
            return false;
        }
        Facet facet = (Facet) obj;
        return i.a(this.idFacet, facet.idFacet) && i.a(this.namaFacet1, facet.namaFacet1) && i.a(this.namaFacet2, facet.namaFacet2) && i.a(this.skor, facet.skor) && i.a(this.bobotMaksimum, facet.bobotMaksimum) && i.a(this.subFacet, facet.subFacet);
    }

    public final Integer getBobotMaksimum() {
        return this.bobotMaksimum;
    }

    public final Integer getIdFacet() {
        return this.idFacet;
    }

    public final String getNamaFacet1() {
        return this.namaFacet1;
    }

    public final String getNamaFacet2() {
        return this.namaFacet2;
    }

    public final String getSkor() {
        return this.skor;
    }

    public final List<SubFacet> getSubFacet() {
        return this.subFacet;
    }

    public int hashCode() {
        Integer num = this.idFacet;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.namaFacet1;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.namaFacet2;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.skor;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.bobotMaksimum;
        int hashCode5 = (hashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31;
        List<SubFacet> list = this.subFacet;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode5 + i;
    }

    public final void setBobotMaksimum(Integer num) {
        this.bobotMaksimum = num;
    }

    public final void setIdFacet(Integer num) {
        this.idFacet = num;
    }

    public final void setNamaFacet1(String str) {
        this.namaFacet1 = str;
    }

    public final void setNamaFacet2(String str) {
        this.namaFacet2 = str;
    }

    public final void setSkor(String str) {
        this.skor = str;
    }

    public final void setSubFacet(List<SubFacet> list) {
        this.subFacet = list;
    }

    public String toString() {
        StringBuilder s = a.s("Facet(idFacet=");
        s.append(this.idFacet);
        s.append(", namaFacet1=");
        s.append(this.namaFacet1);
        s.append(", namaFacet2=");
        s.append(this.namaFacet2);
        s.append(", skor=");
        s.append(this.skor);
        s.append(", bobotMaksimum=");
        s.append(this.bobotMaksimum);
        s.append(", subFacet=");
        s.append(this.subFacet);
        s.append(")");
        return s.toString();
    }
}
