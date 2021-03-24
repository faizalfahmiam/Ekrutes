package o0.h.a.b.f.b;

import android.os.Parcel;
import android.os.Parcelable;
import o0.g.a.a.c;

public final class ia implements Parcelable.Creator<fa> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final fa createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        String str = null;
        String str2 = null;
        r9 r9Var = null;
        String str3 = null;
        n nVar = null;
        n nVar2 = null;
        n nVar3 = null;
        boolean z = false;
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
                    r9Var = (r9) c.m(parcel, readInt, r9.CREATOR);
                    break;
                case 5:
                    j = c.B(parcel, readInt);
                    break;
                case 6:
                    z = c.y(parcel, readInt);
                    break;
                case 7:
                    str3 = c.n(parcel, readInt);
                    break;
                case 8:
                    nVar = (n) c.m(parcel, readInt, n.CREATOR);
                    break;
                case 9:
                    j2 = c.B(parcel, readInt);
                    break;
                case 10:
                    nVar2 = (n) c.m(parcel, readInt, n.CREATOR);
                    break;
                case 11:
                    j3 = c.B(parcel, readInt);
                    break;
                case 12:
                    nVar3 = (n) c.m(parcel, readInt, n.CREATOR);
                    break;
                default:
                    c.E(parcel, readInt);
                    break;
            }
        }
        c.t(parcel, F);
        return new fa(str, str2, r9Var, j, z, str3, nVar, j2, nVar2, j3, nVar3);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ fa[] newArray(int i) {
        return new fa[i];
    }
}
