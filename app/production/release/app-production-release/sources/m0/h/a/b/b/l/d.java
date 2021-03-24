package m0.h.a.b.b.l;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import m0.g.a.a.c;

public final class d implements Parcelable.Creator<Scope> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final Scope createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        int i = 0;
        String str = null;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = c.A(parcel, readInt);
            } else if (i2 != 2) {
                c.E(parcel, readInt);
            } else {
                str = c.n(parcel, readInt);
            }
        }
        c.t(parcel, F);
        return new Scope(i, str);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Scope[] newArray(int i) {
        return new Scope[i];
    }
}
