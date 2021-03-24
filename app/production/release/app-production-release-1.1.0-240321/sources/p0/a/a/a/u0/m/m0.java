package p0.a.a.a.u0.m;

import o0.k.a.a;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.m.l1.f;
import p0.q;
import p0.z.c.i;

public final class m0 extends r implements g1 {
    public final k0 g;
    public final d0 h;

    public m0(k0 k0Var, d0 d0Var) {
        if (d0Var != null) {
            this.g = k0Var;
            this.h = d0Var;
            return;
        }
        i.f("enhancement");
        throw null;
    }

    @Override // p0.a.a.a.u0.m.g1
    public i1 J0() {
        return this.g;
    }

    @Override // p0.a.a.a.u0.m.g1
    public d0 b0() {
        return this.h;
    }

    @Override // p0.a.a.a.u0.m.k0
    public k0 d1(boolean z) {
        return (k0) a.l3(this.g.a1(z), this.h.Z0().a1(z));
    }

    @Override // p0.a.a.a.u0.m.k0
    /* renamed from: e1 */
    public k0 c1(h hVar) {
        if (hVar != null) {
            return (k0) a.l3(this.g.c1(hVar), this.h);
        }
        i.f("newAnnotations");
        throw null;
    }

    @Override // p0.a.a.a.u0.m.r
    public k0 f1() {
        return this.g;
    }

    @Override // p0.a.a.a.u0.m.r
    public r h1(k0 k0Var) {
        return new m0(k0Var, this.h);
    }

    /* renamed from: i1 */
    public m0 g1(f fVar) {
        if (fVar != null) {
            d0 g2 = fVar.g(this.g);
            if (g2 != null) {
                return new m0((k0) g2, fVar.g(this.h));
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }
}
