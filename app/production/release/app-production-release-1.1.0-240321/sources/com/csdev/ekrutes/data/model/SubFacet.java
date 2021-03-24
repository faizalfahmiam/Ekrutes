package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class SubFacet {
    @b("id_sub_facet")
    private Integer idSubFacet;
    @b("nama_sub_facet_1")
    private String namaSubFacet1;
    @b("nama_sub_facet_2")
    private String namaSubFacet2;
    @b("skor")
    private Integer skor;

    public SubFacet() {
        this(null, null, null, null, 15, null);
    }

    public SubFacet(Integer num, String str, String str2, Integer num2) {
        this.idSubFacet = num;
        this.namaSubFacet1 = str;
        this.namaSubFacet2 = str2;
        this.skor = num2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubFacet(Integer num, String str, String str2, Integer num2, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num2);
    }

    public static /* synthetic */ SubFacet copy$default(SubFacet subFacet, Integer num, String str, String str2, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = subFacet.idSubFacet;
        }
        if ((i & 2) != 0) {
            str = subFacet.namaSubFacet1;
        }
        if ((i & 4) != 0) {
            str2 = subFacet.namaSubFacet2;
        }
        if ((i & 8) != 0) {
            num2 = subFacet.skor;
        }
        return subFacet.copy(num, str, str2, num2);
    }

    public final Integer component1() {
        return this.idSubFacet;
    }

    public final String component2() {
        return this.namaSubFacet1;
    }

    public final String component3() {
        return this.namaSubFacet2;
    }

    public final Integer component4() {
        return this.skor;
    }

    public final SubFacet copy(Integer num, String str, String str2, Integer num2) {
        return new SubFacet(num, str, str2, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubFacet)) {
            return false;
        }
        SubFacet subFacet = (SubFacet) obj;
        return i.a(this.idSubFacet, subFacet.idSubFacet) && i.a(this.namaSubFacet1, subFacet.namaSubFacet1) && i.a(this.namaSubFacet2, subFacet.namaSubFacet2) && i.a(this.skor, subFacet.skor);
    }

    public final Integer getIdSubFacet() {
        return this.idSubFacet;
    }

    public final String getNamaSubFacet1() {
        return this.namaSubFacet1;
    }

    public final String getNamaSubFacet2() {
        return this.namaSubFacet2;
    }

    public final Integer getSkor() {
        return this.skor;
    }

    public int hashCode() {
        Integer num = this.idSubFacet;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.namaSubFacet1;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.namaSubFacet2;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num2 = this.skor;
        if (num2 != null) {
            i = num2.hashCode();
        }
        return hashCode3 + i;
    }

    public final void setIdSubFacet(Integer num) {
        this.idSubFacet = num;
    }

    public final void setNamaSubFacet1(String str) {
        this.namaSubFacet1 = str;
    }

    public final void setNamaSubFacet2(String str) {
        this.namaSubFacet2 = str;
    }

    public final void setSkor(Integer num) {
        this.skor = num;
    }

    public String toString() {
        StringBuilder s = a.s("SubFacet(idSubFacet=");
        s.append(this.idSubFacet);
        s.append(", namaSubFacet1=");
        s.append(this.namaSubFacet1);
        s.append(", namaSubFacet2=");
        s.append(this.namaSubFacet2);
        s.append(", skor=");
        s.append(this.skor);
        s.append(")");
        return s.toString();
    }
}
