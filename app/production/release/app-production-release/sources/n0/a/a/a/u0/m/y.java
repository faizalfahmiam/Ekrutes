package n0.a.a.a.u0.m;

import m0.b.a.a.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.i.c;
import n0.a.a.a.u0.i.j;
import n0.a.a.a.u0.m.l1.f;
import n0.q;
import n0.z.c.i;

public final class y extends x implements o {
    public y(k0 k0Var, k0 k0Var2) {
        super(k0Var, k0Var2);
    }

    @Override // n0.a.a.a.u0.m.o
    public boolean Z() {
        return (this.g.W0().d() instanceof r0) && i.a(this.g.W0(), this.h.W0());
    }

    @Override // n0.a.a.a.u0.m.i1
    public i1 a1(boolean z) {
        return e0.b(this.g.a1(z), this.h.a1(z));
    }

    @Override // n0.a.a.a.u0.m.i1
    public i1 c1(h hVar) {
        if (hVar != null) {
            return e0.b(this.g.e1(hVar), this.h.e1(hVar));
        }
        i.f("newAnnotations");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.x
    public k0 d1() {
        return this.g;
    }

    @Override // n0.a.a.a.u0.m.x
    public String e1(c cVar, j jVar) {
        if (!jVar.m()) {
            return cVar.t(cVar.w(this.g), cVar.w(this.h), n0.a.a.a.u0.m.o1.c.E(this));
        }
        StringBuilder q = a.q('(');
        q.append(cVar.w(this.g));
        q.append("..");
        q.append(cVar.w(this.h));
        q.append(')');
        return q.toString();
    }

    /* renamed from: f1 */
    public x b1(f fVar) {
        if (fVar != null) {
            d0 g = fVar.g(this.g);
            if (g != null) {
                k0 k0Var = (k0) g;
                d0 g2 = fVar.g(this.h);
                if (g2 != null) {
                    return new y(k0Var, (k0) g2);
                }
                throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.o
    public d0 g0(d0 d0Var) {
        i1 i1Var;
        if (d0Var != null) {
            i1 Z0 = d0Var.Z0();
            if (Z0 instanceof x) {
                i1Var = Z0;
            } else if (Z0 instanceof k0) {
                k0 k0Var = (k0) Z0;
                i1Var = e0.b(k0Var, k0Var.a1(true));
            } else {
                throw new n0.j();
            }
            return m0.k.a.a.r1(i1Var, Z0);
        }
        i.f("replacement");
        throw null;
    }
}
