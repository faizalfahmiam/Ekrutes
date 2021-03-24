package m0.h.a.b.f.b;

import android.os.Parcel;
import android.os.Parcelable;
import m0.g.a.a.c;
import m0.h.a.b.b.m.m.a;

public final class r9 extends a {
    public static final Parcelable.Creator<r9> CREATOR = new q9();
    public final int f;
    public final String g;
    public final long h;
    public final Long i;
    public final String j;
    public final String k;
    public final Double l;

    public r9(int i2, String str, long j2, Long l2, Float f2, String str2, String str3, Double d) {
        this.f = i2;
        this.g = str;
        this.h = j2;
        this.i = l2;
        if (i2 == 1) {
            this.l = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
        } else {
            this.l = d;
        }
        this.j = str2;
        this.k = str3;
    }

    public r9(String str, long j2, Object obj, String str2) {
        c.e(str);
        this.f = 2;
        this.g = str;
        this.h = j2;
        this.k = str2;
        if (obj == null) {
            this.i = null;
            this.l = null;
            this.j = null;
        } else if (obj instanceof Long) {
            this.i = (Long) obj;
            this.l = null;
            this.j = null;
        } else if (obj instanceof String) {
            this.i = null;
            this.l = null;
            this.j = (String) obj;
        } else if (obj instanceof Double) {
            this.i = null;
            this.l = (Double) obj;
            this.j = null;
        } else {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    public r9(t9 t9Var) {
        this(t9Var.c, t9Var.d, t9Var.e, t9Var.b);
    }

    public final Object g() {
        Long l2 = this.i;
        if (l2 != null) {
            return l2;
        }
        Double d = this.l;
        if (d != null) {
            return d;
        }
        String str = this.j;
        if (str != null) {
            return str;
        }
        return null;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int L = c.L(parcel, 20293);
        int i3 = this.f;
        c.R(parcel, 1, 4);
        parcel.writeInt(i3);
        c.J(parcel, 2, this.g, false);
        long j2 = this.h;
        c.R(parcel, 3, 8);
        parcel.writeLong(j2);
        Long l2 = this.i;
        if (l2 != null) {
            c.R(parcel, 4, 8);
            parcel.writeLong(l2.longValue());
        }
        c.J(parcel, 6, this.j, false);
        c.J(parcel, 7, this.k, false);
        Double d = this.l;
        if (d != null) {
            c.R(parcel, 8, 8);
            parcel.writeDouble(d.doubleValue());
        }
        c.Q(parcel, L);
    }
}
