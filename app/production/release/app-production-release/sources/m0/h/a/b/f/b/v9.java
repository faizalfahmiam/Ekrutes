package m0.h.a.b.f.b;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import m0.g.a.a.c;

public final class v9 implements Parcelable.Creator<w9> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final w9 createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        Boolean bool = null;
        ArrayList<String> arrayList = null;
        String str8 = null;
        long j6 = -2147483648L;
        boolean z = true;
        boolean z2 = false;
        int i = 0;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = false;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    str = c.n(parcel, readInt);
                    break;
                case 3:
                    str2 = c.n(parcel, readInt);
                    break;
                case 4:
                    str3 = c.n(parcel, readInt);
                    break;
                case 5:
                    str4 = c.n(parcel, readInt);
                    break;
                case 6:
                    j = c.B(parcel, readInt);
                    break;
                case 7:
                    j2 = c.B(parcel, readInt);
                    break;
                case 8:
                    str5 = c.n(parcel, readInt);
                    break;
                case 9:
                    z = c.y(parcel, readInt);
                    break;
                case 10:
                    z2 = c.y(parcel, readInt);
                    break;
                case 11:
                    j6 = c.B(parcel, readInt);
                    break;
                case 12:
                    str6 = c.n(parcel, readInt);
                    break;
                case 13:
                    j3 = c.B(parcel, readInt);
                    break;
                case 14:
                    j4 = c.B(parcel, readInt);
                    break;
                case 15:
                    i = c.A(parcel, readInt);
                    break;
                case 16:
                    z3 = c.y(parcel, readInt);
                    break;
                case 17:
                    z4 = c.y(parcel, readInt);
                    break;
                case 18:
                    z5 = c.y(parcel, readInt);
                    break;
                case 19:
                    str7 = c.n(parcel, readInt);
                    break;
                case 20:
                default:
                    c.E(parcel, readInt);
                    break;
                case 21:
                    int C = c.C(parcel, readInt);
                    if (C != 0) {
                        c.P(parcel, C, 4);
                        bool = Boolean.valueOf(parcel.readInt() != 0);
                        break;
                    } else {
                        bool = null;
                        break;
                    }
                case 22:
                    j5 = c.B(parcel, readInt);
                    break;
                case 23:
                    arrayList = c.o(parcel, readInt);
                    break;
                case 24:
                    str8 = c.n(parcel, readInt);
                    break;
            }
        }
        c.t(parcel, F);
        return new w9(str, str2, str3, str4, j, j2, str5, z, z2, j6, str6, j3, j4, i, z3, z4, z5, str7, bool, j5, arrayList, str8);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ w9[] newArray(int i) {
        return new w9[i];
    }
}
