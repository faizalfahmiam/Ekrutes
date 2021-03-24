package n0.a.a.a.u0.j.s;

import java.util.List;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.m.d0;
import n0.z.b.l;
import n0.z.c.i;

public final class b extends g<List<? extends g<?>>> {
    public final l<w, d0> b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: n0.z.b.l<? super n0.a.a.a.u0.b.w, ? extends n0.a.a.a.u0.m.d0> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(List<? extends g<?>> list, l<? super w, ? extends d0> lVar) {
        super(list);
        this.b = lVar;
    }

    @Override // n0.a.a.a.u0.j.s.g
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
