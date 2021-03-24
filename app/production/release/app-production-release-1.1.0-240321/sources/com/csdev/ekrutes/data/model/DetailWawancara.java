package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class DetailWawancara {
    @b("alamat")
    private final String alamat;
    @b("deskripsi")
    private final String deskripsi;
    @b("id_perusahaan")
    private final String idPerusahaan;
    @b("id_undangan")
    private final String idUndangan;
    @b("judul_lowongan")
    private final String judulLowongan;
    @b("keterangan_alamat")
    private final String keteranganAlamat;
    @b("kontak")
    private final String kontak;
    @b("log_terakhir")
    private final String logTerakhir;
    @b("logo_perusahaan")
    private final String logoPerusahaan;
    @b("nama_perusahaan")
    private final String namaPerusahaan;
    @b("nama_pic")
    private final String namaPic;
    @b("timestamp")
    private final String timestamp;
    @b("waktu_mulai")
    private final String waktuMulai;
    @b("waktu_selesai")
    private final String waktuSelesai;

    public DetailWawancara(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        if (str == null) {
            i.f("idUndangan");
            throw null;
        } else if (str2 == null) {
            i.f("idPerusahaan");
            throw null;
        } else if (str3 == null) {
            i.f("namaPerusahaan");
            throw null;
        } else if (str5 == null) {
            i.f("judulLowongan");
            throw null;
        } else if (str6 == null) {
            i.f("timestamp");
            throw null;
        } else if (str7 == null) {
            i.f("namaPic");
            throw null;
        } else if (str8 == null) {
            i.f("kontak");
            throw null;
        } else if (str9 == null) {
            i.f("waktuMulai");
            throw null;
        } else if (str10 == null) {
            i.f("waktuSelesai");
            throw null;
        } else if (str11 == null) {
            i.f("alamat");
            throw null;
        } else if (str12 == null) {
            i.f("keteranganAlamat");
            throw null;
        } else if (str13 == null) {
            i.f("deskripsi");
            throw null;
        } else if (str14 != null) {
            this.idUndangan = str;
            this.idPerusahaan = str2;
            this.namaPerusahaan = str3;
            this.logoPerusahaan = str4;
            this.judulLowongan = str5;
            this.timestamp = str6;
            this.namaPic = str7;
            this.kontak = str8;
            this.waktuMulai = str9;
            this.waktuSelesai = str10;
            this.alamat = str11;
            this.keteranganAlamat = str12;
            this.deskripsi = str13;
            this.logTerakhir = str14;
        } else {
            i.f("logTerakhir");
            throw null;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DetailWawancara(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i, f fVar) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14);
    }

    public static /* synthetic */ DetailWawancara copy$default(DetailWawancara detailWawancara, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i, Object obj) {
        return detailWawancara.copy((i & 1) != 0 ? detailWawancara.idUndangan : str, (i & 2) != 0 ? detailWawancara.idPerusahaan : str2, (i & 4) != 0 ? detailWawancara.namaPerusahaan : str3, (i & 8) != 0 ? detailWawancara.logoPerusahaan : str4, (i & 16) != 0 ? detailWawancara.judulLowongan : str5, (i & 32) != 0 ? detailWawancara.timestamp : str6, (i & 64) != 0 ? detailWawancara.namaPic : str7, (i & 128) != 0 ? detailWawancara.kontak : str8, (i & 256) != 0 ? detailWawancara.waktuMulai : str9, (i & 512) != 0 ? detailWawancara.waktuSelesai : str10, (i & 1024) != 0 ? detailWawancara.alamat : str11, (i & 2048) != 0 ? detailWawancara.keteranganAlamat : str12, (i & 4096) != 0 ? detailWawancara.deskripsi : str13, (i & 8192) != 0 ? detailWawancara.logTerakhir : str14);
    }

    public final String component1() {
        return this.idUndangan;
    }

    public final String component10() {
        return this.waktuSelesai;
    }

    public final String component11() {
        return this.alamat;
    }

    public final String component12() {
        return this.keteranganAlamat;
    }

    public final String component13() {
        return this.deskripsi;
    }

    public final String component14() {
        return this.logTerakhir;
    }

    public final String component2() {
        return this.idPerusahaan;
    }

    public final String component3() {
        return this.namaPerusahaan;
    }

    public final String component4() {
        return this.logoPerusahaan;
    }

    public final String component5() {
        return this.judulLowongan;
    }

    public final String component6() {
        return this.timestamp;
    }

    public final String component7() {
        return this.namaPic;
    }

    public final String component8() {
        return this.kontak;
    }

    public final String component9() {
        return this.waktuMulai;
    }

    public final DetailWawancara copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        if (str == null) {
            i.f("idUndangan");
            throw null;
        } else if (str2 == null) {
            i.f("idPerusahaan");
            throw null;
        } else if (str3 == null) {
            i.f("namaPerusahaan");
            throw null;
        } else if (str5 == null) {
            i.f("judulLowongan");
            throw null;
        } else if (str6 == null) {
            i.f("timestamp");
            throw null;
        } else if (str7 == null) {
            i.f("namaPic");
            throw null;
        } else if (str8 == null) {
            i.f("kontak");
            throw null;
        } else if (str9 == null) {
            i.f("waktuMulai");
            throw null;
        } else if (str10 == null) {
            i.f("waktuSelesai");
            throw null;
        } else if (str11 == null) {
            i.f("alamat");
            throw null;
        } else if (str12 == null) {
            i.f("keteranganAlamat");
            throw null;
        } else if (str13 == null) {
            i.f("deskripsi");
            throw null;
        } else if (str14 != null) {
            return new DetailWawancara(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14);
        } else {
            i.f("logTerakhir");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailWawancara)) {
            return false;
        }
        DetailWawancara detailWawancara = (DetailWawancara) obj;
        return i.a(this.idUndangan, detailWawancara.idUndangan) && i.a(this.idPerusahaan, detailWawancara.idPerusahaan) && i.a(this.namaPerusahaan, detailWawancara.namaPerusahaan) && i.a(this.logoPerusahaan, detailWawancara.logoPerusahaan) && i.a(this.judulLowongan, detailWawancara.judulLowongan) && i.a(this.timestamp, detailWawancara.timestamp) && i.a(this.namaPic, detailWawancara.namaPic) && i.a(this.kontak, detailWawancara.kontak) && i.a(this.waktuMulai, detailWawancara.waktuMulai) && i.a(this.waktuSelesai, detailWawancara.waktuSelesai) && i.a(this.alamat, detailWawancara.alamat) && i.a(this.keteranganAlamat, detailWawancara.keteranganAlamat) && i.a(this.deskripsi, detailWawancara.deskripsi) && i.a(this.logTerakhir, detailWawancara.logTerakhir);
    }

    public final String getAlamat() {
        return this.alamat;
    }

    public final String getDeskripsi() {
        return this.deskripsi;
    }

    public final String getIdPerusahaan() {
        return this.idPerusahaan;
    }

    public final String getIdUndangan() {
        return this.idUndangan;
    }

    public final String getJudulLowongan() {
        return this.judulLowongan;
    }

    public final String getKeteranganAlamat() {
        return this.keteranganAlamat;
    }

    public final String getKontak() {
        return this.kontak;
    }

    public final String getLogTerakhir() {
        return this.logTerakhir;
    }

    public final String getLogoPerusahaan() {
        return this.logoPerusahaan;
    }

    public final String getNamaPerusahaan() {
        return this.namaPerusahaan;
    }

    public final String getNamaPic() {
        return this.namaPic;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getWaktuMulai() {
        return this.waktuMulai;
    }

    public final String getWaktuSelesai() {
        return this.waktuSelesai;
    }

    public int hashCode() {
        String str = this.idUndangan;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.idPerusahaan;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.namaPerusahaan;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.logoPerusahaan;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.judulLowongan;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.timestamp;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.namaPic;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.kontak;
        int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.waktuMulai;
        int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.waktuSelesai;
        int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.alamat;
        int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.keteranganAlamat;
        int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.deskripsi;
        int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.logTerakhir;
        if (str14 != null) {
            i = str14.hashCode();
        }
        return hashCode13 + i;
    }

    public String toString() {
        StringBuilder s = a.s("DetailWawancara(idUndangan=");
        s.append(this.idUndangan);
        s.append(", idPerusahaan=");
        s.append(this.idPerusahaan);
        s.append(", namaPerusahaan=");
        s.append(this.namaPerusahaan);
        s.append(", logoPerusahaan=");
        s.append(this.logoPerusahaan);
        s.append(", judulLowongan=");
        s.append(this.judulLowongan);
        s.append(", timestamp=");
        s.append(this.timestamp);
        s.append(", namaPic=");
        s.append(this.namaPic);
        s.append(", kontak=");
        s.append(this.kontak);
        s.append(", waktuMulai=");
        s.append(this.waktuMulai);
        s.append(", waktuSelesai=");
        s.append(this.waktuSelesai);
        s.append(", alamat=");
        s.append(this.alamat);
        s.append(", keteranganAlamat=");
        s.append(this.keteranganAlamat);
        s.append(", deskripsi=");
        s.append(this.deskripsi);
        s.append(", logTerakhir=");
        return a.l(s, this.logTerakhir, ")");
    }
}
