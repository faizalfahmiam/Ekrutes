package o0.h.a.b.f.b;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import o0.g.a.a.c;
import o0.h.a.b.b.m.m.a;

public final class n extends a {
    public static final Parcelable.Creator<n> CREATOR = new q();
    public final String f;
    public final m g;
    public final String h;
    public final long i;

    public n(String str, m mVar, String str2, long j) {
        this.f = str;
        this.g = mVar;
        this.h = str2;
        this.i = j;
    }

    public n(n nVar, long j) {
        Objects.requireNonNull(nVar, "null reference");
        this.f = nVar.f;
        this.g = nVar.g;
        this.h = nVar.h;
        this.i = j;
    }

    public final String toString() {
        String str = this.h;
        String str2 = this.f;
        String valueOf = String.valueOf(this.g);
        StringBuilder sb = new StringBuilder(valueOf.length() + o0.b.a.a.a.b(str2, o0.b.a.a.a.b(str, 21)));
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        return o0.b.a.a.a.l(sb, ",params=", valueOf);
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int L = c.L(parcel, 20293);
        c.J(parcel, 2, this.f, false);
        c.I(parcel, 3, this.g, i2, false);
        c.J(parcel, 4, this.h, false);
        long j = this.i;
        c.R(parcel, 5, 8);
        parcel.writeLong(j);
        c.Q(parcel, L);
    }
}
