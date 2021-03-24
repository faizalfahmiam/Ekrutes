package m0.h.a.b.f.b;

import android.content.Intent;

public final /* synthetic */ class s8 implements Runnable {
    public final p8 f;
    public final int g;
    public final w3 h;
    public final Intent i;

    public s8(p8 p8Var, int i2, w3 w3Var, Intent intent) {
        this.f = p8Var;
        this.g = i2;
        this.h = w3Var;
        this.i = intent;
    }

    public final void run() {
        p8 p8Var = this.f;
        int i2 = this.g;
        w3 w3Var = this.h;
        Intent intent = this.i;
        if (p8Var.a.c(i2)) {
            w3Var.n.b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i2));
            p8Var.b().n.a("Completed wakeful intent.");
            p8Var.a.a(intent);
        }
    }
}
