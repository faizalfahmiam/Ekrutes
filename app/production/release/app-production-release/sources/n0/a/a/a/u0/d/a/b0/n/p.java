package n0.a.a.a.u0.d.a.b0.n;

import java.util.Collection;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.o.c;
import n0.c0.q;
import n0.v.f;
import n0.z.c.i;

public final class p<N> implements c<N> {
    public static final p a = new p();

    @Override // n0.a.a.a.u0.o.c
    public Iterable a(Object obj) {
        e eVar = (e) obj;
        i.b(eVar, "it");
        v0 l = eVar.l();
        i.b(l, "it.typeConstructor");
        Collection<d0> e = l.e();
        i.b(e, "it.typeConstructor.supertypes");
        return q.a(q.h(f.d(e), o.g));
    }
}
