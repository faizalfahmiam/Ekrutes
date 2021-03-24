package m0.h.a.b.f.b;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import m0.h.a.b.e.e.hc;

public final class c6 implements Runnable {
    public final /* synthetic */ hc f;
    public final /* synthetic */ AppMeasurementDynamiteService g;

    public c6(AppMeasurementDynamiteService appMeasurementDynamiteService, hc hcVar) {
        this.g = appMeasurementDynamiteService;
        this.f = hcVar;
    }

    public final void run() {
        s7 x = this.g.a.x();
        hc hcVar = this.f;
        x.b();
        x.u();
        x.B(new x7(x, x.x(false), hcVar));
    }
}
