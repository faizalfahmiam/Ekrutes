package o0.h.a.b.b;

import android.os.Parcel;
import android.os.Parcelable;
import o0.g.a.a.c;

public final class s implements Parcelable.Creator<d> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final d createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        String str = null;
        int i = 0;
        long j = -1;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                str = c.n(parcel, readInt);
            } else if (i2 == 2) {
                i = c.A(parcel, readInt);
            } else if (i2 != 3) {
                c.E(parcel, readInt);
            } else {
                j = c.B(parcel, readInt);
            }
        }
        c.t(parcel, F);
        return new d(str, i, j);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ d[] newArray(int i) {
        return new d[i];
    }
}
