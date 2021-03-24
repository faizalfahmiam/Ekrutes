package o0.h.a.b.f.b;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import o0.h.a.b.b.m.b;
import o0.h.a.b.b.m.f;

public final class x3 extends b<o3> {
    public x3(Context context, Looper looper, b.a aVar, b.AbstractC0075b bVar) {
        super(context, looper, f.a(context), o0.h.a.b.b.f.b, 93, aVar, bVar, null);
    }

    /* Return type fixed from 'android.os.IInterface' to match base method */
    @Override // o0.h.a.b.b.m.b
    public final /* synthetic */ o3 c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return queryLocalInterface instanceof o3 ? (o3) queryLocalInterface : new q3(iBinder);
    }

    @Override // o0.h.a.b.b.m.b
    public final int g() {
        return 12451000;
    }

    @Override // o0.h.a.b.b.m.b
    public final String k() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // o0.h.a.b.b.m.b
    public final String l() {
        return "com.google.android.gms.measurement.START";
    }
}
