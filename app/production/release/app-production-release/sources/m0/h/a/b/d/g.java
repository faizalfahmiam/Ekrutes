package m0.h.a.b.d;

import android.os.IBinder;
import android.os.Parcel;
import m0.h.a.b.c.a;
import m0.h.a.b.e.c.a;
import m0.h.a.b.e.c.c;

public final class g extends a implements f {
    public g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    @Override // m0.h.a.b.d.f
    public final int e(m0.h.a.b.c.a aVar, String str, boolean z) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(z ? 1 : 0);
        Parcel G = G(5, F);
        int readInt = G.readInt();
        G.recycle();
        return readInt;
    }

    @Override // m0.h.a.b.d.f
    public final int o(m0.h.a.b.c.a aVar, String str, boolean z) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(z ? 1 : 0);
        Parcel G = G(3, F);
        int readInt = G.readInt();
        G.recycle();
        return readInt;
    }

    @Override // m0.h.a.b.d.f
    public final m0.h.a.b.c.a r(m0.h.a.b.c.a aVar, String str, int i) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(i);
        Parcel G = G(4, F);
        m0.h.a.b.c.a G2 = a.AbstractBinderC0063a.G(G.readStrongBinder());
        G.recycle();
        return G2;
    }

    @Override // m0.h.a.b.d.f
    public final m0.h.a.b.c.a w(m0.h.a.b.c.a aVar, String str, int i) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(i);
        Parcel G = G(2, F);
        m0.h.a.b.c.a G2 = a.AbstractBinderC0063a.G(G.readStrongBinder());
        G.recycle();
        return G2;
    }

    @Override // m0.h.a.b.d.f
    public final int z() {
        Parcel G = G(6, F());
        int readInt = G.readInt();
        G.recycle();
        return readInt;
    }
}
