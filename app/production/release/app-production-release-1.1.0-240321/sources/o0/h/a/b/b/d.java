package o0.h.a.b.b;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import o0.g.a.a.c;
import o0.h.a.b.b.m.l;
import o0.h.a.b.b.m.m.a;

public class d extends a {
    public static final Parcelable.Creator<d> CREATOR = new s();
    public final String f;
    @Deprecated
    public final int g;
    public final long h;

    public d(String str, int i, long j) {
        this.f = str;
        this.g = i;
        this.h = j;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f;
            if (((str == null || !str.equals(dVar.f)) && (this.f != null || dVar.f != null)) || g() != dVar.g()) {
                return false;
            }
            return true;
        }
        return false;
    }

    public long g() {
        long j = this.h;
        return j == -1 ? (long) this.g : j;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f, Long.valueOf(g())});
    }

    public String toString() {
        l lVar = new l(this, null);
        lVar.a("name", this.f);
        lVar.a("version", Long.valueOf(g()));
        return lVar.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        int L = c.L(parcel, 20293);
        c.J(parcel, 1, this.f, false);
        int i2 = this.g;
        c.R(parcel, 2, 4);
        parcel.writeInt(i2);
        long g2 = g();
        c.R(parcel, 3, 8);
        parcel.writeLong(g2);
        c.Q(parcel, L);
    }
}
