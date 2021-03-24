package o0.h.a.b.f.b;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

public final class u7 implements Runnable {
    public final /* synthetic */ AtomicReference f;
    public final /* synthetic */ w9 g;
    public final /* synthetic */ s7 h;

    public u7(s7 s7Var, AtomicReference atomicReference, w9 w9Var) {
        this.h = s7Var;
        this.f = atomicReference;
        this.g = w9Var;
    }

    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.f) {
            try {
                s7 s7Var = this.h;
                o3 o3Var = s7Var.d;
                if (o3Var == null) {
                    s7Var.j().f.a("Failed to get app instance id");
                    this.f.notify();
                    return;
                }
                this.f.set(o3Var.u(this.g));
                String str = (String) this.f.get();
                if (str != null) {
                    this.h.o().g.set(str);
                    this.h.l().l.b(str);
                }
                this.h.G();
                atomicReference = this.f;
                atomicReference.notify();
            } catch (RemoteException e) {
                this.h.j().f.b("Failed to get app instance id", e);
                atomicReference = this.f;
            } catch (Throwable th) {
                this.f.notify();
                throw th;
            }
        }
    }
}
