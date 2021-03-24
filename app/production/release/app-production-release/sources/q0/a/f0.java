package q0.a;

import n0.q;
import q0.a.c0;

public abstract class f0<J extends c0> extends l implements v, y {
    public final J i;

    public f0(J j) {
        this.i = j;
    }

    @Override // q0.a.y
    public boolean a() {
        return true;
    }

    @Override // q0.a.y
    public i0 c() {
        return null;
    }

    @Override // q0.a.v
    public void f() {
        Object g;
        J j = this.i;
        if (j != null) {
            g0 g0Var = (g0) j;
            do {
                g = g0Var.g();
                if (g instanceof f0) {
                    if (g != this) {
                        return;
                    }
                } else if ((g instanceof y) && ((y) g).c() != null) {
                    n();
                    return;
                } else {
                    return;
                }
            } while (!g0.f.compareAndSet(g0Var, g, h0.f));
            return;
        }
        throw new q("null cannot be cast to non-null type kotlinx.coroutines.JobSupport");
    }
}
