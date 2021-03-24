package n0.a.a.a.u0.m;

import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.m.l1.f;
import n0.q;
import n0.z.c.i;

public final class a extends r {
    public final k0 g;
    public final k0 h;

    public a(k0 k0Var, k0 k0Var2) {
        if (k0Var == null) {
            i.f("delegate");
            throw null;
        } else if (k0Var2 != null) {
            this.g = k0Var;
            this.h = k0Var2;
        } else {
            i.f("abbreviation");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.m.k0
    public k0 d1(boolean z) {
        return new a(this.g.a1(z), this.h.a1(z));
    }

    @Override // n0.a.a.a.u0.m.r
    public k0 f1() {
        return this.g;
    }

    @Override // n0.a.a.a.u0.m.r
    public r h1(k0 k0Var) {
        return new a(k0Var, this.h);
    }

    /* renamed from: i1 */
    public a a1(boolean z) {
        return new a(this.g.a1(z), this.h.a1(z));
    }

    /* renamed from: j1 */
    public a g1(f fVar) {
        if (fVar != null) {
            d0 g2 = fVar.g(this.g);
            if (g2 != null) {
                k0 k0Var = (k0) g2;
                d0 g3 = fVar.g(this.h);
                if (g3 != null) {
                    return new a(k0Var, (k0) g3);
                }
                throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }

    /* renamed from: k1 */
    public a e1(h hVar) {
        if (hVar != null) {
            return new a(this.g.e1(hVar), this.h);
        }
        i.f("newAnnotations");
        throw null;
    }
}
