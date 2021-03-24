package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.i;

public final class BahasaProfile {
    @b("id_user_bahasa")
    private final String idUserBahasa;
    @b("nama_bahasa")
    private final String namaBahasa;
    @b("score_lisan")
    private final String scoreLisan;
    @b("score_tulisan")
    private final String scoreTulisan;

    public BahasaProfile(String str, String str2, String str3, String str4) {
        if (str == null) {
            i.f("idUserBahasa");
            throw null;
        } else if (str2 == null) {
            i.f("namaBahasa");
            throw null;
        } else if (str3 == null) {
            i.f("scoreLisan");
            throw null;
        } else if (str4 != null) {
            this.idUserBahasa = str;
            this.namaBahasa = str2;
            this.scoreLisan = str3;
            this.scoreTulisan = str4;
        } else {
            i.f("scoreTulisan");
            throw null;
        }
    }

    public static /* synthetic */ BahasaProfile copy$default(BahasaProfile bahasaProfile, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bahasaProfile.idUserBahasa;
        }
        if ((i & 2) != 0) {
            str2 = bahasaProfile.namaBahasa;
        }
        if ((i & 4) != 0) {
            str3 = bahasaProfile.scoreLisan;
        }
        if ((i & 8) != 0) {
            str4 = bahasaProfile.scoreTulisan;
        }
        return bahasaProfile.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.idUserBahasa;
    }

    public final String component2() {
        return this.namaBahasa;
    }

    public final String component3() {
        return this.scoreLisan;
    }

    public final String component4() {
        return this.scoreTulisan;
    }

    public final BahasaProfile copy(String str, String str2, String str3, String str4) {
        if (str == null) {
            i.f("idUserBahasa");
            throw null;
        } else if (str2 == null) {
            i.f("namaBahasa");
            throw null;
        } else if (str3 == null) {
            i.f("scoreLisan");
            throw null;
        } else if (str4 != null) {
            return new BahasaProfile(str, str2, str3, str4);
        } else {
            i.f("scoreTulisan");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BahasaProfile)) {
            return false;
        }
        BahasaProfile bahasaProfile = (BahasaProfile) obj;
        return i.a(this.idUserBahasa, bahasaProfile.idUserBahasa) && i.a(this.namaBahasa, bahasaProfile.namaBahasa) && i.a(this.scoreLisan, bahasaProfile.scoreLisan) && i.a(this.scoreTulisan, bahasaProfile.scoreTulisan);
    }

    public final String getIdUserBahasa() {
        return this.idUserBahasa;
    }

    public final String getNamaBahasa() {
        return this.namaBahasa;
    }

    public final String getScoreLisan() {
        return this.scoreLisan;
    }

    public final String getScoreTulisan() {
        return this.scoreTulisan;
    }

    public int hashCode() {
        String str = this.idUserBahasa;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaBahasa;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.scoreLisan;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.scoreTulisan;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        StringBuilder s = a.s("BahasaProfile(idUserBahasa=");
        s.append(this.idUserBahasa);
        s.append(", namaBahasa=");
        s.append(this.namaBahasa);
        s.append(", scoreLisan=");
        s.append(this.scoreLisan);
        s.append(", scoreTulisan=");
        return a.l(s, this.scoreTulisan, ")");
    }
}
