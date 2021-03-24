package m0.h.a.b.f.b;

import android.os.RemoteException;

public final class e8 implements Runnable {
    public final /* synthetic */ w9 f;
    public final /* synthetic */ s7 g;

    public e8(s7 s7Var, w9 w9Var) {
        this.g = s7Var;
        this.f = w9Var;
    }

    public final void run() {
        s7 s7Var = this.g;
        o3 o3Var = s7Var.d;
        if (o3Var == null) {
            s7Var.j().f.a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            o3Var.p(this.f);
            this.g.G();
        } catch (RemoteException e) {
            this.g.j().f.b("Failed to send measurementEnabled to the service", e);
        }
    }
}
