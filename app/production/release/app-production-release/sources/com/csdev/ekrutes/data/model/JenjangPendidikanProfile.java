package com.csdev.ekrutes.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.i;

public final class JenjangPendidikanProfile implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @b("label")
    private final String label;
    @b("value")
    private final String value;

    @i(d1 = {}, d2 = {}, mv = {1, 4, 0})
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            if (parcel != null) {
                return new JenjangPendidikanProfile(parcel.readString(), parcel.readString());
            }
            n0.z.c.i.f("in");
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new JenjangPendidikanProfile[i];
        }
    }

    public JenjangPendidikanProfile(String str, String str2) {
        if (str == null) {
            n0.z.c.i.f("value");
            throw null;
        } else if (str2 != null) {
            this.value = str;
            this.label = str2;
        } else {
            n0.z.c.i.f("label");
            throw null;
        }
    }

    public static /* synthetic */ JenjangPendidikanProfile copy$default(JenjangPendidikanProfile jenjangPendidikanProfile, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jenjangPendidikanProfile.value;
        }
        if ((i & 2) != 0) {
            str2 = jenjangPendidikanProfile.label;
        }
        return jenjangPendidikanProfile.copy(str, str2);
    }

    public final String component1() {
        return this.value;
    }

    public final String component2() {
        return this.label;
    }

    public final JenjangPendidikanProfile copy(String str, String str2) {
        if (str == null) {
            n0.z.c.i.f("value");
            throw null;
        } else if (str2 != null) {
            return new JenjangPendidikanProfile(str, str2);
        } else {
            n0.z.c.i.f("label");
            throw null;
        }
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JenjangPendidikanProfile)) {
            return false;
        }
        JenjangPendidikanProfile jenjangPendidikanProfile = (JenjangPendidikanProfile) obj;
        return n0.z.c.i.a(this.value, jenjangPendidikanProfile.value) && n0.z.c.i.a(this.label, jenjangPendidikanProfile.label);
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.value;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.label;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = a.s("JenjangPendidikanProfile(value=");
        s.append(this.value);
        s.append(", label=");
        return a.l(s, this.label, ")");
    }

    public void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            parcel.writeString(this.value);
            parcel.writeString(this.label);
            return;
        }
        n0.z.c.i.f("parcel");
        throw null;
    }
}
