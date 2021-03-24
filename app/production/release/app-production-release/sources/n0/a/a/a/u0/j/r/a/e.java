package n0.a.a.a.u0.j.r.a;

import m0.k.a.a;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.m.b1;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.q;
import n0.a.a.a.u0.m.y0;

public final class e extends q {
    public final /* synthetic */ boolean c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(b1 b1Var, boolean z, b1 b1Var2) {
        super(b1Var2);
        this.c = z;
    }

    @Override // n0.a.a.a.u0.m.b1
    public boolean b() {
        return this.c;
    }

    @Override // n0.a.a.a.u0.m.b1
    public y0 e(d0 d0Var) {
        y0 e = this.b.e(d0Var);
        r0 r0Var = null;
        if (e == null) {
            return null;
        }
        h d = d0Var.W0().d();
        if (d instanceof r0) {
            r0Var = d;
        }
        return a.P(e, r0Var);
    }
}
