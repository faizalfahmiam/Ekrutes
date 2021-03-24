package m0.h.a.b.b.m;

import android.os.IBinder;
import android.os.Parcel;
import m0.h.a.b.c.a;
import m0.h.a.b.e.c.a;

public final class w extends a implements v {
    public w(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // m0.h.a.b.b.m.v
    public final m0.h.a.b.c.a b() {
        Parcel G = G(1, F());
        m0.h.a.b.c.a G2 = a.AbstractBinderC0063a.G(G.readStrongBinder());
        G.recycle();
        return G2;
    }

    @Override // m0.h.a.b.b.m.v
    public final int c() {
        Parcel G = G(2, F());
        int readInt = G.readInt();
        G.recycle();
        return readInt;
    }
}
