package p0.a.a.a.u0.d.a.e0;

import o0.k.a.a;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.e0;
import p0.a.a.a.u0.m.f1;
import p0.a.a.a.u0.m.i1;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.o;
import p0.a.a.a.u0.m.o1.c;
import p0.a.a.a.u0.m.r;
import p0.a.a.a.u0.m.x;
import p0.z.c.i;

public final class f extends r implements o {
    public final k0 g;

    public f(k0 k0Var) {
        if (k0Var != null) {
            this.g = k0Var;
        } else {
            i.f("delegate");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.m.d0, p0.a.a.a.u0.m.r
    public boolean X0() {
        return false;
    }

    @Override // p0.a.a.a.u0.m.o
    public boolean Z() {
        return true;
    }

    @Override // p0.a.a.a.u0.m.k0
    public k0 d1(boolean z) {
        return z ? this.g.a1(true) : this;
    }

    @Override // p0.a.a.a.u0.m.r
    public k0 f1() {
        return this.g;
    }

    @Override // p0.a.a.a.u0.m.o
    public d0 g0(d0 d0Var) {
        if (d0Var != null) {
            i1 Z0 = d0Var.Z0();
            if (!f1.g(Z0) && !c.U(Z0)) {
                return Z0;
            }
            if (Z0 instanceof k0) {
                return i1((k0) Z0);
            }
            if (Z0 instanceof x) {
                x xVar = (x) Z0;
                return a.l3(e0.b(i1(xVar.g), i1(xVar.h)), a.C0(Z0));
            }
            throw new IllegalStateException(("Incorrect type: " + Z0).toString());
        }
        i.f("replacement");
        throw null;
    }

    @Override // p0.a.a.a.u0.m.r
    public r h1(k0 k0Var) {
        return new f(k0Var);
    }

    public final k0 i1(k0 k0Var) {
        k0 d12 = k0Var.a1(false);
        return !c.U(k0Var) ? d12 : new f(d12);
    }

    /* renamed from: j1 */
    public f e1(h hVar) {
        if (hVar != null) {
            return new f(this.g.e1(hVar));
        }
        i.f("newAnnotations");
        throw null;
    }
}
