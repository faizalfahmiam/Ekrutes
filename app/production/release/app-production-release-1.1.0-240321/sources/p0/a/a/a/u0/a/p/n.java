package p0.a.a.a.u0.a.p;

import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.d.a.b0.c;
import p0.a.a.a.u0.d.a.b0.h;
import p0.a.a.a.u0.d.a.b0.n.e;
import p0.a.a.a.u0.d.a.z.g;
import p0.z.b.a;
import p0.z.c.i;
import p0.z.c.j;

public final class n extends j implements a<e> {
    public final /* synthetic */ e g;
    public final /* synthetic */ p0.a.a.a.u0.b.e h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(e eVar, p0.a.a.a.u0.b.e eVar2) {
        super(0);
        this.g = eVar;
        this.h = eVar2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public e invoke() {
        e eVar = this.g;
        g gVar = g.a;
        i.b(gVar, "JavaResolverCache.EMPTY");
        p0.a.a.a.u0.b.e eVar2 = this.h;
        h hVar = eVar.m;
        c cVar = hVar.c;
        h hVar2 = new h(new c(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e, cVar.f, gVar, cVar.h, cVar.i, cVar.j, cVar.k, cVar.l, cVar.m, cVar.n, cVar.o, cVar.p, cVar.q, cVar.r, cVar.s, cVar.t, cVar.u), hVar.d, hVar.e);
        k c = eVar.c();
        i.b(c, "containingDeclaration");
        return new e(hVar2, c, eVar.z, eVar2);
    }
}
