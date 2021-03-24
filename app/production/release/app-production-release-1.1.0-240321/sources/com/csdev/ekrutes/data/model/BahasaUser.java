package com.csdev.ekrutes.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.i;
import p0.z.c.f;

public final class BahasaUser implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @b("id_bahasa_ref")
    private Integer idBahasaRef;
    @b("id_user_bahasa")
    private Integer idUserBahasa;
    @b("kode")
    private String kode;
    @b("nama_bahasa")
    private String namaBahasa;
    @b("score_lisan")
    private Integer scoreLisan;
    @b("score_tulisan")
    private Integer scoreTulisan;

    @i(d1 = {}, d2 = {}, mv = {1, 4, 0})
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Integer num = null;
            if (parcel != null) {
                Integer valueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                Integer valueOf2 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Integer valueOf3 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                if (parcel.readInt() != 0) {
                    num = Integer.valueOf(parcel.readInt());
                }
                return new BahasaUser(valueOf, valueOf2, readString, readString2, valueOf3, num);
            }
            p0.z.c.i.f("in");
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new BahasaUser[i];
        }
    }

    public BahasaUser() {
        this(null, null, null, null, null, null, 63, null);
    }

    public BahasaUser(Integer num, Integer num2, String str, String str2, Integer num3, Integer num4) {
        this.idUserBahasa = num;
        this.idBahasaRef = num2;
        this.namaBahasa = str;
        this.kode = str2;
        this.scoreLisan = num3;
        this.scoreTulisan = num4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BahasaUser(Integer num, Integer num2, String str, String str2, Integer num3, Integer num4, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : num3, (i & 32) != 0 ? null : num4);
    }

    public static /* synthetic */ BahasaUser copy$default(BahasaUser bahasaUser, Integer num, Integer num2, String str, String str2, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = bahasaUser.idUserBahasa;
        }
        if ((i & 2) != 0) {
            num2 = bahasaUser.idBahasaRef;
        }
        if ((i & 4) != 0) {
            str = bahasaUser.namaBahasa;
        }
        if ((i & 8) != 0) {
            str2 = bahasaUser.kode;
        }
        if ((i & 16) != 0) {
            num3 = bahasaUser.scoreLisan;
        }
        if ((i & 32) != 0) {
            num4 = bahasaUser.scoreTulisan;
        }
        return bahasaUser.copy(num, num2, str, str2, num3, num4);
    }

    public final Integer component1() {
        return this.idUserBahasa;
    }

    public final Integer component2() {
        return this.idBahasaRef;
    }

    public final String component3() {
        return this.namaBahasa;
    }

    public final String component4() {
        return this.kode;
    }

    public final Integer component5() {
        return this.scoreLisan;
    }

    public final Integer component6() {
        return this.scoreTulisan;
    }

    public final BahasaUser copy(Integer num, Integer num2, String str, String str2, Integer num3, Integer num4) {
        return new BahasaUser(num, num2, str, str2, num3, num4);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BahasaUser)) {
            return false;
        }
        BahasaUser bahasaUser = (BahasaUser) obj;
        return p0.z.c.i.a(this.idUserBahasa, bahasaUser.idUserBahasa) && p0.z.c.i.a(this.idBahasaRef, bahasaUser.idBahasaRef) && p0.z.c.i.a(this.namaBahasa, bahasaUser.namaBahasa) && p0.z.c.i.a(this.kode, bahasaUser.kode) && p0.z.c.i.a(this.scoreLisan, bahasaUser.scoreLisan) && p0.z.c.i.a(this.scoreTulisan, bahasaUser.scoreTulisan);
    }

    public final Integer getIdBahasaRef() {
        return this.idBahasaRef;
    }

    public final Integer getIdUserBahasa() {
        return this.idUserBahasa;
    }

    public final String getKode() {
        return this.kode;
    }

    public final String getNamaBahasa() {
        return this.namaBahasa;
    }

    public final Integer getScoreLisan() {
        return this.scoreLisan;
    }

    public final Integer getScoreTulisan() {
        return this.scoreTulisan;
    }

    public int hashCode() {
        Integer num = this.idUserBahasa;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.idBahasaRef;
        int hashCode2 = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str = this.namaBahasa;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.kode;
        int hashCode4 = (hashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num3 = this.scoreLisan;
        int hashCode5 = (hashCode4 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.scoreTulisan;
        if (num4 != null) {
            i = num4.hashCode();
        }
        return hashCode5 + i;
    }

    public final void setIdBahasaRef(Integer num) {
        this.idBahasaRef = num;
    }

    public final void setIdUserBahasa(Integer num) {
        this.idUserBahasa = num;
    }

    public final void setKode(String str) {
        this.kode = str;
    }

    public final void setNamaBahasa(String str) {
        this.namaBahasa = str;
    }

    public final void setScoreLisan(Integer num) {
        this.scoreLisan = num;
    }

    public final void setScoreTulisan(Integer num) {
        this.scoreTulisan = num;
    }

    public String toString() {
        StringBuilder s = a.s("BahasaUser(idUserBahasa=");
        s.append(this.idUserBahasa);
        s.append(", idBahasaRef=");
        s.append(this.idBahasaRef);
        s.append(", namaBahasa=");
        s.append(this.namaBahasa);
        s.append(", kode=");
        s.append(this.kode);
        s.append(", scoreLisan=");
        s.append(this.scoreLisan);
        s.append(", scoreTulisan=");
        s.append(this.scoreTulisan);
        s.append(")");
        return s.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            Integer num = this.idUserBahasa;
            if (num != null) {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            } else {
                parcel.writeInt(0);
            }
            Integer num2 = this.idBahasaRef;
            if (num2 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num2.intValue());
            } else {
                parcel.writeInt(0);
            }
            parcel.writeString(this.namaBahasa);
            parcel.writeString(this.kode);
            Integer num3 = this.scoreLisan;
            if (num3 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num3.intValue());
            } else {
                parcel.writeInt(0);
            }
            Integer num4 = this.scoreTulisan;
            if (num4 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num4.intValue());
                return;
            }
            parcel.writeInt(0);
            return;
        }
        p0.z.c.i.f("parcel");
        throw null;
    }
}
