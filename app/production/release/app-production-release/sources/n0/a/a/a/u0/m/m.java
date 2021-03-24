package n0.a.a.a.u0.m;

import n0.a.a.a.u0.b.a1.h;
import n0.z.c.i;

public final class m extends s {
    public final h h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(k0 k0Var, h hVar) {
        super(k0Var);
        if (hVar != null) {
            this.h = hVar;
            return;
        }
        i.f("annotations");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.r
    public r h1(k0 k0Var) {
        return new m(k0Var, this.h);
    }

    @Override // n0.a.a.a.u0.m.r, n0.a.a.a.u0.b.a1.a
    public h r() {
        return this.h;
    }
}
