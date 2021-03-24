package o0.h.a.b.f.b;

import android.os.RemoteException;
import o0.h.a.b.e.e.hc;

public final class x7 implements Runnable {
    public final /* synthetic */ w9 f;
    public final /* synthetic */ hc g;
    public final /* synthetic */ s7 h;

    public x7(s7 s7Var, w9 w9Var, hc hcVar) {
        this.h = s7Var;
        this.f = w9Var;
        this.g = hcVar;
    }

    public final void run() {
        String str = null;
        try {
            s7 s7Var = this.h;
            o3 o3Var = s7Var.d;
            if (o3Var == null) {
                s7Var.j().f.a("Failed to get app instance id");
            } else {
                str = o3Var.u(this.f);
                if (str != null) {
                    this.h.o().g.set(str);
                    this.h.l().l.b(str);
                }
                this.h.G();
            }
        } catch (RemoteException e) {
            this.h.j().f.b("Failed to get app instance id", e);
        } catch (Throwable th) {
            this.h.e().L(this.g, null);
            throw th;
        }
        this.h.e().L(this.g, str);
    }
}
