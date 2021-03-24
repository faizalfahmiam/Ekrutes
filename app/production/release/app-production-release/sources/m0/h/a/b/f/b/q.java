package m0.h.a.b.f.b;

import android.os.Parcel;
import android.os.Parcelable;
import m0.g.a.a.c;

public final class q implements Parcelable.Creator<n> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final n createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        String str = null;
        m mVar = null;
        String str2 = null;
        long j = 0;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            int i = 65535 & readInt;
            if (i == 2) {
                str = c.n(parcel, readInt);
            } else if (i == 3) {
                mVar = (m) c.m(parcel, readInt, m.CREATOR);
            } else if (i == 4) {
                str2 = c.n(parcel, readInt);
            } else if (i != 5) {
                c.E(parcel, readInt);
            } else {
                j = c.B(parcel, readInt);
            }
        }
        c.t(parcel, F);
        return new n(str, mVar, str2, j);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ n[] newArray(int i) {
        return new n[i];
    }
}
