package com.csdev.ekrutes.data.model;

import java.util.List;
import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class ListEvent {
    @b("created_at")
    private String createdAt;
    @b("deskripsi_1")
    private String deskripsi1;
    @b("deskripsi_2")
    private String deskripsi2;
    @b("gambar_header")
    private String gambarHeader;
    @b("harga")
    private String harga;
    @b("id_event")
    private String idEvent;
    @b("judul")
    private String judul;
    @b("jumlah_lowongan")
    private String jumlahLowongan;
    @b("kota_event")
    private List<KotaEvent> kotaEvent;
    @b("waktu_buka")
    private String waktuBuka;
    @b("waktu_tutup")
    private String waktuTutup;

    public ListEvent() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public ListEvent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List<KotaEvent> list) {
        this.idEvent = str;
        this.judul = str2;
        this.deskripsi1 = str3;
        this.deskripsi2 = str4;
        this.gambarHeader = str5;
        this.waktuBuka = str6;
        this.waktuTutup = str7;
        this.harga = str8;
        this.jumlahLowongan = str9;
        this.createdAt = str10;
        this.kotaEvent = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ListEvent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, int i, f fVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) == 0 ? list : null);
    }

    public static /* synthetic */ ListEvent copy$default(ListEvent listEvent, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, int i, Object obj) {
        return listEvent.copy((i & 1) != 0 ? listEvent.idEvent : str, (i & 2) != 0 ? listEvent.judul : str2, (i & 4) != 0 ? listEvent.deskripsi1 : str3, (i & 8) != 0 ? listEvent.deskripsi2 : str4, (i & 16) != 0 ? listEvent.gambarHeader : str5, (i & 32) != 0 ? listEvent.waktuBuka : str6, (i & 64) != 0 ? listEvent.waktuTutup : str7, (i & 128) != 0 ? listEvent.harga : str8, (i & 256) != 0 ? listEvent.jumlahLowongan : str9, (i & 512) != 0 ? listEvent.createdAt : str10, (i & 1024) != 0 ? listEvent.kotaEvent : list);
    }

    public final String component1() {
        return this.idEvent;
    }

    public final String component10() {
        return this.createdAt;
    }

    public final List<KotaEvent> component11() {
        return this.kotaEvent;
    }

    public final String component2() {
        return this.judul;
    }

    public final String component3() {
        return this.deskripsi1;
    }

    public final String component4() {
        return this.deskripsi2;
    }

    public final String component5() {
        return this.gambarHeader;
    }

    public final String component6() {
        return this.waktuBuka;
    }

    public final String component7() {
        return this.waktuTutup;
    }

    public final String component8() {
        return this.harga;
    }

    public final String component9() {
        return this.jumlahLowongan;
    }

    public final ListEvent copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List<KotaEvent> list) {
        return new ListEvent(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListEvent)) {
            return false;
        }
        ListEvent listEvent = (ListEvent) obj;
        return i.a(this.idEvent, listEvent.idEvent) && i.a(this.judul, listEvent.judul) && i.a(this.deskripsi1, listEvent.deskripsi1) && i.a(this.deskripsi2, listEvent.deskripsi2) && i.a(this.gambarHeader, listEvent.gambarHeader) && i.a(this.waktuBuka, listEvent.waktuBuka) && i.a(this.waktuTutup, listEvent.waktuTutup) && i.a(this.harga, listEvent.harga) && i.a(this.jumlahLowongan, listEvent.jumlahLowongan) && i.a(this.createdAt, listEvent.createdAt) && i.a(this.kotaEvent, listEvent.kotaEvent);
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getDeskripsi1() {
        return this.deskripsi1;
    }

    public final String getDeskripsi2() {
        return this.deskripsi2;
    }

    public final String getGambarHeader() {
        return this.gambarHeader;
    }

    public final String getHarga() {
        return this.harga;
    }

    public final String getIdEvent() {
        return this.idEvent;
    }

    public final String getJudul() {
        return this.judul;
    }

    public final String getJumlahLowongan() {
        return this.jumlahLowongan;
    }

    public final List<KotaEvent> getKotaEvent() {
        return this.kotaEvent;
    }

    public final String getWaktuBuka() {
        return this.waktuBuka;
    }

    public final String getWaktuTutup() {
        return this.waktuTutup;
    }

    public int hashCode() {
        String str = this.idEvent;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.judul;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.deskripsi1;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.deskripsi2;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.gambarHeader;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.waktuBuka;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.waktuTutup;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.harga;
        int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.jumlahLowongan;
        int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.createdAt;
        int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        List<KotaEvent> list = this.kotaEvent;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode10 + i;
    }

    public final void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public final void setDeskripsi1(String str) {
        this.deskripsi1 = str;
    }

    public final void setDeskripsi2(String str) {
        this.deskripsi2 = str;
    }

    public final void setGambarHeader(String str) {
        this.gambarHeader = str;
    }

    public final void setHarga(String str) {
        this.harga = str;
    }

    public final void setIdEvent(String str) {
        this.idEvent = str;
    }

    public final void setJudul(String str) {
        this.judul = str;
    }

    public final void setJumlahLowongan(String str) {
        this.jumlahLowongan = str;
    }

    public final void setKotaEvent(List<KotaEvent> list) {
        this.kotaEvent = list;
    }

    public final void setWaktuBuka(String str) {
        this.waktuBuka = str;
    }

    public final void setWaktuTutup(String str) {
        this.waktuTutup = str;
    }

    public String toString() {
        StringBuilder s = a.s("ListEvent(idEvent=");
        s.append(this.idEvent);
        s.append(", judul=");
        s.append(this.judul);
        s.append(", deskripsi1=");
        s.append(this.deskripsi1);
        s.append(", deskripsi2=");
        s.append(this.deskripsi2);
        s.append(", gambarHeader=");
        s.append(this.gambarHeader);
        s.append(", waktuBuka=");
        s.append(this.waktuBuka);
        s.append(", waktuTutup=");
        s.append(this.waktuTutup);
        s.append(", harga=");
        s.append(this.harga);
        s.append(", jumlahLowongan=");
        s.append(this.jumlahLowongan);
        s.append(", createdAt=");
        s.append(this.createdAt);
        s.append(", kotaEvent=");
        s.append(this.kotaEvent);
        s.append(")");
        return s.toString();
    }
}
