package m0.h.a.b.b.m;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import m0.g.a.a.c;
import m0.h.a.b.b.d;

public final class p implements Parcelable.Creator<o> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final o createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        Bundle bundle = null;
        d[] dVarArr = null;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            int i = 65535 & readInt;
            if (i == 1) {
                bundle = c.l(parcel, readInt);
            } else if (i != 2) {
                c.E(parcel, readInt);
            } else {
                dVarArr = (d[]) c.p(parcel, readInt, d.CREATOR);
            }
        }
        c.t(parcel, F);
        return new o(bundle, dVarArr);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ o[] newArray(int i) {
        return new o[i];
    }
}
