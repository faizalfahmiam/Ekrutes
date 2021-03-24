package m0.h.a.b.e.e;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

public final class e extends a implements c {
    public e(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // m0.h.a.b.e.e.c
    public final int a() {
        Parcel G = G(2, F());
        int readInt = G.readInt();
        G.recycle();
        return readInt;
    }

    @Override // m0.h.a.b.e.e.c
    public final void k(String str, String str2, Bundle bundle, long j) {
        Parcel F = F();
        F.writeString(str);
        F.writeString(str2);
        w.c(F, bundle);
        F.writeLong(j);
        H(1, F);
    }
}
