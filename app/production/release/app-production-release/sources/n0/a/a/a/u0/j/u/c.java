package n0.a.a.a.u0.j.u;

import java.util.Collection;
import n0.a.a.a.u0.b.b;
import n0.v.l;

public final class c<N> implements n0.a.a.a.u0.o.c<N> {
    public final /* synthetic */ boolean a;

    public c(boolean z) {
        this.a = z;
    }

    @Override // n0.a.a.a.u0.o.c
    public Iterable a(Object obj) {
        Collection<? extends b> g;
        b bVar = (b) obj;
        if (this.a) {
            bVar = bVar != null ? bVar.a() : null;
        }
        return (bVar == null || (g = bVar.g()) == null) ? l.f : g;
    }
}
