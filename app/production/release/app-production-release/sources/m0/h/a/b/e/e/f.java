package m0.h.a.b.e.e;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import m0.g.a.a.c;
import m0.h.a.b.b.m.m.a;

public final class f extends a {
    public static final Parcelable.Creator<f> CREATOR = new i();
    public final long f;
    public final long g;
    public final boolean h;
    public final String i;
    public final String j;
    public final String k;
    public final Bundle l;

    public f(long j2, long j3, boolean z, String str, String str2, String str3, Bundle bundle) {
        this.f = j2;
        this.g = j3;
        this.h = z;
        this.i = str;
        this.j = str2;
        this.k = str3;
        this.l = bundle;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int L = c.L(parcel, 20293);
        long j2 = this.f;
        c.R(parcel, 1, 8);
        parcel.writeLong(j2);
        long j3 = this.g;
        c.R(parcel, 2, 8);
        parcel.writeLong(j3);
        boolean z = this.h;
        c.R(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        c.J(parcel, 4, this.i, false);
        c.J(parcel, 5, this.j, false);
        c.J(parcel, 6, this.k, false);
        c.G(parcel, 7, this.l, false);
        c.Q(parcel, L);
    }
}
