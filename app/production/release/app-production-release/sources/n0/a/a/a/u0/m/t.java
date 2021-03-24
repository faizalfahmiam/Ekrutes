package n0.a.a.a.u0.m;

import n0.a.a.a.u0.b.a1.h;
import n0.z.c.f;
import n0.z.c.i;

public final class t extends b1 {
    public final b1 b;
    public final b1 c;

    public t(b1 b1Var, b1 b1Var2, f fVar) {
        this.b = b1Var;
        this.c = b1Var2;
    }

    @Override // n0.a.a.a.u0.m.b1
    public boolean a() {
        return this.b.a() || this.c.a();
    }

    @Override // n0.a.a.a.u0.m.b1
    public boolean b() {
        return this.b.b() || this.c.b();
    }

    @Override // n0.a.a.a.u0.m.b1
    public h d(h hVar) {
        if (hVar != null) {
            return this.c.d(this.b.d(hVar));
        }
        i.f("annotations");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.b1
    public y0 e(d0 d0Var) {
        y0 e = this.b.e(d0Var);
        return e != null ? e : this.c.e(d0Var);
    }

    @Override // n0.a.a.a.u0.m.b1
    public boolean f() {
        return false;
    }

    @Override // n0.a.a.a.u0.m.b1
    public d0 g(d0 d0Var, j1 j1Var) {
        if (d0Var == null) {
            i.f("topLevelType");
            throw null;
        } else if (j1Var != null) {
            return this.c.g(this.b.g(d0Var, j1Var), j1Var);
        } else {
            i.f("position");
            throw null;
        }
    }
}
