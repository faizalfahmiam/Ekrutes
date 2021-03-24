package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.i;

public final class BasicTes {
    @b("id_sesi")
    private final String idSesi;
    @b("nama")
    private final String nama;
    @b("status_test")
    private final String statusTest;
    @b("url_icon")
    private final String urlIcon;
    @b("url")
    private final String urlTes;

    public BasicTes(String str, String str2, String str3, String str4, String str5) {
        if (str == null) {
            i.f("idSesi");
            throw null;
        } else if (str2 == null) {
            i.f("nama");
            throw null;
        } else if (str3 == null) {
            i.f("urlIcon");
            throw null;
        } else if (str4 == null) {
            i.f("urlTes");
            throw null;
        } else if (str5 != null) {
            this.idSesi = str;
            this.nama = str2;
            this.urlIcon = str3;
            this.urlTes = str4;
            this.statusTest = str5;
        } else {
            i.f("statusTest");
            throw null;
        }
    }

    public static /* synthetic */ BasicTes copy$default(BasicTes basicTes, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = basicTes.idSesi;
        }
        if ((i & 2) != 0) {
            str2 = basicTes.nama;
        }
        if ((i & 4) != 0) {
            str3 = basicTes.urlIcon;
        }
        if ((i & 8) != 0) {
            str4 = basicTes.urlTes;
        }
        if ((i & 16) != 0) {
            str5 = basicTes.statusTest;
        }
        return basicTes.copy(str, str2, str3, str4, str5);
    }

    public final String component1() {
        return this.idSesi;
    }

    public final String component2() {
        return this.nama;
    }

    public final String component3() {
        return this.urlIcon;
    }

    public final String component4() {
        return this.urlTes;
    }

    public final String component5() {
        return this.statusTest;
    }

    public final BasicTes copy(String str, String str2, String str3, String str4, String str5) {
        if (str == null) {
            i.f("idSesi");
            throw null;
        } else if (str2 == null) {
            i.f("nama");
            throw null;
        } else if (str3 == null) {
            i.f("urlIcon");
            throw null;
        } else if (str4 == null) {
            i.f("urlTes");
            throw null;
        } else if (str5 != null) {
            return new BasicTes(str, str2, str3, str4, str5);
        } else {
            i.f("statusTest");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasicTes)) {
            return false;
        }
        BasicTes basicTes = (BasicTes) obj;
        return i.a(this.idSesi, basicTes.idSesi) && i.a(this.nama, basicTes.nama) && i.a(this.urlIcon, basicTes.urlIcon) && i.a(this.urlTes, basicTes.urlTes) && i.a(this.statusTest, basicTes.statusTest);
    }

    public final String getIdSesi() {
        return this.idSesi;
    }

    public final String getNama() {
        return this.nama;
    }

    public final String getStatusTest() {
        return this.statusTest;
    }

    public final String getUrlIcon() {
        return this.urlIcon;
    }

    public final String getUrlTes() {
        return this.urlTes;
    }

    public int hashCode() {
        String str = this.idSesi;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.nama;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.urlIcon;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.urlTes;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.statusTest;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }

    public String toString() {
        StringBuilder s = a.s("BasicTes(idSesi=");
        s.append(this.idSesi);
        s.append(", nama=");
        s.append(this.nama);
        s.append(", urlIcon=");
        s.append(this.urlIcon);
        s.append(", urlTes=");
        s.append(this.urlTes);
        s.append(", statusTest=");
        return a.l(s, this.statusTest, ")");
    }
}
