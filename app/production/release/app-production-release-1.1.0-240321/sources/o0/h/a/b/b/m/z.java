package o0.h.a.b.b.m;

import android.os.IBinder;
import android.os.Parcel;
import o0.h.a.b.b.b0;
import o0.h.a.b.e.c.a;
import o0.h.a.b.e.c.c;

public final class z extends a implements x {
    public z(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // o0.h.a.b.b.m.x
    public final boolean t(b0 b0Var, o0.h.a.b.c.a aVar) {
        Parcel F = F();
        int i = c.a;
        boolean z = true;
        F.writeInt(1);
        b0Var.writeToParcel(F, 0);
        c.b(F, aVar);
        Parcel G = G(5, F);
        if (G.readInt() == 0) {
            z = false;
        }
        G.recycle();
        return z;
    }
}
