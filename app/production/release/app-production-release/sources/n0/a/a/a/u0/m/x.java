package n0.a.a.a.u0.m;

import java.util.List;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.i.c;
import n0.a.a.a.u0.i.j;
import n0.a.a.a.u0.m.n1.e;
import n0.z.c.i;

public abstract class x extends i1 implements r0, e {
    public final k0 g;
    public final k0 h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x(k0 k0Var, k0 k0Var2) {
        super(null);
        if (k0Var == null) {
            i.f("lowerBound");
            throw null;
        } else if (k0Var2 != null) {
            this.g = k0Var;
            this.h = k0Var2;
        } else {
            i.f("upperBound");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.m.r0
    public d0 P0() {
        return this.g;
    }

    @Override // n0.a.a.a.u0.m.r0
    public boolean R0(d0 d0Var) {
        return false;
    }

    @Override // n0.a.a.a.u0.m.d0
    public List<y0> V0() {
        return d1().V0();
    }

    @Override // n0.a.a.a.u0.m.d0
    public v0 W0() {
        return d1().W0();
    }

    @Override // n0.a.a.a.u0.m.d0
    public boolean X0() {
        return d1().X0();
    }

    public abstract k0 d1();

    public abstract String e1(c cVar, j jVar);

    @Override // n0.a.a.a.u0.b.a1.a
    public h r() {
        return d1().r();
    }

    public String toString() {
        return c.b.w(this);
    }

    @Override // n0.a.a.a.u0.m.r0
    public d0 v0() {
        return this.h;
    }

    @Override // n0.a.a.a.u0.m.d0
    public n0.a.a.a.u0.j.w.i y() {
        return d1().y();
    }
}
