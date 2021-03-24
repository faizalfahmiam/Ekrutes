package o0.h.a.b.e.e;

import android.os.Bundle;
import android.os.Parcel;
import o0.h.a.b.e.e.h;

public abstract class b extends w0 implements c {
    public b() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // o0.h.a.b.e.e.w0
    public final boolean F(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ((h.c) this).k(parcel.readString(), parcel.readString(), (Bundle) w.a(parcel, Bundle.CREATOR), parcel.readLong());
            parcel2.writeNoException();
        } else if (i != 2) {
            return false;
        } else {
            int a = ((h.c) this).a();
            parcel2.writeNoException();
            parcel2.writeInt(a);
        }
        return true;
    }
}
