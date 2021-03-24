package m0.h.a.b.f.b;

import android.os.RemoteException;

public final class z7 implements Runnable {
    public final /* synthetic */ k7 f;
    public final /* synthetic */ s7 g;

    public z7(s7 s7Var, k7 k7Var) {
        this.g = s7Var;
        this.f = k7Var;
    }

    public final void run() {
        s7 s7Var = this.g;
        o3 o3Var = s7Var.d;
        if (o3Var == null) {
            s7Var.j().f.a("Failed to send current screen to service");
            return;
        }
        try {
            k7 k7Var = this.f;
            if (k7Var == null) {
                o3Var.A(0, null, null, s7Var.a.a.getPackageName());
            } else {
                o3Var.A(k7Var.c, k7Var.a, k7Var.b, s7Var.a.a.getPackageName());
            }
            this.g.G();
        } catch (RemoteException e) {
            this.g.j().f.b("Failed to send current screen to the service", e);
        }
    }
}
