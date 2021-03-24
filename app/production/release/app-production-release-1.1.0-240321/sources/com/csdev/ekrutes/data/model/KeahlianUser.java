package com.csdev.ekrutes.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.i;
import p0.z.c.f;

public final class KeahlianUser implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @b("id_keahlian_ref")
    private Integer idKeahlianRef;
    @b("id_user_keahlian")
    private Integer idUserKeahlian;
    @b("nama_keahlian")
    private String namaKeahlian;
    @b("score_keahlian")
    private Integer scoreKeahlian;

    @i(d1 = {}, d2 = {}, mv = {1, 4, 0})
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Integer num = null;
            if (parcel != null) {
                Integer valueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                Integer valueOf2 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                String readString = parcel.readString();
                if (parcel.readInt() != 0) {
                    num = Integer.valueOf(parcel.readInt());
                }
                return new KeahlianUser(valueOf, valueOf2, readString, num);
            }
            p0.z.c.i.f("in");
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new KeahlianUser[i];
        }
    }

    public KeahlianUser() {
        this(null, null, null, null, 15, null);
    }

    public KeahlianUser(Integer num, Integer num2, String str, Integer num3) {
        this.idUserKeahlian = num;
        this.idKeahlianRef = num2;
        this.namaKeahlian = str;
        this.scoreKeahlian = num3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KeahlianUser(Integer num, Integer num2, String str, Integer num3, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num3);
    }

    public static /* synthetic */ KeahlianUser copy$default(KeahlianUser keahlianUser, Integer num, Integer num2, String str, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = keahlianUser.idUserKeahlian;
        }
        if ((i & 2) != 0) {
            num2 = keahlianUser.idKeahlianRef;
        }
        if ((i & 4) != 0) {
            str = keahlianUser.namaKeahlian;
        }
        if ((i & 8) != 0) {
            num3 = keahlianUser.scoreKeahlian;
        }
        return keahlianUser.copy(num, num2, str, num3);
    }

    public final Integer component1() {
        return this.idUserKeahlian;
    }

    public final Integer component2() {
        return this.idKeahlianRef;
    }

    public final String component3() {
        return this.namaKeahlian;
    }

    public final Integer component4() {
        return this.scoreKeahlian;
    }

    public final KeahlianUser copy(Integer num, Integer num2, String str, Integer num3) {
        return new KeahlianUser(num, num2, str, num3);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeahlianUser)) {
            return false;
        }
        KeahlianUser keahlianUser = (KeahlianUser) obj;
        return p0.z.c.i.a(this.idUserKeahlian, keahlianUser.idUserKeahlian) && p0.z.c.i.a(this.idKeahlianRef, keahlianUser.idKeahlianRef) && p0.z.c.i.a(this.namaKeahlian, keahlianUser.namaKeahlian) && p0.z.c.i.a(this.scoreKeahlian, keahlianUser.scoreKeahlian);
    }

    public final Integer getIdKeahlianRef() {
        return this.idKeahlianRef;
    }

    public final Integer getIdUserKeahlian() {
        return this.idUserKeahlian;
    }

    public final String getNamaKeahlian() {
        return this.namaKeahlian;
    }

    public final Integer getScoreKeahlian() {
        return this.scoreKeahlian;
    }

    public int hashCode() {
        Integer num = this.idUserKeahlian;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.idKeahlianRef;
        int hashCode2 = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str = this.namaKeahlian;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num3 = this.scoreKeahlian;
        if (num3 != null) {
            i = num3.hashCode();
        }
        return hashCode3 + i;
    }

    public final void setIdKeahlianRef(Integer num) {
        this.idKeahlianRef = num;
    }

    public final void setIdUserKeahlian(Integer num) {
        this.idUserKeahlian = num;
    }

    public final void setNamaKeahlian(String str) {
        this.namaKeahlian = str;
    }

    public final void setScoreKeahlian(Integer num) {
        this.scoreKeahlian = num;
    }

    public String toString() {
        StringBuilder s = a.s("KeahlianUser(idUserKeahlian=");
        s.append(this.idUserKeahlian);
        s.append(", idKeahlianRef=");
        s.append(this.idKeahlianRef);
        s.append(", namaKeahlian=");
        s.append(this.namaKeahlian);
        s.append(", scoreKeahlian=");
        s.append(this.scoreKeahlian);
        s.append(")");
        return s.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            Integer num = this.idUserKeahlian;
            if (num != null) {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            } else {
                parcel.writeInt(0);
            }
            Integer num2 = this.idKeahlianRef;
            if (num2 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num2.intValue());
            } else {
                parcel.writeInt(0);
            }
            parcel.writeString(this.namaKeahlian);
            Integer num3 = this.scoreKeahlian;
            if (num3 != null) {
                parcel.writeInt(1);
                parcel.writeInt(num3.intValue());
                return;
            }
            parcel.writeInt(0);
            return;
        }
        p0.z.c.i.f("parcel");
        throw null;
    }
}
