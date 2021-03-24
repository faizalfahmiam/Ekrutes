package o0.h.a.b.f.b;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import o0.h.a.b.b.f;
import o0.h.a.b.e.e.hc;

public final class a8 implements Runnable {
    public final /* synthetic */ hc f;
    public final /* synthetic */ n g;
    public final /* synthetic */ String h;
    public final /* synthetic */ AppMeasurementDynamiteService i;

    public a8(AppMeasurementDynamiteService appMeasurementDynamiteService, hc hcVar, n nVar, String str) {
        this.i = appMeasurementDynamiteService;
        this.f = hcVar;
        this.g = nVar;
        this.h = str;
    }

    public final void run() {
        s7 x = this.i.a.x();
        hc hcVar = this.f;
        n nVar = this.g;
        String str = this.h;
        x.b();
        x.u();
        s9 e = x.e();
        Objects.requireNonNull(e);
        if (f.b.c(e.a.a, 12451000) != 0) {
            x.j().i.a("Not bundling data. Service unavailable or out of date");
            x.e().O(hcVar, new byte[0]);
            return;
        }
        x.B(new c8(x, nVar, str, hcVar));
    }
}
