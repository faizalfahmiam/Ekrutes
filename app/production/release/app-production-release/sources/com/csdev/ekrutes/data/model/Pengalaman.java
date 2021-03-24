package com.csdev.ekrutes.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.i;
import n0.z.c.f;

public final class Pengalaman implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @b("akhir_bekerja")
    private String akhirBekerja;
    @b("created_at")
    private String createdAt;
    @b("custom_jabatan")
    private String customJabatan;
    @b("deskripsi")
    private String deskripsi;
    @b("id_industri_ref")
    private Integer idIndustriRef;
    @b("id_jabatan_fungsional_ref")
    private Integer idJabatanFungsionalRef;
    @b("id_mata_uang_ref")
    private Integer idMataUangRef;
    @b("id_negara")
    private Integer idNegara;
    @b("id_perusahaan")
    private Integer idPerusahaan;
    @b("id_posisi")
    private Integer idPosisi;
    @b("id_user")
    private Integer idUser;
    @b("id_user_pengalaman")
    private Integer idUserPengalaman;
    @b("is_deleted")
    private Integer isDeleted;
    @b("jabatan_struktural")
    private String jabatanStruktural;
    @b("mulai_bekerja")
    private String mulaiBekerja;
    @b("nama_perusahaan")
    private String namaPerusahaan;
    @b("nominal")
    private String nominal;
    @b("posisi_kerja")
    private String posisiKerja;
    @b("status_kerja")
    private Integer statusKerja;
    @b("total_tahun_bekerja")
    private String totalTahunBekerja;

    @i(d1 = {}, d2 = {}, mv = {1, 4, 0})
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Integer num = null;
            if (parcel != null) {
                Integer valueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                Integer valueOf2 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                Integer valueOf3 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                String readString = parcel.readString();
                Integer valueOf4 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                Integer valueOf5 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                Integer valueOf6 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                Integer valueOf7 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                Integer valueOf8 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                String readString9 = parcel.readString();
                Integer valueOf9 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                String readString10 = parcel.readString();
                if (parcel.readInt() != 0) {
                    num = Integer.valueOf(parcel.readInt());
                }
                return new Pengalaman(valueOf, valueOf2, valueOf3, readString, valueOf4, valueOf5, valueOf6, valueOf7, readString2, readString3, valueOf8, readString4, readString5, readString6, readString7, readString8, readString9, valueOf9, readString10, num);
            }
            n0.z.c.i.f("in");
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new Pengalaman[i];
        }
    }

    public Pengalaman() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public Pengalaman(Integer num, Integer num2, Integer num3, String str, Integer num4, Integer num5, Integer num6, Integer num7, String str2, String str3, Integer num8, String str4, String str5, String str6, String str7, String str8, String str9, Integer num9, String str10, Integer num10) {
        this.idUserPengalaman = num;
        this.idUser = num2;
        this.idPerusahaan = num3;
        this.namaPerusahaan = str;
        this.idIndustriRef = num4;
        this.idJabatanFungsionalRef = num5;
        this.idNegara = num6;
        this.idMataUangRef = num7;
        this.jabatanStruktural = str2;
        this.posisiKerja = str3;
        this.idPosisi = num8;
        this.customJabatan = str4;
        this.nominal = str5;
        this.deskripsi = str6;
        this.mulaiBekerja = str7;
        this.akhirBekerja = str8;
        this.totalTahunBekerja = str9;
        this.statusKerja = num9;
        this.createdAt = str10;
        this.isDeleted = num10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Pengalaman(Integer num, Integer num2, Integer num3, String str, Integer num4, Integer num5, Integer num6, Integer num7, String str2, String str3, Integer num8, String str4, String str5, String str6, String str7, String str8, String str9, Integer num9, String str10, Integer num10, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : num4, (i & 32) != 0 ? null : num5, (i & 64) != 0 ? null : num6, (i & 128) != 0 ? null : num7, (i & 256) != 0 ? null : str2, (i & 512) != 0 ? null : str3, (i & 1024) != 0 ? null : num8, (i & 2048) != 0 ? null : str4, (i & 4096) != 0 ? null : str5, (i & 8192) != 0 ? null : str6, (i & 16384) != 0 ? null : str7, (i & 32768) != 0 ? null : str8, (i & 65536) != 0 ? null : str9, (i & 131072) != 0 ? null : num9, (i & 262144) != 0 ? null : str10, (i & 524288) != 0 ? null : num10);
    }

    public static /* synthetic */ Pengalaman copy$default(Pengalaman pengalaman, Integer num, Integer num2, Integer num3, String str, Integer num4, Integer num5, Integer num6, Integer num7, String str2, String str3, Integer num8, String str4, String str5, String str6, String str7, String str8, String str9, Integer num9, String str10, Integer num10, int i, Object obj) {
        return pengalaman.copy((i & 1) != 0 ? pengalaman.idUserPengalaman : num, (i & 2) != 0 ? pengalaman.idUser : num2, (i & 4) != 0 ? pengalaman.idPerusahaan : num3, (i & 8) != 0 ? pengalaman.namaPerusahaan : str, (i & 16) != 0 ? pengalaman.idIndustriRef : num4, (i & 32) != 0 ? pengalaman.idJabatanFungsionalRef : num5, (i & 64) != 0 ? pengalaman.idNegara : num6, (i & 128) != 0 ? pengalaman.idMataUangRef : num7, (i & 256) != 0 ? pengalaman.jabatanStruktural : str2, (i & 512) != 0 ? pengalaman.posisiKerja : str3, (i & 1024) != 0 ? pengalaman.idPosisi : num8, (i & 2048) != 0 ? pengalaman.customJabatan : str4, (i & 4096) != 0 ? pengalaman.nominal : str5, (i & 8192) != 0 ? pengalaman.deskripsi : str6, (i & 16384) != 0 ? pengalaman.mulaiBekerja : str7, (i & 32768) != 0 ? pengalaman.akhirBekerja : str8, (i & 65536) != 0 ? pengalaman.totalTahunBekerja : str9, (i & 131072) != 0 ? pengalaman.statusKerja : num9, (i & 262144) != 0 ? pengalaman.createdAt : str10, (i & 524288) != 0 ? pengalaman.isDeleted : num10);
    }

    public final Integer component1() {
        return this.idUserPengalaman;
    }

    public final String component10() {
        return this.posisiKerja;
    }

    public final Integer component11() {
        return this.idPosisi;
    }

    public final String component12() {
        return this.customJabatan;
    }

    public final String component13() {
        return this.nominal;
    }

    public final String component14() {
        return this.deskripsi;
    }

    public final String component15() {
        return this.mulaiBekerja;
    }

    public final String component16() {
        return this.akhirBekerja;
    }

    public final String component17() {
        return this.totalTahunBekerja;
    }

    public final Integer component18() {
        return this.statusKerja;
    }

    public final String component19() {
        return this.createdAt;
    }

    public final Integer component2() {
        return this.idUser;
    }

    public final Integer component20() {
        return this.isDeleted;
    }

    public final Integer component3() {
        return this.idPerusahaan;
    }

    public final String component4() {
        return this.namaPerusahaan;
    }

    public final Integer component5() {
        return this.idIndustriRef;
    }

    public final Integer component6() {
        return this.idJabatanFungsionalRef;
    }

    public final Integer component7() {
        return this.idNegara;
    }

    public final Integer component8() {
        return this.idMataUangRef;
    }

    public final String component9() {
        return this.jabatanStruktural;
    }

    public final Pengalaman copy(Integer num, Integer num2, Integer num3, String str, Integer num4, Integer num5, Integer num6, Integer num7, String str2, String str3, Integer num8, String str4, String str5, String str6, String str7, String str8, String str9, Integer num9, String str10, Integer num10) {
        return new Pengalaman(num, num2, num3, str, num4, num5, num6, num7, str2, str3, num8, str4, str5, str6, str7, str8, str9, num9, str10, num10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pengalaman)) {
            return false;
        }
        Pengalaman pengalaman = (Pengalaman) obj;
        return n0.z.c.i.a(this.idUserPengalaman, pengalaman.idUserPengalaman) && n0.z.c.i.a(this.idUser, pengalaman.idUser) && n0.z.c.i.a(this.idPerusahaan, pengalaman.idPerusahaan) && n0.z.c.i.a(this.namaPerusahaan, pengalaman.namaPerusahaan) && n0.z.c.i.a(this.idIndustriRef, pengalaman.idIndustriRef) && n0.z.c.i.a(this.idJabatanFungsionalRef, pengalaman.idJabatanFungsionalRef) && n0.z.c.i.a(this.idNegara, pengalaman.idNegara) && n0.z.c.i.a(this.idMataUangRef, pengalaman.idMataUangRef) && n0.z.c.i.a(this.jabatanStruktural, pengalaman.jabatanStruktural) && n0.z.c.i.a(this.posisiKerja, pengalaman.posisiKerja) && n0.z.c.i.a(this.idPosisi, pengalaman.idPosisi) && n0.z.c.i.a(this.customJabatan, pengalaman.customJabatan) && n0.z.c.i.a(this.nominal, pengalaman.nominal) && n0.z.c.i.a(this.deskripsi, pengalaman.deskripsi) && n0.z.c.i.a(this.mulaiBekerja, pengalaman.mulaiBekerja) && n0.z.c.i.a(this.akhirBekerja, pengalaman.akhirBekerja) && n0.z.c.i.a(this.totalTahunBekerja, pengalaman.totalTahunBekerja) && n0.z.c.i.a(this.statusKerja, pengalaman.statusKerja) && n0.z.c.i.a(this.createdAt, pengalaman.createdAt) && n0.z.c.i.a(this.isDeleted, pengalaman.isDeleted);
    }

    public final String getAkhirBekerja() {
        return this.akhirBekerja;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getCustomJabatan() {
        return this.customJabatan;
    }

    public final String getDeskripsi() {
        return this.deskripsi;
    }

    public final Integer getIdIndustriRef() {
        return this.idIndustriRef;
    }

    public final Integer getIdJabatanFungsionalRef() {
        return this.idJabatanFungsionalRef;
    }

    public final Integer getIdMataUangRef() {
        return this.idMataUangRef;
    }

    public final Integer getIdNegara() {
        return this.idNegara;
    }

    public final Integer getIdPerusahaan() {
        return this.idPerusahaan;
    }

    public final Integer getIdPosisi() {
        return this.idPosisi;
    }

    public final Integer getIdUser() {
        return this.idUser;
    }

    public final Integer getIdUserPengalaman() {
        return this.idUserPengalaman;
    }

    public final String getJabatanStruktural() {
        return this.jabatanStruktural;
    }

    public final String getMulaiBekerja() {
        return this.mulaiBekerja;
    }

    public final String getNamaPerusahaan() {
        return this.namaPerusahaan;
    }

    public final String getNominal() {
        return this.nominal;
    }

    public final String getPosisiKerja() {
        return this.posisiKerja;
    }

    public final Integer getStatusKerja() {
        return this.statusKerja;
    }

    public final String getTotalTahunBekerja() {
        return this.totalTahunBekerja;
    }

    public int hashCode() {
        Integer num = this.idUserPengalaman;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.idUser;
        int hashCode2 = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.idPerusahaan;
        int hashCode3 = (hashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31;
        String str = this.namaPerusahaan;
        int hashCode4 = (hashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num4 = this.idIndustriRef;
        int hashCode5 = (hashCode4 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.idJabatanFungsionalRef;
        int hashCode6 = (hashCode5 + (num5 != null ? num5.hashCode() : 0)) * 31;
        Integer num6 = this.idNegara;
        int hashCode7 = (hashCode6 + (num6 != null ? num6.hashCode() : 0)) * 31;
        Integer num7 = this.idMataUangRef;
        int hashCode8 = (hashCode7 + (num7 != null ? num7.hashCode() : 0)) * 31;
        String str2 = this.jabatanStruktural;
        int hashCode9 = (hashCode8 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.posisiKerja;
        int hashCode10 = (hashCode9 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num8 = this.idPosisi;
        int hashCode11 = (hashCode10 + (num8 != null ? num8.hashCode() : 0)) * 31;
        String str4 = this.customJabatan;
        int hashCode12 = (hashCode11 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.nominal;
        int hashCode13 = (hashCode12 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.deskripsi;
        int hashCode14 = (hashCode13 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.mulaiBekerja;
        int hashCode15 = (hashCode14 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.akhirBekerja;
        int hashCode16 = (hashCode15 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.totalTahunBekerja;
        int hashCode17 = (hashCode16 + (str9 != null ? str9.hashCode() : 0)) * 31;
        Integer num9 = this.statusKerja;
        int hashCode18 = (hashCode17 + (num9 != null ? num9.hashCode() : 0)) * 31;
        String str10 = this.createdAt;
        int hashCode19 = (hashCode18 + (str10 != null ? str10.hashCode() : 0)) * 31;
        Integer num10 = this.isDeleted;
        if (num10 != null) {
            i = num10.hashCode();
        }
        return hashCode19 + i;
    }

    public final Integer isDeleted() {
        return this.isDeleted;
    }

    public final void setAkhirBekerja(String str) {
        this.akhirBekerja = str;
    }

    public final void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public final void setCustomJabatan(String str) {
        this.customJabatan = str;
    }

    public final void setDeleted(Integer num) {
        this.isDeleted = num;
    }

    public final void setDeskripsi(String str) {
        this.deskripsi = str;
    }

    public final void setIdIndustriRef(Integer num) {
        this.idIndustriRef = num;
    }

    public final void setIdJabatanFungsionalRef(Integer num) {
        this.idJabatanFungsionalRef = num;
    }

    public final void setIdMataUangRef(Integer num) {
        this.idMataUangRef = num;
    }

    public final void setIdNegara(Integer num) {
        this.idNegara = num;
    }

    public final void setIdPerusahaan(Integer num) {
        this.idPerusahaan = num;
    }

    public final void setIdPosisi(Integer num) {
        this.idPosisi = num;
    }

    public final void setIdUser(Integer num) {
        this.idUser = num;
    }

    public final void setIdUserPengalaman(Integer num) {
        this.idUserPengalaman = num;
    }

    public final void setJabatanStruktural(String str) {
        this.jabatanStruktural = str;
    }

    public final void setMulaiBekerja(String str) {
        this.mulaiBekerja = str;
    }

    public final void setNamaPerusahaan(String str) {
        this.namaPerusahaan = str;
    }

    public final void setNominal(String str) {
        this.nominal = str;
    }

    public final void setPosisiKerja(String str) {
        this.posisiKerja = str;
    }

    public final void setStatusKerja(Integer num) {
        this.statusKerja = num;
    }

    public final void setTotalTahunBekerja(String str) {
        this.totalTahunBekerja = str;
    }

    public String toString() {
        StringBuilder s = a.s("Pengalaman(idUserPengalaman=");
        s.append(this.idUserPengalaman);
        s.append(", idUser=");
        s.append(this.idUser);
        s.append(", idPerusahaan=");
        s.append(this.idPerusahaan);
        s.append(", namaPerusahaan=");
        s.append(this.namaPerusahaan);
        s.append(", idIndustriRef=");
        s.append(this.idIndustriRef);
        s.append(", idJabatanFungsionalRef=");
        s.append(this.idJabatanFungsionalRef);
        s.append(", idNegara=");
        s.append(this.idNegara);
        s.append(", idMataUangRef=");
        s.append(this.idMataUangRef);
        s.append(", jabatanStruktural=");
        s.append(this.jabatanStruktural);
        s.append(", posisiKerja=");
        s.append(this.posisiKerja);
        s.append(", idPosisi=");
        s.append(this.idPosisi);
        s.append(", customJabatan=");
        s.append(this.customJabatan);
        s.append(", nominal=");
        s.append(this.nominal);
        s.append(", deskripsi=");
        s.append(this.deskripsi);
        s.append(", mulaiBekerja=");
        s.append(this.mulaiBekerja);
        s.append(", akhirBekerja=");
        s.append(this.akhirBekerja);
        s.append(", totalTahunBekerja=");
        s.append(this.totalTahunBekerja);
        s.append(", statusKerja=");
        s.append(this.statusKerja);
        s.append(", createdAt=");
        s.append(this.createdAt);
        s.append(", isDeleted=");
        s.append(this.isDeleted);
        s.append(")");
        return s.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            Integer num = this.idUserPengalaman;
            if (num != null) {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            } else {
                parcel.writeInt(0);
            }
            Integer num2 = this.idUser;
            if (num2 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num2.intValue());
            } else {
                parcel.writeInt(0);
            }
            Integer num3 = this.idPerusahaan;
            if (num3 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num3.intValue());
            } else {
                parcel.writeInt(0);
            }
            parcel.writeString(this.namaPerusahaan);
            Integer num4 = this.idIndustriRef;
            if (num4 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num4.intValue());
            } else {
                parcel.writeInt(0);
            }
            Integer num5 = this.idJabatanFungsionalRef;
            if (num5 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num5.intValue());
            } else {
                parcel.writeInt(0);
            }
            Integer num6 = this.idNegara;
            if (num6 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num6.intValue());
            } else {
                parcel.writeInt(0);
            }
            Integer num7 = this.idMataUangRef;
            if (num7 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num7.intValue());
            } else {
                parcel.writeInt(0);
            }
            parcel.writeString(this.jabatanStruktural);
            parcel.writeString(this.posisiKerja);
            Integer num8 = this.idPosisi;
            if (num8 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num8.intValue());
            } else {
                parcel.writeInt(0);
            }
            parcel.writeString(this.customJabatan);
            parcel.writeString(this.nominal);
            parcel.writeString(this.deskripsi);
            parcel.writeString(this.mulaiBekerja);
            parcel.writeString(this.akhirBekerja);
            parcel.writeString(this.totalTahunBekerja);
            Integer num9 = this.statusKerja;
            if (num9 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num9.intValue());
            } else {
                parcel.writeInt(0);
            }
            parcel.writeString(this.createdAt);
            Integer num10 = this.isDeleted;
            if (num10 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num10.intValue());
                return;
            }
            parcel.writeInt(0);
            return;
        }
        n0.z.c.i.f("parcel");
        throw null;
    }
}
