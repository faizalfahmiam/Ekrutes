package o0.h.a.b.f.b;

import android.os.RemoteException;

public final class v7 implements Runnable {
    public final /* synthetic */ w9 f;
    public final /* synthetic */ s7 g;

    public v7(s7 s7Var, w9 w9Var) {
        this.g = s7Var;
        this.f = w9Var;
    }

    public final void run() {
        s7 s7Var = this.g;
        o3 o3Var = s7Var.d;
        if (o3Var == null) {
            s7Var.j().f.a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            o3Var.B(this.f);
        } catch (RemoteException e) {
            this.g.j().f.b("Failed to reset data on the service: remote exception", e);
        }
        this.g.G();
    }
}
