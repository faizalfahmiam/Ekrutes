package o0.h.a.b.f.b;

import android.os.Parcel;
import android.os.Parcelable;
import o0.g.a.a.c;

public final class q9 implements Parcelable.Creator<r9> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final r9 createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        String str = null;
        Long l = null;
        Float f = null;
        String str2 = null;
        String str3 = null;
        Double d = null;
        long j = 0;
        int i = 0;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    i = c.A(parcel, readInt);
                    break;
                case 2:
                    str = c.n(parcel, readInt);
                    break;
                case 3:
                    j = c.B(parcel, readInt);
                    break;
                case 4:
                    int C = c.C(parcel, readInt);
                    if (C != 0) {
                        c.P(parcel, C, 8);
                        l = Long.valueOf(parcel.readLong());
                        break;
                    } else {
                        l = null;
                        break;
                    }
                case 5:
                    int C2 = c.C(parcel, readInt);
                    if (C2 != 0) {
                        c.P(parcel, C2, 4);
                        f = Float.valueOf(parcel.readFloat());
                        break;
                    } else {
                        f = null;
                        break;
                    }
                case 6:
                    str2 = c.n(parcel, readInt);
                    break;
                case 7:
                    str3 = c.n(parcel, readInt);
                    break;
                case 8:
                    int C3 = c.C(parcel, readInt);
                    if (C3 != 0) {
                        c.P(parcel, C3, 8);
                        d = Double.valueOf(parcel.readDouble());
                        break;
                    } else {
                        d = null;
                        break;
                    }
                default:
                    c.E(parcel, readInt);
                    break;
            }
        }
        c.t(parcel, F);
        return new r9(i, str, j, l, f, str2, str3, d);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ r9[] newArray(int i) {
        return new r9[i];
    }
}
