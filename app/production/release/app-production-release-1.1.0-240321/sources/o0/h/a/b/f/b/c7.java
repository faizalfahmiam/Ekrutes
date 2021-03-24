package o0.h.a.b.f.b;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import o0.h.a.b.e.e.hc;

public final class c7 implements Runnable {
    public final /* synthetic */ hc f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ AppMeasurementDynamiteService j;

    public c7(AppMeasurementDynamiteService appMeasurementDynamiteService, hc hcVar, String str, String str2, boolean z) {
        this.j = appMeasurementDynamiteService;
        this.f = hcVar;
        this.g = str;
        this.h = str2;
        this.i = z;
    }

    public final void run() {
        s7 x = this.j.a.x();
        hc hcVar = this.f;
        String str = this.g;
        String str2 = this.h;
        boolean z = this.i;
        x.b();
        x.u();
        x.B(new k8(x, str, str2, z, x.x(false), hcVar));
    }
}
