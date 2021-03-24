package o0.h.a.b.b;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import o0.g.a.a.c;

public final class r implements Parcelable.Creator<b> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final b createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        int i = 0;
        PendingIntent pendingIntent = null;
        String str = null;
        int i2 = 0;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            int i3 = 65535 & readInt;
            if (i3 == 1) {
                i = c.A(parcel, readInt);
            } else if (i3 == 2) {
                i2 = c.A(parcel, readInt);
            } else if (i3 == 3) {
                pendingIntent = (PendingIntent) c.m(parcel, readInt, PendingIntent.CREATOR);
            } else if (i3 != 4) {
                c.E(parcel, readInt);
            } else {
                str = c.n(parcel, readInt);
            }
        }
        c.t(parcel, F);
        return new b(i, i2, pendingIntent, str);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ b[] newArray(int i) {
        return new b[i];
    }
}
