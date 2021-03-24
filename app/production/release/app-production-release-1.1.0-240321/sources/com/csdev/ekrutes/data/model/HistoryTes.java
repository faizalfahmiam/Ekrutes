package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.i;

public final class HistoryTes {
    @b("id_sesi")
    private final String idSesi;
    @b("id_sesi_user")
    private final String idSesiUser;
    @b("judul")
    private final String judul;
    @b("waktu_mulai_dikerjakan")
    private final String waktuMulaiDikerjakan;
    @b("waktu_selesai_dikerjakan")
    private final String waktuSelesaiDikerjakan;

    public HistoryTes(String str, String str2, String str3, String str4, String str5) {
        if (str == null) {
            i.f("idSesi");
            throw null;
        } else if (str2 == null) {
            i.f("idSesiUser");
            throw null;
        } else if (str3 == null) {
            i.f("judul");
            throw null;
        } else if (str4 == null) {
            i.f("waktuMulaiDikerjakan");
            throw null;
        } else if (str5 != null) {
            this.idSesi = str;
            this.idSesiUser = str2;
            this.judul = str3;
            this.waktuMulaiDikerjakan = str4;
            this.waktuSelesaiDikerjakan = str5;
        } else {
            i.f("waktuSelesaiDikerjakan");
            throw null;
        }
    }

    public static /* synthetic */ HistoryTes copy$default(HistoryTes historyTes, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = historyTes.idSesi;
        }
        if ((i & 2) != 0) {
            str2 = historyTes.idSesiUser;
        }
        if ((i & 4) != 0) {
            str3 = historyTes.judul;
        }
        if ((i & 8) != 0) {
            str4 = historyTes.waktuMulaiDikerjakan;
        }
        if ((i & 16) != 0) {
            str5 = historyTes.waktuSelesaiDikerjakan;
        }
        return historyTes.copy(str, str2, str3, str4, str5);
    }

    public final String component1() {
        return this.idSesi;
    }

    public final String component2() {
        return this.idSesiUser;
    }

    public final String component3() {
        return this.judul;
    }

    public final String component4() {
        return this.waktuMulaiDikerjakan;
    }

    public final String component5() {
        return this.waktuSelesaiDikerjakan;
    }

    public final HistoryTes copy(String str, String str2, String str3, String str4, String str5) {
        if (str == null) {
            i.f("idSesi");
            throw null;
        } else if (str2 == null) {
            i.f("idSesiUser");
            throw null;
        } else if (str3 == null) {
            i.f("judul");
            throw null;
        } else if (str4 == null) {
            i.f("waktuMulaiDikerjakan");
            throw null;
        } else if (str5 != null) {
            return new HistoryTes(str, str2, str3, str4, str5);
        } else {
            i.f("waktuSelesaiDikerjakan");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryTes)) {
            return false;
        }
        HistoryTes historyTes = (HistoryTes) obj;
        return i.a(this.idSesi, historyTes.idSesi) && i.a(this.idSesiUser, historyTes.idSesiUser) && i.a(this.judul, historyTes.judul) && i.a(this.waktuMulaiDikerjakan, historyTes.waktuMulaiDikerjakan) && i.a(this.waktuSelesaiDikerjakan, historyTes.waktuSelesaiDikerjakan);
    }

    public final String getIdSesi() {
        return this.idSesi;
    }

    public final String getIdSesiUser() {
        return this.idSesiUser;
    }

    public final String getJudul() {
        return this.judul;
    }

    public final String getWaktuMulaiDikerjakan() {
        return this.waktuMulaiDikerjakan;
    }

    public final String getWaktuSelesaiDikerjakan() {
        return this.waktuSelesaiDikerjakan;
    }

    public int hashCode() {
        String str = this.idSesi;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.idSesiUser;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.judul;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.waktuMulaiDikerjakan;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.waktuSelesaiDikerjakan;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }

    public String toString() {
        StringBuilder s = a.s("HistoryTes(idSesi=");
        s.append(this.idSesi);
        s.append(", idSesiUser=");
        s.append(this.idSesiUser);
        s.append(", judul=");
        s.append(this.judul);
        s.append(", waktuMulaiDikerjakan=");
        s.append(this.waktuMulaiDikerjakan);
        s.append(", waktuSelesaiDikerjakan=");
        return a.l(s, this.waktuSelesaiDikerjakan, ")");
    }
}
