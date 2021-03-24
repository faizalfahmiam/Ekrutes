package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import o0.g.a.a.c;
import o0.h.a.b.b.l.d;
import o0.h.a.b.b.m.m.a;

public final class Scope extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new d();
    public final int f;
    public final String g;

    public Scope(int i, String str) {
        c.f(str, "scopeUri must not be null or empty");
        this.f = i;
        this.g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.g.equals(((Scope) obj).g);
    }

    public final int hashCode() {
        return this.g.hashCode();
    }

    public final String toString() {
        return this.g;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int L = c.L(parcel, 20293);
        int i2 = this.f;
        c.R(parcel, 1, 4);
        parcel.writeInt(i2);
        c.J(parcel, 2, this.g, false);
        c.Q(parcel, L);
    }
}
