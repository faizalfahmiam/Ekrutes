package m0.h.a.b.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class d implements b, IInterface {
    public final IBinder a;
    public final String b = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";

    public d(IBinder iBinder) {
        this.a = iBinder;
    }

    public final Parcel F(int i, Parcel parcel) {
        parcel = Parcel.obtain();
        try {
            this.a.transact(i, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e) {
            throw e;
        } finally {
            parcel.recycle();
        }
    }

    public IBinder asBinder() {
        return this.a;
    }

    @Override // m0.h.a.b.e.a.b
    public final String d() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.b);
        Parcel F = F(1, obtain);
        String readString = F.readString();
        F.recycle();
        return readString;
    }

    @Override // m0.h.a.b.e.a.b
    public final boolean x(boolean z) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.b);
        int i = a.a;
        boolean z2 = true;
        obtain.writeInt(1);
        Parcel F = F(2, obtain);
        if (F.readInt() == 0) {
            z2 = false;
        }
        F.recycle();
        return z2;
    }
}
