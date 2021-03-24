package o0.h.a.b.b.m;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import o0.g.a.a.c;
import o0.h.a.b.b.d;

public final class q implements Parcelable.Creator<e> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final e createFromParcel(Parcel parcel) {
        int F = c.F(parcel);
        String str = null;
        IBinder iBinder = null;
        Scope[] scopeArr = null;
        Bundle bundle = null;
        Account account = null;
        d[] dVarArr = null;
        d[] dVarArr2 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (parcel.dataPosition() < F) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    i = c.A(parcel, readInt);
                    break;
                case 2:
                    i2 = c.A(parcel, readInt);
                    break;
                case 3:
                    i3 = c.A(parcel, readInt);
                    break;
                case 4:
                    str = c.n(parcel, readInt);
                    break;
                case 5:
                    iBinder = c.z(parcel, readInt);
                    break;
                case 6:
                    scopeArr = (Scope[]) c.p(parcel, readInt, Scope.CREATOR);
                    break;
                case 7:
                    bundle = c.l(parcel, readInt);
                    break;
                case 8:
                    account = (Account) c.m(parcel, readInt, Account.CREATOR);
                    break;
                case 9:
                default:
                    c.E(parcel, readInt);
                    break;
                case 10:
                    dVarArr = (d[]) c.p(parcel, readInt, d.CREATOR);
                    break;
                case 11:
                    dVarArr2 = (d[]) c.p(parcel, readInt, d.CREATOR);
                    break;
                case 12:
                    z = c.y(parcel, readInt);
                    break;
            }
        }
        c.t(parcel, F);
        return new e(i, i2, i3, str, iBinder, scopeArr, bundle, account, dVarArr, dVarArr2, z);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ e[] newArray(int i) {
        return new e[i];
    }
}
