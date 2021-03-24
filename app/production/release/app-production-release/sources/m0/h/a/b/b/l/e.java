package m0.h.a.b.b.l;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import m0.g.a.a.c;

public final class e implements Parcelable.Creator<Status> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final Status createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        int i = 0;
        String str = null;
        PendingIntent pendingIntent = null;
        int i2 = 0;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            int i3 = 65535 & readInt;
            if (i3 == 1) {
                i2 = c.A(parcel, readInt);
            } else if (i3 == 2) {
                str = c.n(parcel, readInt);
            } else if (i3 == 3) {
                pendingIntent = (PendingIntent) c.m(parcel, readInt, PendingIntent.CREATOR);
            } else if (i3 != 1000) {
                c.E(parcel, readInt);
            } else {
                i = c.A(parcel, readInt);
            }
        }
        c.t(parcel, F);
        return new Status(i, i2, str, pendingIntent);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status[] newArray(int i) {
        return new Status[i];
    }
}
