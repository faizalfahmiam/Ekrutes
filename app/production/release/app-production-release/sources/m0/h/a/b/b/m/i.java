package m0.h.a.b.b.m;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import java.util.Objects;
import m0.h.a.b.b.m.b;
import m0.h.a.b.e.c.b;
import m0.h.a.b.e.c.c;

public interface i extends IInterface {

    public static abstract class a extends b implements i {
        public a() {
            super("com.google.android.gms.common.internal.IGmsCallbacks");
        }

        @Override // m0.h.a.b.e.c.b
        public final boolean F(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                ((b.h) this).G(parcel.readInt(), parcel.readStrongBinder(), (Bundle) c.a(parcel, Bundle.CREATOR));
            } else if (i == 2) {
                parcel.readInt();
                Bundle bundle = (Bundle) c.a(parcel, Bundle.CREATOR);
                Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
            } else if (i != 3) {
                return false;
            } else {
                int readInt = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                o oVar = (o) c.a(parcel, o.CREATOR);
                b.h hVar = (b.h) this;
                m0.g.a.a.c.i(hVar.a, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
                Objects.requireNonNull(oVar, "null reference");
                hVar.a.t = oVar;
                hVar.G(readInt, readStrongBinder, oVar.f);
            }
            parcel2.writeNoException();
            return true;
        }
    }
}
