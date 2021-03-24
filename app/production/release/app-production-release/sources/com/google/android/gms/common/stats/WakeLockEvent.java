package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import m0.g.a.a.c;
import m0.h.a.b.b.o.d;

public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new d();
    public final int f;
    public final long g;
    public int h;
    public final String i;
    public final String j;
    public final String k;
    public final int l;
    public final List<String> m;
    public final String n;
    public final long o;
    public int p;
    public final String q;
    public final float r;
    public final long s;
    public final boolean t;

    public WakeLockEvent(int i2, long j2, int i3, String str, int i4, List<String> list, String str2, long j3, int i5, String str3, String str4, float f2, long j4, String str5, boolean z) {
        this.f = i2;
        this.g = j2;
        this.h = i3;
        this.i = str;
        this.j = str3;
        this.k = str5;
        this.l = i4;
        this.m = list;
        this.n = str2;
        this.o = j3;
        this.p = i5;
        this.q = str4;
        this.r = f2;
        this.s = j4;
        this.t = z;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int L = c.L(parcel, 20293);
        int i3 = this.f;
        c.R(parcel, 1, 4);
        parcel.writeInt(i3);
        long j2 = this.g;
        c.R(parcel, 2, 8);
        parcel.writeLong(j2);
        c.J(parcel, 4, this.i, false);
        int i4 = this.l;
        c.R(parcel, 5, 4);
        parcel.writeInt(i4);
        List<String> list = this.m;
        if (list != null) {
            int L2 = c.L(parcel, 6);
            parcel.writeStringList(list);
            c.Q(parcel, L2);
        }
        long j3 = this.o;
        c.R(parcel, 8, 8);
        parcel.writeLong(j3);
        c.J(parcel, 10, this.j, false);
        int i5 = this.h;
        c.R(parcel, 11, 4);
        parcel.writeInt(i5);
        c.J(parcel, 12, this.n, false);
        c.J(parcel, 13, this.q, false);
        int i6 = this.p;
        c.R(parcel, 14, 4);
        parcel.writeInt(i6);
        float f2 = this.r;
        c.R(parcel, 15, 4);
        parcel.writeFloat(f2);
        long j4 = this.s;
        c.R(parcel, 16, 8);
        parcel.writeLong(j4);
        c.J(parcel, 17, this.k, false);
        boolean z = this.t;
        c.R(parcel, 18, 4);
        parcel.writeInt(z ? 1 : 0);
        c.Q(parcel, L);
    }
}
