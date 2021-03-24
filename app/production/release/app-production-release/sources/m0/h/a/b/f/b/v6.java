package m0.h.a.b.f.b;

import java.util.concurrent.atomic.AtomicReference;

public final class v6 implements Runnable {
    public final /* synthetic */ AtomicReference f;
    public final /* synthetic */ f6 g;

    public v6(f6 f6Var, AtomicReference atomicReference) {
        this.g = f6Var;
        this.f = atomicReference;
    }

    public final void run() {
        synchronized (this.f) {
            try {
                AtomicReference atomicReference = this.f;
                f6 f6Var = this.g;
                ha haVar = f6Var.a.g;
                t3 p = f6Var.p();
                p.u();
                atomicReference.set(Long.valueOf(haVar.n(p.c, p.M)));
                this.f.notify();
            } catch (Throwable th) {
                this.f.notify();
                throw th;
            }
        }
    }
}
