package o0.h.a.b.d;

import android.os.IBinder;
import android.os.Parcel;
import o0.h.a.b.c.a;
import o0.h.a.b.e.c.a;
import o0.h.a.b.e.c.c;

public final class i extends a implements h {
    public i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    @Override // o0.h.a.b.d.h
    public final o0.h.a.b.c.a m(o0.h.a.b.c.a aVar, String str, int i, o0.h.a.b.c.a aVar2) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(i);
        c.b(F, aVar2);
        Parcel G = G(2, F);
        o0.h.a.b.c.a G2 = a.AbstractBinderC0077a.G(G.readStrongBinder());
        G.recycle();
        return G2;
    }

    @Override // o0.h.a.b.d.h
    public final o0.h.a.b.c.a n(o0.h.a.b.c.a aVar, String str, int i, o0.h.a.b.c.a aVar2) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(i);
        c.b(F, aVar2);
        Parcel G = G(3, F);
        o0.h.a.b.c.a G2 = a.AbstractBinderC0077a.G(G.readStrongBinder());
        G.recycle();
        return G2;
    }
}
