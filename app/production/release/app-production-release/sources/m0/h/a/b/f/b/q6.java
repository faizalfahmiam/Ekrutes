package m0.h.a.b.f.b;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public final class q6 implements Runnable {
    public final /* synthetic */ AtomicReference f;
    public final /* synthetic */ f6 g;

    public q6(f6 f6Var, AtomicReference atomicReference) {
        this.g = f6Var;
        this.f = atomicReference;
    }

    public final void run() {
        String str;
        synchronized (this.f) {
            try {
                AtomicReference atomicReference = this.f;
                f6 f6Var = this.g;
                ha haVar = f6Var.a.g;
                t3 p = f6Var.p();
                p.u();
                String str2 = p.c;
                Objects.requireNonNull(haVar);
                p3<String> p3Var = p.L;
                if (str2 == null) {
                    str = null;
                } else {
                    str = haVar.c.g(str2, p3Var.a);
                }
                atomicReference.set(p3Var.a(str));
                this.f.notify();
            } catch (Throwable th) {
                this.f.notify();
                throw th;
            }
        }
    }
}
