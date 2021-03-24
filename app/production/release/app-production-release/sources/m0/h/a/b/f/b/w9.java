package m0.h.a.b.f.b;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;
import m0.g.a.a.c;
import m0.h.a.b.b.m.m.a;

public final class w9 extends a {
    public static final Parcelable.Creator<w9> CREATOR = new v9();
    public final String A;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final long j;
    public final long k;
    public final String l;
    public final boolean m;
    public final boolean n;
    public final long o;
    public final String p;
    public final long q;
    public final long r;
    public final int s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final String w;
    public final Boolean x;
    public final long y;
    public final List<String> z;

    public w9(String str, String str2, String str3, long j2, String str4, long j3, long j4, String str5, boolean z2, boolean z3, String str6, long j5, long j6, int i2, boolean z4, boolean z5, boolean z6, String str7, Boolean bool, long j7, List<String> list, String str8) {
        c.e(str);
        this.f = str;
        this.g = TextUtils.isEmpty(str2) ? null : str2;
        this.h = str3;
        this.o = j2;
        this.i = str4;
        this.j = j3;
        this.k = j4;
        this.l = str5;
        this.m = z2;
        this.n = z3;
        this.p = str6;
        this.q = j5;
        this.r = j6;
        this.s = i2;
        this.t = z4;
        this.u = z5;
        this.v = z6;
        this.w = str7;
        this.x = bool;
        this.y = j7;
        this.z = list;
        this.A = str8;
    }

    public w9(String str, String str2, String str3, String str4, long j2, long j3, String str5, boolean z2, boolean z3, long j4, String str6, long j5, long j6, int i2, boolean z4, boolean z5, boolean z6, String str7, Boolean bool, long j7, List<String> list, String str8) {
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.o = j4;
        this.i = str4;
        this.j = j2;
        this.k = j3;
        this.l = str5;
        this.m = z2;
        this.n = z3;
        this.p = str6;
        this.q = j5;
        this.r = j6;
        this.s = i2;
        this.t = z4;
        this.u = z5;
        this.v = z6;
        this.w = str7;
        this.x = bool;
        this.y = j7;
        this.z = list;
        this.A = str8;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int L = c.L(parcel, 20293);
        c.J(parcel, 2, this.f, false);
        c.J(parcel, 3, this.g, false);
        c.J(parcel, 4, this.h, false);
        c.J(parcel, 5, this.i, false);
        long j2 = this.j;
        c.R(parcel, 6, 8);
        parcel.writeLong(j2);
        long j3 = this.k;
        c.R(parcel, 7, 8);
        parcel.writeLong(j3);
        c.J(parcel, 8, this.l, false);
        boolean z2 = this.m;
        c.R(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.n;
        c.R(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        long j4 = this.o;
        c.R(parcel, 11, 8);
        parcel.writeLong(j4);
        c.J(parcel, 12, this.p, false);
        long j5 = this.q;
        c.R(parcel, 13, 8);
        parcel.writeLong(j5);
        long j6 = this.r;
        c.R(parcel, 14, 8);
        parcel.writeLong(j6);
        int i3 = this.s;
        c.R(parcel, 15, 4);
        parcel.writeInt(i3);
        boolean z4 = this.t;
        c.R(parcel, 16, 4);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = this.u;
        c.R(parcel, 17, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.v;
        c.R(parcel, 18, 4);
        parcel.writeInt(z6 ? 1 : 0);
        c.J(parcel, 19, this.w, false);
        Boolean bool = this.x;
        if (bool != null) {
            c.R(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        long j7 = this.y;
        c.R(parcel, 22, 8);
        parcel.writeLong(j7);
        List<String> list = this.z;
        if (list != null) {
            int L2 = c.L(parcel, 23);
            parcel.writeStringList(list);
            c.Q(parcel, L2);
        }
        c.J(parcel, 24, this.A, false);
        c.Q(parcel, L);
    }
}
