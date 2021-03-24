package m0.h.a.b.b.m;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import m0.g.a.a.c;
import m0.h.a.b.b.d;
import m0.h.a.b.b.m.m.a;

public final class o extends a {
    public static final Parcelable.Creator<o> CREATOR = new p();
    public Bundle f;
    public d[] g;

    public o() {
    }

    public o(Bundle bundle, d[] dVarArr) {
        this.f = bundle;
        this.g = dVarArr;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int L = c.L(parcel, 20293);
        c.G(parcel, 1, this.f, false);
        c.K(parcel, 2, this.g, i, false);
        c.Q(parcel, L);
    }
}
