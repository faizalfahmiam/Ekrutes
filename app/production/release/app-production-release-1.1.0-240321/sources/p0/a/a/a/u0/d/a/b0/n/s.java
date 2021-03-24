package p0.a.a.a.u0.d.a.b0.n;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import o0.k.a.a;
import p0.a.a.a.u0.b.c1.c;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.d.a.b0.f;
import p0.a.a.a.u0.d.a.b0.h;
import p0.a.a.a.u0.d.a.b0.o.g;
import p0.a.a.a.u0.d.a.d0.j;
import p0.a.a.a.u0.d.a.d0.w;
import p0.a.a.a.u0.d.a.z.l;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.e0;
import p0.a.a.a.u0.m.j1;
import p0.a.a.a.u0.m.k0;
import p0.z.c.i;

public final class s extends c {
    public final f p;
    public final h q;
    public final w r;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s(h hVar, w wVar, int i, k kVar) {
        super(hVar.c.a, kVar, wVar.d(), j1.INVARIANT, false, i, m0.a, hVar.c.m);
        if (kVar != null) {
            this.q = hVar;
            this.r = wVar;
            this.p = new f(hVar, wVar);
            return;
        }
        i.f("containingDeclaration");
        throw null;
    }

    @Override // p0.a.a.a.u0.b.c1.g
    public List<d0> J0() {
        Collection<j> upperBounds = this.r.getUpperBounds();
        if (upperBounds.isEmpty()) {
            k0 f = this.q.c.o.t().f();
            i.b(f, "c.module.builtIns.anyType");
            k0 p2 = this.q.c.o.t().p();
            i.b(p2, "c.module.builtIns.nullableAnyType");
            return a.c2(e0.b(f, p2));
        }
        ArrayList arrayList = new ArrayList(a.A(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(this.q.b.d(it.next(), g.c(l.COMMON, false, this, 1)));
        }
        return arrayList;
    }

    @Override // p0.a.a.a.u0.b.a1.a, p0.a.a.a.u0.b.a1.b
    public p0.a.a.a.u0.b.a1.h r() {
        return this.p;
    }

    @Override // p0.a.a.a.u0.b.c1.g
    public void v0(d0 d0Var) {
        if (d0Var == null) {
            i.f("type");
            throw null;
        }
    }
}
