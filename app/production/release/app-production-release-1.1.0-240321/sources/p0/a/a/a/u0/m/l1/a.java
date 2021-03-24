package p0.a.a.a.u0.m.l1;

import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.d1;
import p0.a.a.a.u0.m.g;
import p0.a.a.a.u0.m.j1;
import p0.a.a.a.u0.m.n1.f;
import p0.q;
import p0.z.c.i;

public final class a extends g.a.AbstractC0198a {
    public final /* synthetic */ c a;
    public final /* synthetic */ d1 b;

    public a(c cVar, d1 d1Var) {
        this.a = cVar;
        this.b = d1Var;
    }

    @Override // p0.a.a.a.u0.m.g.a
    public p0.a.a.a.u0.m.n1.g a(g gVar, f fVar) {
        if (fVar != null) {
            c cVar = this.a;
            d1 d1Var = this.b;
            p0.a.a.a.u0.m.n1.g n = cVar.n(fVar);
            if (n != null) {
                d0 i = d1Var.i((d0) n, j1.INVARIANT);
                i.b(i, "substitutor.safeSubstitu…ANT\n                    )");
                p0.a.a.a.u0.m.n1.g a2 = cVar.a(i);
                if (a2 != null) {
                    return a2;
                }
                i.e();
                throw null;
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
        }
        i.f("type");
        throw null;
    }
}
