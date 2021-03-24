package o0.h.a.b.e.e;

import android.os.Bundle;
import android.os.Parcel;

public abstract class kc extends w0 implements hc {
    public kc() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // o0.h.a.b.e.e.w0
    public final boolean F(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        ((ec) this).f((Bundle) w.a(parcel, Bundle.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
