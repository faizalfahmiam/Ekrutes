package com.csdev.ekrutes.data.model;

import java.util.List;
import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class DetailEvent {
    @b("alamat_event")
    private List<AlamatEvent> alamatEvent;
    @b("created_at")
    private String createdAt;
    @b("deskripsi_1")
    private String deskripsi1;
    @b("deskripsi_2")
    private String deskripsi2;
    @b("gambar_header")
    private String gambarHeader;
    @b("id_event")
    private String idEvent;
    @b("judul")
    private String judul;
    @b("perusahaan")
    private List<PerusahaanEvent> perusahaan;
    @b("waktu_buka")
    private String waktuBuka;
    @b("waktu_tutup")
    private String waktuTutup;

    public DetailEvent() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public DetailEvent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<AlamatEvent> list, List<PerusahaanEvent> list2) {
        this.idEvent = str;
        this.judul = str2;
        this.deskripsi1 = str3;
        this.deskripsi2 = str4;
        this.gambarHeader = str5;
        this.waktuBuka = str6;
        this.waktuTutup = str7;
        this.createdAt = str8;
        this.alamatEvent = list;
        this.perusahaan = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DetailEvent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, List list2, int i, f fVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : list, (i & 512) == 0 ? list2 : null);
    }

    public static /* synthetic */ DetailEvent copy$default(DetailEvent detailEvent, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, List list2, int i, Object obj) {
        return detailEvent.copy((i & 1) != 0 ? detailEvent.idEvent : str, (i & 2) != 0 ? detailEvent.judul : str2, (i & 4) != 0 ? detailEvent.deskripsi1 : str3, (i & 8) != 0 ? detailEvent.deskripsi2 : str4, (i & 16) != 0 ? detailEvent.gambarHeader : str5, (i & 32) != 0 ? detailEvent.waktuBuka : str6, (i & 64) != 0 ? detailEvent.waktuTutup : str7, (i & 128) != 0 ? detailEvent.createdAt : str8, (i & 256) != 0 ? detailEvent.alamatEvent : list, (i & 512) != 0 ? detailEvent.perusahaan : list2);
    }

    public final String component1() {
        return this.idEvent;
    }

    public final List<PerusahaanEvent> component10() {
        return this.perusahaan;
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
        return this.createdAt;
    }

    public final List<AlamatEvent> component9() {
        return this.alamatEvent;
    }

    public final DetailEvent copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<AlamatEvent> list, List<PerusahaanEvent> list2) {
        return new DetailEvent(str, str2, str3, str4, str5, str6, str7, str8, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailEvent)) {
            return false;
        }
        DetailEvent detailEvent = (DetailEvent) obj;
        return i.a(this.idEvent, detailEvent.idEvent) && i.a(this.judul, detailEvent.judul) && i.a(this.deskripsi1, detailEvent.deskripsi1) && i.a(this.deskripsi2, detailEvent.deskripsi2) && i.a(this.gambarHeader, detailEvent.gambarHeader) && i.a(this.waktuBuka, detailEvent.waktuBuka) && i.a(this.waktuTutup, detailEvent.waktuTutup) && i.a(this.createdAt, detailEvent.createdAt) && i.a(this.alamatEvent, detailEvent.alamatEvent) && i.a(this.perusahaan, detailEvent.perusahaan);
    }

    public final List<AlamatEvent> getAlamatEvent() {
        return this.alamatEvent;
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

    public final String getIdEvent() {
        return this.idEvent;
    }

    public final String getJudul() {
        return this.judul;
    }

    public final List<PerusahaanEvent> getPerusahaan() {
        return this.perusahaan;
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
        String str8 = this.createdAt;
        int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        List<AlamatEvent> list = this.alamatEvent;
        int hashCode9 = (hashCode8 + (list != null ? list.hashCode() : 0)) * 31;
        List<PerusahaanEvent> list2 = this.perusahaan;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode9 + i;
    }

    public final void setAlamatEvent(List<AlamatEvent> list) {
        this.alamatEvent = list;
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

    public final void setIdEvent(String str) {
        this.idEvent = str;
    }

    public final void setJudul(String str) {
        this.judul = str;
    }

    public final void setPerusahaan(List<PerusahaanEvent> list) {
        this.perusahaan = list;
    }

    public final void setWaktuBuka(String str) {
        this.waktuBuka = str;
    }

    public final void setWaktuTutup(String str) {
        this.waktuTutup = str;
    }

    public String toString() {
        StringBuilder s = a.s("DetailEvent(idEvent=");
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
        s.append(", createdAt=");
        s.append(this.createdAt);
        s.append(", alamatEvent=");
        s.append(this.alamatEvent);
        s.append(", perusahaan=");
        s.append(this.perusahaan);
        s.append(")");
        return s.toString();
    }
}
