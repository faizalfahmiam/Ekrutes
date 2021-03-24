package p0.a.a.a.u0.a.p;

import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.b.b1.c;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.x;
import p0.a.a.a.u0.c.a.c;
import p0.a.a.a.u0.d.b.k;
import p0.a.a.a.u0.k.b.a;
import p0.a.a.a.u0.k.b.d;
import p0.a.a.a.u0.k.b.i;
import p0.a.a.a.u0.k.b.m;
import p0.a.a.a.u0.k.b.p;
import p0.a.a.a.u0.k.b.q;
import p0.a.a.a.u0.k.b.t;
import p0.a.a.a.u0.m.l1.l;
import p0.v.f;
import p0.z.c.i;

public final class j extends a {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(p0.a.a.a.u0.l.j jVar, k kVar, w wVar, x xVar, p0.a.a.a.u0.b.b1.a aVar, c cVar, p0.a.a.a.u0.k.b.k kVar2, l lVar) {
        super(jVar, kVar, wVar);
        if (aVar == null) {
            i.f("additionalClassPartsProvider");
            throw null;
        } else if (cVar != null) {
            m mVar = new m(this);
            p0.a.a.a.u0.k.b.f0.a aVar2 = p0.a.a.a.u0.k.b.f0.a.m;
            d dVar = new d(wVar, xVar, aVar2);
            t.a aVar3 = t.a.a;
            p pVar = p.a;
            i.b(pVar, "ErrorReporter.DO_NOTHING");
            c.a aVar4 = c.a.a;
            q.a aVar5 = q.a.a;
            List B = f.B(new p0.a.a.a.u0.a.o.a(jVar, wVar), new e(jVar, wVar, null, 4));
            Objects.requireNonNull(p0.a.a.a.u0.k.b.i.a);
            this.a = new p0.a.a.a.u0.k.b.j(jVar, wVar, kVar2, mVar, dVar, this, aVar3, pVar, aVar4, aVar5, B, xVar, i.a.a, aVar, cVar, aVar2.a, lVar);
        } else {
            p0.z.c.i.f("platformDependentDeclarationFilter");
            throw null;
        }
    }
}
