package m0.h.a.b.f.b;

import android.os.Parcel;
import android.os.Parcelable;
import m0.g.a.a.c;
import m0.h.a.b.b.m.m.a;

public final class fa extends a {
    public static final Parcelable.Creator<fa> CREATOR = new ia();
    public String f;
    public String g;
    public r9 h;
    public long i;
    public boolean j;
    public String k;
    public n l;
    public long m;
    public n n;
    public long o;
    public n p;

    public fa(String str, String str2, r9 r9Var, long j2, boolean z, String str3, n nVar, long j3, n nVar2, long j4, n nVar3) {
        this.f = str;
        this.g = str2;
        this.h = r9Var;
        this.i = j2;
        this.j = z;
        this.k = str3;
        this.l = nVar;
        this.m = j3;
        this.n = nVar2;
        this.o = j4;
        this.p = nVar3;
    }

    public fa(fa faVar) {
        this.f = faVar.f;
        this.g = faVar.g;
        this.h = faVar.h;
        this.i = faVar.i;
        this.j = faVar.j;
        this.k = faVar.k;
        this.l = faVar.l;
        this.m = faVar.m;
        this.n = faVar.n;
        this.o = faVar.o;
        this.p = faVar.p;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int L = c.L(parcel, 20293);
        c.J(parcel, 2, this.f, false);
        c.J(parcel, 3, this.g, false);
        c.I(parcel, 4, this.h, i2, false);
        long j2 = this.i;
        c.R(parcel, 5, 8);
        parcel.writeLong(j2);
        boolean z = this.j;
        c.R(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        c.J(parcel, 7, this.k, false);
        c.I(parcel, 8, this.l, i2, false);
        long j3 = this.m;
        c.R(parcel, 9, 8);
        parcel.writeLong(j3);
        c.I(parcel, 10, this.n, i2, false);
        long j4 = this.o;
        c.R(parcel, 11, 8);
        parcel.writeLong(j4);
        c.I(parcel, 12, this.p, i2, false);
        c.Q(parcel, L);
    }
}
