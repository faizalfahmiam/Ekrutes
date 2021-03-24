package m0.h.a.b.f.b;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import m0.h.a.b.e.e.hc;

public final class u9 implements Runnable {
    public final /* synthetic */ hc f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ AppMeasurementDynamiteService i;

    public u9(AppMeasurementDynamiteService appMeasurementDynamiteService, hc hcVar, String str, String str2) {
        this.i = appMeasurementDynamiteService;
        this.f = hcVar;
        this.g = str;
        this.h = str2;
    }

    public final void run() {
        s7 x = this.i.a.x();
        hc hcVar = this.f;
        String str = this.g;
        String str2 = this.h;
        x.b();
        x.u();
        x.B(new i8(x, str, str2, x.x(false), hcVar));
    }
}
