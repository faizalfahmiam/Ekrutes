package com.csdev.ekrutes.data.model;

import java.util.List;
import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Home {
    @b("jadwal_undangan_terdekat")
    private String jadwalUndanganTerdekat;
    @b("jumlah_bookmark")
    private Integer jumlahBookmark;
    @b("jumlah_lamaran")
    private Integer jumlahLamaran;
    @b("jumlah_undangan")
    private Integer jumlahUndangan;
    @b("nama")
    private String nama;
    @b("pengalaman")
    private String pengalaman;
    @b("persentase")
    private Integer persentase;
    @b("skor")
    private List<Skor> skor;
    @b("url_foto")
    private String urlFoto;

    public Home() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public Home(String str, String str2, String str3, Integer num, Integer num2, Integer num3, Integer num4, String str4, List<Skor> list) {
        this.nama = str;
        this.urlFoto = str2;
        this.pengalaman = str3;
        this.jumlahLamaran = num;
        this.jumlahBookmark = num2;
        this.persentase = num3;
        this.jumlahUndangan = num4;
        this.jadwalUndanganTerdekat = str4;
        this.skor = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Home(String str, String str2, String str3, Integer num, Integer num2, Integer num3, Integer num4, String str4, List list, int i, f fVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : num4, (i & 128) != 0 ? null : str4, (i & 256) == 0 ? list : null);
    }

    public static /* synthetic */ Home copy$default(Home home, String str, String str2, String str3, Integer num, Integer num2, Integer num3, Integer num4, String str4, List list, int i, Object obj) {
        return home.copy((i & 1) != 0 ? home.nama : str, (i & 2) != 0 ? home.urlFoto : str2, (i & 4) != 0 ? home.pengalaman : str3, (i & 8) != 0 ? home.jumlahLamaran : num, (i & 16) != 0 ? home.jumlahBookmark : num2, (i & 32) != 0 ? home.persentase : num3, (i & 64) != 0 ? home.jumlahUndangan : num4, (i & 128) != 0 ? home.jadwalUndanganTerdekat : str4, (i & 256) != 0 ? home.skor : list);
    }

    public final String component1() {
        return this.nama;
    }

    public final String component2() {
        return this.urlFoto;
    }

    public final String component3() {
        return this.pengalaman;
    }

    public final Integer component4() {
        return this.jumlahLamaran;
    }

    public final Integer component5() {
        return this.jumlahBookmark;
    }

    public final Integer component6() {
        return this.persentase;
    }

    public final Integer component7() {
        return this.jumlahUndangan;
    }

    public final String component8() {
        return this.jadwalUndanganTerdekat;
    }

    public final List<Skor> component9() {
        return this.skor;
    }

    public final Home copy(String str, String str2, String str3, Integer num, Integer num2, Integer num3, Integer num4, String str4, List<Skor> list) {
        return new Home(str, str2, str3, num, num2, num3, num4, str4, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Home)) {
            return false;
        }
        Home home = (Home) obj;
        return i.a(this.nama, home.nama) && i.a(this.urlFoto, home.urlFoto) && i.a(this.pengalaman, home.pengalaman) && i.a(this.jumlahLamaran, home.jumlahLamaran) && i.a(this.jumlahBookmark, home.jumlahBookmark) && i.a(this.persentase, home.persentase) && i.a(this.jumlahUndangan, home.jumlahUndangan) && i.a(this.jadwalUndanganTerdekat, home.jadwalUndanganTerdekat) && i.a(this.skor, home.skor);
    }

    public final String getJadwalUndanganTerdekat() {
        return this.jadwalUndanganTerdekat;
    }

    public final Integer getJumlahBookmark() {
        return this.jumlahBookmark;
    }

    public final Integer getJumlahLamaran() {
        return this.jumlahLamaran;
    }

    public final Integer getJumlahUndangan() {
        return this.jumlahUndangan;
    }

    public final String getNama() {
        return this.nama;
    }

    public final String getPengalaman() {
        return this.pengalaman;
    }

    public final Integer getPersentase() {
        return this.persentase;
    }

    public final List<Skor> getSkor() {
        return this.skor;
    }

    public final String getUrlFoto() {
        return this.urlFoto;
    }

    public int hashCode() {
        String str = this.nama;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.urlFoto;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.pengalaman;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num = this.jumlahLamaran;
        int hashCode4 = (hashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.jumlahBookmark;
        int hashCode5 = (hashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.persentase;
        int hashCode6 = (hashCode5 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.jumlahUndangan;
        int hashCode7 = (hashCode6 + (num4 != null ? num4.hashCode() : 0)) * 31;
        String str4 = this.jadwalUndanganTerdekat;
        int hashCode8 = (hashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31;
        List<Skor> list = this.skor;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode8 + i;
    }

    public final void setJadwalUndanganTerdekat(String str) {
        this.jadwalUndanganTerdekat = str;
    }

    public final void setJumlahBookmark(Integer num) {
        this.jumlahBookmark = num;
    }

    public final void setJumlahLamaran(Integer num) {
        this.jumlahLamaran = num;
    }

    public final void setJumlahUndangan(Integer num) {
        this.jumlahUndangan = num;
    }

    public final void setNama(String str) {
        this.nama = str;
    }

    public final void setPengalaman(String str) {
        this.pengalaman = str;
    }

    public final void setPersentase(Integer num) {
        this.persentase = num;
    }

    public final void setSkor(List<Skor> list) {
        this.skor = list;
    }

    public final void setUrlFoto(String str) {
        this.urlFoto = str;
    }

    public String toString() {
        StringBuilder s = a.s("Home(nama=");
        s.append(this.nama);
        s.append(", urlFoto=");
        s.append(this.urlFoto);
        s.append(", pengalaman=");
        s.append(this.pengalaman);
        s.append(", jumlahLamaran=");
        s.append(this.jumlahLamaran);
        s.append(", jumlahBookmark=");
        s.append(this.jumlahBookmark);
        s.append(", persentase=");
        s.append(this.persentase);
        s.append(", jumlahUndangan=");
        s.append(this.jumlahUndangan);
        s.append(", jadwalUndanganTerdekat=");
        s.append(this.jadwalUndanganTerdekat);
        s.append(", skor=");
        s.append(this.skor);
        s.append(")");
        return s.toString();
    }
}
