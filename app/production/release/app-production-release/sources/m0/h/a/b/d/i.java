package m0.h.a.b.d;

import android.os.IBinder;
import android.os.Parcel;
import m0.h.a.b.c.a;
import m0.h.a.b.e.c.a;
import m0.h.a.b.e.c.c;

public final class i extends a implements h {
    public i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    @Override // m0.h.a.b.d.h
    public final m0.h.a.b.c.a m(m0.h.a.b.c.a aVar, String str, int i, m0.h.a.b.c.a aVar2) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(i);
        c.b(F, aVar2);
        Parcel G = G(2, F);
        m0.h.a.b.c.a G2 = a.AbstractBinderC0063a.G(G.readStrongBinder());
        G.recycle();
        return G2;
    }

    @Override // m0.h.a.b.d.h
    public final m0.h.a.b.c.a n(m0.h.a.b.c.a aVar, String str, int i, m0.h.a.b.c.a aVar2) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(i);
        c.b(F, aVar2);
        Parcel G = G(3, F);
        m0.h.a.b.c.a G2 = a.AbstractBinderC0063a.G(G.readStrongBinder());
        G.recycle();
        return G2;
    }
}
