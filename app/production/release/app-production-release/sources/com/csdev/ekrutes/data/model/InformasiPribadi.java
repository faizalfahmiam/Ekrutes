package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class InformasiPribadi {
    @b("alamat_lengkap")
    private final String alamatLengkap;
    @b("email")
    private final String email;
    @b("id_kecamatan")
    private final int idKecamatan;
    @b("id_kota")
    private final int idKota;
    @b("id_provinsi")
    private final int idProvinsi;
    @b("id_user")
    private final String idUser;
    @b("jenis_kelamin")
    private final String jenisKelamin;
    @b("kode_pos")
    private final String kodePos;
    @b("nama_belakang")
    private final String namaBelakang;
    @b("nama_depan")
    private final String namaDepan;
    @b("nama_kecamatan")
    private final String namaKecamatan;
    @b("nama_kota")
    private final String namaKota;
    @b("nama_provinsi")
    private final String namaProvinsi;
    @b("notelpon")
    private final String notelpon;
    @b("tanggal_lahir")
    private final String tanggalLahir;
    @b("url_foto_profile")
    private final String urlFotoProfile;
    @b("url_foto_thumbnail")
    private final String urlFotoThumbnail;

    public InformasiPribadi(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        if (str == null) {
            i.f("idUser");
            throw null;
        } else if (str2 == null) {
            i.f("namaDepan");
            throw null;
        } else if (str3 == null) {
            i.f("namaBelakang");
            throw null;
        } else if (str6 == null) {
            i.f("namaProvinsi");
            throw null;
        } else if (str7 == null) {
            i.f("namaKota");
            throw null;
        } else if (str8 == null) {
            i.f("namaKecamatan");
            throw null;
        } else if (str9 == null) {
            i.f("alamatLengkap");
            throw null;
        } else if (str11 == null) {
            i.f("email");
            throw null;
        } else if (str12 == null) {
            i.f("notelpon");
            throw null;
        } else if (str13 == null) {
            i.f("urlFotoThumbnail");
            throw null;
        } else if (str14 != null) {
            this.idUser = str;
            this.namaDepan = str2;
            this.namaBelakang = str3;
            this.tanggalLahir = str4;
            this.jenisKelamin = str5;
            this.idProvinsi = i;
            this.idKota = i2;
            this.idKecamatan = i3;
            this.namaProvinsi = str6;
            this.namaKota = str7;
            this.namaKecamatan = str8;
            this.alamatLengkap = str9;
            this.kodePos = str10;
            this.email = str11;
            this.notelpon = str12;
            this.urlFotoThumbnail = str13;
            this.urlFotoProfile = str14;
        } else {
            i.f("urlFotoProfile");
            throw null;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InformasiPribadi(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i4, f fVar) {
        this(str, str2, str3, (i4 & 8) != 0 ? null : str4, (i4 & 16) != 0 ? null : str5, i, i2, i3, str6, str7, str8, str9, (i4 & 4096) != 0 ? null : str10, str11, str12, str13, str14);
    }

    public static /* synthetic */ InformasiPribadi copy$default(InformasiPribadi informasiPribadi, String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i4, Object obj) {
        return informasiPribadi.copy((i4 & 1) != 0 ? informasiPribadi.idUser : str, (i4 & 2) != 0 ? informasiPribadi.namaDepan : str2, (i4 & 4) != 0 ? informasiPribadi.namaBelakang : str3, (i4 & 8) != 0 ? informasiPribadi.tanggalLahir : str4, (i4 & 16) != 0 ? informasiPribadi.jenisKelamin : str5, (i4 & 32) != 0 ? informasiPribadi.idProvinsi : i, (i4 & 64) != 0 ? informasiPribadi.idKota : i2, (i4 & 128) != 0 ? informasiPribadi.idKecamatan : i3, (i4 & 256) != 0 ? informasiPribadi.namaProvinsi : str6, (i4 & 512) != 0 ? informasiPribadi.namaKota : str7, (i4 & 1024) != 0 ? informasiPribadi.namaKecamatan : str8, (i4 & 2048) != 0 ? informasiPribadi.alamatLengkap : str9, (i4 & 4096) != 0 ? informasiPribadi.kodePos : str10, (i4 & 8192) != 0 ? informasiPribadi.email : str11, (i4 & 16384) != 0 ? informasiPribadi.notelpon : str12, (i4 & 32768) != 0 ? informasiPribadi.urlFotoThumbnail : str13, (i4 & 65536) != 0 ? informasiPribadi.urlFotoProfile : str14);
    }

    public final String component1() {
        return this.idUser;
    }

    public final String component10() {
        return this.namaKota;
    }

    public final String component11() {
        return this.namaKecamatan;
    }

    public final String component12() {
        return this.alamatLengkap;
    }

    public final String component13() {
        return this.kodePos;
    }

    public final String component14() {
        return this.email;
    }

    public final String component15() {
        return this.notelpon;
    }

    public final String component16() {
        return this.urlFotoThumbnail;
    }

    public final String component17() {
        return this.urlFotoProfile;
    }

    public final String component2() {
        return this.namaDepan;
    }

    public final String component3() {
        return this.namaBelakang;
    }

    public final String component4() {
        return this.tanggalLahir;
    }

    public final String component5() {
        return this.jenisKelamin;
    }

    public final int component6() {
        return this.idProvinsi;
    }

    public final int component7() {
        return this.idKota;
    }

    public final int component8() {
        return this.idKecamatan;
    }

    public final String component9() {
        return this.namaProvinsi;
    }

    public final InformasiPribadi copy(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        if (str == null) {
            i.f("idUser");
            throw null;
        } else if (str2 == null) {
            i.f("namaDepan");
            throw null;
        } else if (str3 == null) {
            i.f("namaBelakang");
            throw null;
        } else if (str6 == null) {
            i.f("namaProvinsi");
            throw null;
        } else if (str7 == null) {
            i.f("namaKota");
            throw null;
        } else if (str8 == null) {
            i.f("namaKecamatan");
            throw null;
        } else if (str9 == null) {
            i.f("alamatLengkap");
            throw null;
        } else if (str11 == null) {
            i.f("email");
            throw null;
        } else if (str12 == null) {
            i.f("notelpon");
            throw null;
        } else if (str13 == null) {
            i.f("urlFotoThumbnail");
            throw null;
        } else if (str14 != null) {
            return new InformasiPribadi(str, str2, str3, str4, str5, i, i2, i3, str6, str7, str8, str9, str10, str11, str12, str13, str14);
        } else {
            i.f("urlFotoProfile");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InformasiPribadi)) {
            return false;
        }
        InformasiPribadi informasiPribadi = (InformasiPribadi) obj;
        return i.a(this.idUser, informasiPribadi.idUser) && i.a(this.namaDepan, informasiPribadi.namaDepan) && i.a(this.namaBelakang, informasiPribadi.namaBelakang) && i.a(this.tanggalLahir, informasiPribadi.tanggalLahir) && i.a(this.jenisKelamin, informasiPribadi.jenisKelamin) && this.idProvinsi == informasiPribadi.idProvinsi && this.idKota == informasiPribadi.idKota && this.idKecamatan == informasiPribadi.idKecamatan && i.a(this.namaProvinsi, informasiPribadi.namaProvinsi) && i.a(this.namaKota, informasiPribadi.namaKota) && i.a(this.namaKecamatan, informasiPribadi.namaKecamatan) && i.a(this.alamatLengkap, informasiPribadi.alamatLengkap) && i.a(this.kodePos, informasiPribadi.kodePos) && i.a(this.email, informasiPribadi.email) && i.a(this.notelpon, informasiPribadi.notelpon) && i.a(this.urlFotoThumbnail, informasiPribadi.urlFotoThumbnail) && i.a(this.urlFotoProfile, informasiPribadi.urlFotoProfile);
    }

    public final String getAlamatLengkap() {
        return this.alamatLengkap;
    }

    public final String getEmail() {
        return this.email;
    }

    public final int getIdKecamatan() {
        return this.idKecamatan;
    }

    public final int getIdKota() {
        return this.idKota;
    }

    public final int getIdProvinsi() {
        return this.idProvinsi;
    }

    public final String getIdUser() {
        return this.idUser;
    }

    public final String getJenisKelamin() {
        return this.jenisKelamin;
    }

    public final String getKodePos() {
        return this.kodePos;
    }

    public final String getNamaBelakang() {
        return this.namaBelakang;
    }

    public final String getNamaDepan() {
        return this.namaDepan;
    }

    public final String getNamaKecamatan() {
        return this.namaKecamatan;
    }

    public final String getNamaKota() {
        return this.namaKota;
    }

    public final String getNamaProvinsi() {
        return this.namaProvinsi;
    }

    public final String getNotelpon() {
        return this.notelpon;
    }

    public final String getTanggalLahir() {
        return this.tanggalLahir;
    }

    public final String getUrlFotoProfile() {
        return this.urlFotoProfile;
    }

    public final String getUrlFotoThumbnail() {
        return this.urlFotoThumbnail;
    }

    public int hashCode() {
        String str = this.idUser;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaDepan;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.namaBelakang;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.tanggalLahir;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.jenisKelamin;
        int hashCode5 = (((((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.idProvinsi) * 31) + this.idKota) * 31) + this.idKecamatan) * 31;
        String str6 = this.namaProvinsi;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.namaKota;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.namaKecamatan;
        int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.alamatLengkap;
        int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.kodePos;
        int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.email;
        int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.notelpon;
        int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.urlFotoThumbnail;
        int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.urlFotoProfile;
        if (str14 != null) {
            i = str14.hashCode();
        }
        return hashCode13 + i;
    }

    public String toString() {
        StringBuilder s = a.s("InformasiPribadi(idUser=");
        s.append(this.idUser);
        s.append(", namaDepan=");
        s.append(this.namaDepan);
        s.append(", namaBelakang=");
        s.append(this.namaBelakang);
        s.append(", tanggalLahir=");
        s.append(this.tanggalLahir);
        s.append(", jenisKelamin=");
        s.append(this.jenisKelamin);
        s.append(", idProvinsi=");
        s.append(this.idProvinsi);
        s.append(", idKota=");
        s.append(this.idKota);
        s.append(", idKecamatan=");
        s.append(this.idKecamatan);
        s.append(", namaProvinsi=");
        s.append(this.namaProvinsi);
        s.append(", namaKota=");
        s.append(this.namaKota);
        s.append(", namaKecamatan=");
        s.append(this.namaKecamatan);
        s.append(", alamatLengkap=");
        s.append(this.alamatLengkap);
        s.append(", kodePos=");
        s.append(this.kodePos);
        s.append(", email=");
        s.append(this.email);
        s.append(", notelpon=");
        s.append(this.notelpon);
        s.append(", urlFotoThumbnail=");
        s.append(this.urlFotoThumbnail);
        s.append(", urlFotoProfile=");
        return a.l(s, this.urlFotoProfile, ")");
    }
}
