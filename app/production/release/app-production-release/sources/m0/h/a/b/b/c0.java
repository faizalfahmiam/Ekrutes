package m0.h.a.b.b;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import m0.g.a.a.c;

public final class c0 implements Parcelable.Creator<b0> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final b0 createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        boolean z = false;
        String str = null;
        IBinder iBinder = null;
        boolean z2 = false;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            int i = 65535 & readInt;
            if (i == 1) {
                str = c.n(parcel, readInt);
            } else if (i == 2) {
                iBinder = c.z(parcel, readInt);
            } else if (i == 3) {
                z = c.y(parcel, readInt);
            } else if (i != 4) {
                c.E(parcel, readInt);
            } else {
                z2 = c.y(parcel, readInt);
            }
        }
        c.t(parcel, F);
        return new b0(str, iBinder, z, z2);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ b0[] newArray(int i) {
        return new b0[i];
    }
}
