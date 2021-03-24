package o0.h.a.b.f.b;

import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public final class x6 implements Runnable {
    public final /* synthetic */ AtomicReference f;
    public final /* synthetic */ f6 g;

    public x6(f6 f6Var, AtomicReference atomicReference) {
        this.g = f6Var;
        this.f = atomicReference;
    }

    public final void run() {
        double d;
        synchronized (this.f) {
            try {
                AtomicReference atomicReference = this.f;
                f6 f6Var = this.g;
                ha haVar = f6Var.a.g;
                t3 p = f6Var.p();
                p.u();
                String str = p.c;
                p3<Double> p3Var = p.O;
                Objects.requireNonNull(haVar);
                if (str != null) {
                    String g2 = haVar.c.g(str, p3Var.a);
                    if (!TextUtils.isEmpty(g2)) {
                        try {
                            d = p3Var.a(Double.valueOf(Double.parseDouble(g2))).doubleValue();
                        } catch (NumberFormatException unused) {
                        }
                        atomicReference.set(Double.valueOf(d));
                        this.f.notify();
                    }
                }
                d = p3Var.a(null).doubleValue();
                atomicReference.set(Double.valueOf(d));
                this.f.notify();
            } catch (Throwable th) {
                this.f.notify();
                throw th;
            }
        }
    }
}
