package m0.h.a.b.f.b;

import java.util.Objects;
import m0.g.a.a.c;

public final class p6 implements Runnable {
    public final /* synthetic */ e6 f;
    public final /* synthetic */ f6 g;

    public p6(f6 f6Var, e6 e6Var) {
        this.g = f6Var;
        this.f = e6Var;
    }

    public final void run() {
        e6 e6Var;
        f6 f6Var = this.g;
        e6 e6Var2 = this.f;
        f6Var.b();
        Objects.requireNonNull(f6Var.a);
        f6Var.u();
        if (!(e6Var2 == null || e6Var2 == (e6Var = f6Var.d))) {
            c.k(e6Var == null, "EventInterceptor already set.");
        }
        f6Var.d = e6Var2;
    }
}
