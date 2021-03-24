package p0.a.a.a.u0.m;

import p0.a.a.a.u0.b.a1.h;
import p0.z.c.i;

public class q extends b1 {
    public final b1 b;

    public q(b1 b1Var) {
        if (b1Var != null) {
            this.b = b1Var;
        } else {
            i.f("substitution");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.m.b1
    public boolean a() {
        return this.b.a();
    }

    @Override // p0.a.a.a.u0.m.b1
    public h d(h hVar) {
        if (hVar != null) {
            return this.b.d(hVar);
        }
        i.f("annotations");
        throw null;
    }

    @Override // p0.a.a.a.u0.m.b1
    public boolean f() {
        return this.b.f();
    }

    @Override // p0.a.a.a.u0.m.b1
    public d0 g(d0 d0Var, j1 j1Var) {
        if (d0Var == null) {
            i.f("topLevelType");
            throw null;
        } else if (j1Var != null) {
            return this.b.g(d0Var, j1Var);
        } else {
            i.f("position");
            throw null;
        }
    }
}
