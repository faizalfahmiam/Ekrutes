package com.csdev.ekrutes.data.model;

import java.util.List;
import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.i;

public final class DetailTes {
    @b("deskripsi")
    private final String deskripsi;
    @b("id_sesi")
    private final String idSesi;
    @b("judul")
    private final String judul;
    @b("kategori")
    private final List<KategoriTes> kategori;
    @b("url")
    private final String url;

    public DetailTes(String str, String str2, String str3, List<KategoriTes> list, String str4) {
        if (str == null) {
            i.f("idSesi");
            throw null;
        } else if (str2 == null) {
            i.f("judul");
            throw null;
        } else if (str3 == null) {
            i.f("deskripsi");
            throw null;
        } else if (list == null) {
            i.f("kategori");
            throw null;
        } else if (str4 != null) {
            this.idSesi = str;
            this.judul = str2;
            this.deskripsi = str3;
            this.kategori = list;
            this.url = str4;
        } else {
            i.f("url");
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.csdev.ekrutes.data.model.DetailTes */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetailTes copy$default(DetailTes detailTes, String str, String str2, String str3, List list, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = detailTes.idSesi;
        }
        if ((i & 2) != 0) {
            str2 = detailTes.judul;
        }
        if ((i & 4) != 0) {
            str3 = detailTes.deskripsi;
        }
        if ((i & 8) != 0) {
            list = detailTes.kategori;
        }
        if ((i & 16) != 0) {
            str4 = detailTes.url;
        }
        return detailTes.copy(str, str2, str3, list, str4);
    }

    public final String component1() {
        return this.idSesi;
    }

    public final String component2() {
        return this.judul;
    }

    public final String component3() {
        return this.deskripsi;
    }

    public final List<KategoriTes> component4() {
        return this.kategori;
    }

    public final String component5() {
        return this.url;
    }

    public final DetailTes copy(String str, String str2, String str3, List<KategoriTes> list, String str4) {
        if (str == null) {
            i.f("idSesi");
            throw null;
        } else if (str2 == null) {
            i.f("judul");
            throw null;
        } else if (str3 == null) {
            i.f("deskripsi");
            throw null;
        } else if (list == null) {
            i.f("kategori");
            throw null;
        } else if (str4 != null) {
            return new DetailTes(str, str2, str3, list, str4);
        } else {
            i.f("url");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailTes)) {
            return false;
        }
        DetailTes detailTes = (DetailTes) obj;
        return i.a(this.idSesi, detailTes.idSesi) && i.a(this.judul, detailTes.judul) && i.a(this.deskripsi, detailTes.deskripsi) && i.a(this.kategori, detailTes.kategori) && i.a(this.url, detailTes.url);
    }

    public final String getDeskripsi() {
        return this.deskripsi;
    }

    public final String getIdSesi() {
        return this.idSesi;
    }

    public final String getJudul() {
        return this.judul;
    }

    public final List<KategoriTes> getKategori() {
        return this.kategori;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.idSesi;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.judul;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.deskripsi;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<KategoriTes> list = this.kategori;
        int hashCode4 = (hashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        String str4 = this.url;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode4 + i;
    }

    public String toString() {
        StringBuilder s = a.s("DetailTes(idSesi=");
        s.append(this.idSesi);
        s.append(", judul=");
        s.append(this.judul);
        s.append(", deskripsi=");
        s.append(this.deskripsi);
        s.append(", kategori=");
        s.append(this.kategori);
        s.append(", url=");
        return a.l(s, this.url, ")");
    }
}
