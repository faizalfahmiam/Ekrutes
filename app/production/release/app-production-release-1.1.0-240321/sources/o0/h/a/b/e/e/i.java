package o0.h.a.b.e.e;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import o0.g.a.a.c;

public final class i implements Parcelable.Creator<f> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final f createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        long j = 0;
        long j2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        Bundle bundle = null;
        boolean z = false;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    j = c.B(parcel, readInt);
                    break;
                case 2:
                    j2 = c.B(parcel, readInt);
                    break;
                case 3:
                    z = c.y(parcel, readInt);
                    break;
                case 4:
                    str = c.n(parcel, readInt);
                    break;
                case 5:
                    str2 = c.n(parcel, readInt);
                    break;
                case 6:
                    str3 = c.n(parcel, readInt);
                    break;
                case 7:
                    bundle = c.l(parcel, readInt);
                    break;
                default:
                    c.E(parcel, readInt);
                    break;
            }
        }
        c.t(parcel, F);
        return new f(j, j2, z, str, str2, str3, bundle);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ f[] newArray(int i) {
        return new f[i];
    }
}
