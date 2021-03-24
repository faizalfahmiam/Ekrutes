package m0.h.a.b.f.b;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import m0.h.a.b.e.e.hc;

public final class b9 implements Runnable {
    public final /* synthetic */ hc f;
    public final /* synthetic */ AppMeasurementDynamiteService g;

    public b9(AppMeasurementDynamiteService appMeasurementDynamiteService, hc hcVar) {
        this.g = appMeasurementDynamiteService;
        this.f = hcVar;
    }

    public final void run() {
        this.g.a.t().N(this.f, this.g.a.c());
    }
}
