package m0.h.a.b.b.m;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import m0.g.a.a.c;
import m0.h.a.b.b.d;
import m0.h.a.b.b.f;
import m0.h.a.b.b.m.h;
import m0.h.a.b.b.m.m.a;

public class e extends a {
    public static final Parcelable.Creator<e> CREATOR = new q();
    public final int f;
    public final int g;
    public int h;
    public String i;
    public IBinder j;
    public Scope[] k;
    public Bundle l;
    public Account m;
    public d[] n;
    public d[] o;
    public boolean p;

    public e(int i2) {
        this.f = 4;
        this.h = f.a;
        this.g = i2;
        this.p = true;
    }

    public e(int i2, int i3, int i4, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, d[] dVarArr, d[] dVarArr2, boolean z) {
        this.f = i2;
        this.g = i3;
        this.h = i4;
        if ("com.google.android.gms".equals(str)) {
            this.i = "com.google.android.gms";
        } else {
            this.i = str;
        }
        if (i2 < 2) {
            Account account2 = null;
            if (iBinder != null) {
                h G = h.a.G(iBinder);
                int i5 = a.a;
                if (G != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        account2 = G.j();
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        throw th;
                    }
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                }
            }
            this.m = account2;
        } else {
            this.j = iBinder;
            this.m = account;
        }
        this.k = scopeArr;
        this.l = bundle;
        this.n = dVarArr;
        this.o = dVarArr2;
        this.p = z;
    }

    public void writeToParcel(Parcel parcel, int i2) {
        int L = c.L(parcel, 20293);
        int i3 = this.f;
        c.R(parcel, 1, 4);
        parcel.writeInt(i3);
        int i4 = this.g;
        c.R(parcel, 2, 4);
        parcel.writeInt(i4);
        int i5 = this.h;
        c.R(parcel, 3, 4);
        parcel.writeInt(i5);
        c.J(parcel, 4, this.i, false);
        c.H(parcel, 5, this.j, false);
        c.K(parcel, 6, this.k, i2, false);
        c.G(parcel, 7, this.l, false);
        c.I(parcel, 8, this.m, i2, false);
        c.K(parcel, 10, this.n, i2, false);
        c.K(parcel, 11, this.o, i2, false);
        boolean z = this.p;
        c.R(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        c.Q(parcel, L);
    }
}
