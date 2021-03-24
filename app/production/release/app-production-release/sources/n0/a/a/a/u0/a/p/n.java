package n0.a.a.a.u0.a.p;

import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.d.a.b0.c;
import n0.a.a.a.u0.d.a.b0.h;
import n0.a.a.a.u0.d.a.b0.n.e;
import n0.a.a.a.u0.d.a.z.g;
import n0.z.b.a;
import n0.z.c.i;
import n0.z.c.j;

public final class n extends j implements a<e> {
    public final /* synthetic */ e g;
    public final /* synthetic */ n0.a.a.a.u0.b.e h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(e eVar, n0.a.a.a.u0.b.e eVar2) {
        super(0);
        this.g = eVar;
        this.h = eVar2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.z.b.a
    public e invoke() {
        e eVar = this.g;
        g gVar = g.a;
        i.b(gVar, "JavaResolverCache.EMPTY");
        n0.a.a.a.u0.b.e eVar2 = this.h;
        h hVar = eVar.m;
        c cVar = hVar.c;
        h hVar2 = new h(new c(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e, cVar.f, gVar, cVar.h, cVar.i, cVar.j, cVar.k, cVar.l, cVar.m, cVar.n, cVar.o, cVar.p, cVar.q, cVar.r, cVar.s, cVar.t, cVar.u), hVar.d, hVar.e);
        k c = eVar.c();
        i.b(c, "containingDeclaration");
        return new e(hVar2, c, eVar.z, eVar2);
    }
}
