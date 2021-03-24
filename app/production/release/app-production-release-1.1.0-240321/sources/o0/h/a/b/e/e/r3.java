package o0.h.a.b.e.e;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

public final class r3 extends a implements e2 {
    public r3(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // o0.h.a.b.e.e.e2
    public final Bundle f(Bundle bundle) {
        Parcel F = F();
        w.c(F, bundle);
        Parcel G = G(1, F);
        Bundle bundle2 = (Bundle) w.a(G, Bundle.CREATOR);
        G.recycle();
        return bundle2;
    }
}
