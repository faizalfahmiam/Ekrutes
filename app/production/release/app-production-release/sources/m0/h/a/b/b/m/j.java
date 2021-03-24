package m0.h.a.b.b.m;

import android.os.IBinder;
import android.os.Parcel;
import m0.h.a.b.e.c.b;

public final class j implements k {
    public final IBinder a;

    public j(IBinder iBinder) {
        this.a = iBinder;
    }

    public final IBinder asBinder() {
        return this.a;
    }

    @Override // m0.h.a.b.b.m.k
    public final void s(i iVar, e eVar) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder((b) iVar);
            obtain.writeInt(1);
            eVar.writeToParcel(obtain, 0);
            this.a.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
