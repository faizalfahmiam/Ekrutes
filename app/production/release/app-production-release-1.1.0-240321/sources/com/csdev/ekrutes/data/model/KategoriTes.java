package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.i;

public final class KategoriTes {
    @b("id_kategori")
    private final String idKategori;
    @b("jumlah_soal")
    private final String jumlahSoal;
    @b("nama")
    private final String nama;

    public KategoriTes(String str, String str2, String str3) {
        if (str == null) {
            i.f("idKategori");
            throw null;
        } else if (str2 == null) {
            i.f("nama");
            throw null;
        } else if (str3 != null) {
            this.idKategori = str;
            this.nama = str2;
            this.jumlahSoal = str3;
        } else {
            i.f("jumlahSoal");
            throw null;
        }
    }

    public static /* synthetic */ KategoriTes copy$default(KategoriTes kategoriTes, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kategoriTes.idKategori;
        }
        if ((i & 2) != 0) {
            str2 = kategoriTes.nama;
        }
        if ((i & 4) != 0) {
            str3 = kategoriTes.jumlahSoal;
        }
        return kategoriTes.copy(str, str2, str3);
    }

    public final String component1() {
        return this.idKategori;
    }

    public final String component2() {
        return this.nama;
    }

    public final String component3() {
        return this.jumlahSoal;
    }

    public final KategoriTes copy(String str, String str2, String str3) {
        if (str == null) {
            i.f("idKategori");
            throw null;
        } else if (str2 == null) {
            i.f("nama");
            throw null;
        } else if (str3 != null) {
            return new KategoriTes(str, str2, str3);
        } else {
            i.f("jumlahSoal");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KategoriTes)) {
            return false;
        }
        KategoriTes kategoriTes = (KategoriTes) obj;
        return i.a(this.idKategori, kategoriTes.idKategori) && i.a(this.nama, kategoriTes.nama) && i.a(this.jumlahSoal, kategoriTes.jumlahSoal);
    }

    public final String getIdKategori() {
        return this.idKategori;
    }

    public final String getJumlahSoal() {
        return this.jumlahSoal;
    }

    public final String getNama() {
        return this.nama;
    }

    public int hashCode() {
        String str = this.idKategori;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.nama;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.jumlahSoal;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        StringBuilder s = a.s("KategoriTes(idKategori=");
        s.append(this.idKategori);
        s.append(", nama=");
        s.append(this.nama);
        s.append(", jumlahSoal=");
        return a.l(s, this.jumlahSoal, ")");
    }
}
