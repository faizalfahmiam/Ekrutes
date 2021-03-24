package n0.a.a.a.u0.m;

import m0.k.a.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.i.c;
import n0.a.a.a.u0.i.j;
import n0.a.a.a.u0.m.l1.f;
import n0.q;
import n0.z.c.i;

public final class z extends x implements g1 {
    public final x i;
    public final d0 j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z(x xVar, d0 d0Var) {
        super(xVar.g, xVar.h);
        if (d0Var != null) {
            this.i = xVar;
            this.j = d0Var;
            return;
        }
        i.f("enhancement");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.g1
    public i1 J0() {
        return this.i;
    }

    @Override // n0.a.a.a.u0.m.i1
    public i1 a1(boolean z) {
        return a.l3(this.i.a1(z), this.j.Z0().a1(z));
    }

    @Override // n0.a.a.a.u0.m.g1
    public d0 b0() {
        return this.j;
    }

    @Override // n0.a.a.a.u0.m.i1
    public i1 c1(h hVar) {
        if (hVar != null) {
            return a.l3(this.i.c1(hVar), this.j);
        }
        i.f("newAnnotations");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.x
    public k0 d1() {
        return this.i.d1();
    }

    @Override // n0.a.a.a.u0.m.x
    public String e1(c cVar, j jVar) {
        if (jVar.k()) {
            return cVar.w(this.j);
        }
        return this.i.e1(cVar, jVar);
    }

    /* renamed from: f1 */
    public z b1(f fVar) {
        if (fVar != null) {
            d0 g = fVar.g(this.i);
            if (g != null) {
                return new z((x) g, fVar.g(this.j));
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }
}
