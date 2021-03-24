package m0.h.a.a.j.s.h;

import m0.h.a.a.j.q.g;
import m0.h.a.a.j.s.i.h;
import m0.h.a.a.j.t.b;

public final /* synthetic */ class i implements b.a {
    public final l a;
    public final g b;
    public final Iterable c;
    public final m0.h.a.a.j.i d;
    public final int e;

    public i(l lVar, g gVar, Iterable iterable, m0.h.a.a.j.i iVar, int i) {
        this.a = lVar;
        this.b = gVar;
        this.c = iterable;
        this.d = iVar;
        this.e = i;
    }

    @Override // m0.h.a.a.j.t.b.a
    public Object f() {
        l lVar = this.a;
        g gVar = this.b;
        Iterable<h> iterable = this.c;
        m0.h.a.a.j.i iVar = this.d;
        int i = this.e;
        if (gVar.c() == g.a.TRANSIENT_ERROR) {
            lVar.c.L(iterable);
            lVar.d.a(iVar, i + 1);
            return null;
        }
        lVar.c.m(iterable);
        if (gVar.c() == g.a.OK) {
            lVar.c.w(iVar, gVar.b() + lVar.g.a());
        }
        if (!lVar.c.K(iVar)) {
            return null;
        }
        lVar.d.a(iVar, 1);
        return null;
    }
}
