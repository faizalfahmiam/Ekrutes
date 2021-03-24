package p0.a.a.a.u0.j.s;

import java.util.List;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.m.d0;
import p0.z.b.l;
import p0.z.c.i;

public final class b extends g<List<? extends g<?>>> {
    public final l<w, d0> b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.z.b.l<? super p0.a.a.a.u0.b.w, ? extends p0.a.a.a.u0.m.d0> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(List<? extends g<?>> list, l<? super w, ? extends d0> lVar) {
        super(list);
        this.b = lVar;
    }

    @Override // p0.a.a.a.u0.j.s.g
    public d0 a(w wVar) {
        if (wVar != null) {
            d0 i = this.b.i(wVar);
            if (!g.A(i)) {
                h d = i.W0().d();
                if (d == null || g.s(d) == null) {
                }
            }
            return i;
        }
        i.f("module");
        throw null;
    }
}
