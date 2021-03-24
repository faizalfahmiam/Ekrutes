package m0.h.a.b.f.b;

import android.os.RemoteException;

public final class w7 implements Runnable {
    public final /* synthetic */ w9 f;
    public final /* synthetic */ s7 g;

    public w7(s7 s7Var, w9 w9Var) {
        this.g = s7Var;
        this.f = w9Var;
    }

    public final void run() {
        s7 s7Var = this.g;
        o3 o3Var = s7Var.d;
        if (o3Var == null) {
            s7Var.j().f.a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            o3Var.i(this.f);
            this.g.s().A();
            this.g.y(o3Var, null, this.f);
            this.g.G();
        } catch (RemoteException e) {
            this.g.j().f.b("Failed to send app launch to the service", e);
        }
    }
}
