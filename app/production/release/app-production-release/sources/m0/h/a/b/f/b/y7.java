package m0.h.a.b.f.b;

import android.os.Bundle;
import android.os.RemoteException;

public final class y7 implements Runnable {
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ w9 g;
    public final /* synthetic */ s7 h;

    public y7(s7 s7Var, Bundle bundle, w9 w9Var) {
        this.h = s7Var;
        this.f = bundle;
        this.g = w9Var;
    }

    public final void run() {
        s7 s7Var = this.h;
        o3 o3Var = s7Var.d;
        if (o3Var == null) {
            s7Var.j().f.a("Failed to send default event parameters to service");
            return;
        }
        try {
            o3Var.v(this.f, this.g);
        } catch (RemoteException e) {
            this.h.j().f.b("Failed to send default event parameters to service", e);
        }
    }
}
