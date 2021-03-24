package o0.h.a.b.f.b;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import o0.g.a.a.c;

public final class o implements Parcelable.Creator<m> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final m createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        Bundle bundle = null;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            if ((65535 & readInt) != 2) {
                c.E(parcel, readInt);
            } else {
                bundle = c.l(parcel, readInt);
            }
        }
        c.t(parcel, F);
        return new m(bundle);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ m[] newArray(int i) {
        return new m[i];
    }
}
