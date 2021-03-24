package o0.h.b.q;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import o0.g.a.a.c;

public final class y implements Parcelable.Creator<b> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final b createFromParcel(Parcel parcel) {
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
        return new b(bundle);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ b[] newArray(int i) {
        return new b[i];
    }
}
