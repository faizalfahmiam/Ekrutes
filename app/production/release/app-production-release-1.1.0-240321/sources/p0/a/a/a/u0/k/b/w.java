package p0.a.a.a.u0.k.b;

import java.util.List;
import p0.a.a.a.u0.b.a1.c;
import p0.a.a.a.u0.h.p;
import p0.v.l;
import p0.z.b.a;
import p0.z.c.j;

public final class w extends j implements a<List<? extends c>> {
    public final /* synthetic */ v g;
    public final /* synthetic */ p h;
    public final /* synthetic */ b i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w(v vVar, p pVar, b bVar) {
        super(0);
        this.g = vVar;
        this.h = pVar;
        this.i = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public List<? extends c> invoke() {
        v vVar = this.g;
        y a = vVar.a(vVar.b.e);
        List<c> c = a != null ? this.g.b.c.f.c(a, this.h, this.i) : null;
        return c != null ? c : l.f;
    }
}
