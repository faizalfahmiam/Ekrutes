package n0.a.a.a.u0.m;

import m0.k.a.a;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.m.g;
import n0.a.a.a.u0.m.l1.b;
import n0.a.a.a.u0.m.l1.h;
import n0.a.a.a.u0.m.n1.c;
import n0.z.c.f;
import n0.z.c.i;

public final class p extends r implements o, c {
    public final k0 g;

    public p(k0 k0Var) {
        this.g = k0Var;
    }

    public p(k0 k0Var, f fVar) {
        this.g = k0Var;
    }

    public static final p i1(i1 i1Var) {
        if (i1Var instanceof p) {
            return (p) i1Var;
        }
        i1Var.W0();
        boolean z = false;
        if (((i1Var.W0().d() instanceof r0) || (i1Var instanceof h)) && !c.a(new b(false, true, false, null, 12), a.f2(i1Var), g.a.b.a)) {
            z = true;
        }
        if (!z) {
            return null;
        }
        if (i1Var instanceof x) {
            x xVar = (x) i1Var;
            i.a(xVar.g.W0(), xVar.h.W0());
        }
        return new p(a.f2(i1Var), null);
    }

    @Override // n0.a.a.a.u0.m.r, n0.a.a.a.u0.m.d0
    public boolean X0() {
        return false;
    }

    @Override // n0.a.a.a.u0.m.o
    public boolean Z() {
        this.g.W0();
        return this.g.W0().d() instanceof r0;
    }

    @Override // n0.a.a.a.u0.m.k0
    public k0 d1(boolean z) {
        return z ? this.g.a1(z) : this;
    }

    @Override // n0.a.a.a.u0.m.r
    public k0 f1() {
        return this.g;
    }

    @Override // n0.a.a.a.u0.m.o
    public d0 g0(d0 d0Var) {
        if (d0Var != null) {
            return n0.a(d0Var.Z0());
        }
        i.f("replacement");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.r
    public r h1(k0 k0Var) {
        return new p(k0Var);
    }

    /* renamed from: j1 */
    public p e1(n0.a.a.a.u0.b.a1.h hVar) {
        if (hVar != null) {
            return new p(this.g.e1(hVar));
        }
        i.f("newAnnotations");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.k0
    public String toString() {
        return this.g + "!!";
    }
}
