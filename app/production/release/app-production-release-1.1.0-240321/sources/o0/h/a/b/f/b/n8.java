package o0.h.a.b.f.b;

import android.content.ComponentName;
import android.content.Context;

public final class n8 implements Runnable {
    public final /* synthetic */ j8 f;

    public n8(j8 j8Var) {
        this.f = j8Var;
    }

    public final void run() {
        s7 s7Var = this.f.c;
        a5 a5Var = this.f.c.a;
        Context context = a5Var.a;
        ga gaVar = a5Var.f;
        s7.z(s7Var, new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
