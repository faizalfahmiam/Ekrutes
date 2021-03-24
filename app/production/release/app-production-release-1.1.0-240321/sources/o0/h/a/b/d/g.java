package o0.h.a.b.d;

import android.os.IBinder;
import android.os.Parcel;
import o0.h.a.b.c.a;
import o0.h.a.b.e.c.a;
import o0.h.a.b.e.c.c;

public final class g extends a implements f {
    public g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    @Override // o0.h.a.b.d.f
    public final int e(o0.h.a.b.c.a aVar, String str, boolean z) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(z ? 1 : 0);
        Parcel G = G(5, F);
        int readInt = G.readInt();
        G.recycle();
        return readInt;
    }

    @Override // o0.h.a.b.d.f
    public final int o(o0.h.a.b.c.a aVar, String str, boolean z) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(z ? 1 : 0);
        Parcel G = G(3, F);
        int readInt = G.readInt();
        G.recycle();
        return readInt;
    }

    @Override // o0.h.a.b.d.f
    public final o0.h.a.b.c.a r(o0.h.a.b.c.a aVar, String str, int i) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(i);
        Parcel G = G(4, F);
        o0.h.a.b.c.a G2 = a.AbstractBinderC0077a.G(G.readStrongBinder());
        G.recycle();
        return G2;
    }

    @Override // o0.h.a.b.d.f
    public final o0.h.a.b.c.a w(o0.h.a.b.c.a aVar, String str, int i) {
        Parcel F = F();
        c.b(F, aVar);
        F.writeString(str);
        F.writeInt(i);
        Parcel G = G(2, F);
        o0.h.a.b.c.a G2 = a.AbstractBinderC0077a.G(G.readStrongBinder());
        G.recycle();
        return G2;
    }

    @Override // o0.h.a.b.d.f
    public final int z() {
        Parcel G = G(6, F());
        int readInt = G.readInt();
        G.recycle();
        return readInt;
    }
}
