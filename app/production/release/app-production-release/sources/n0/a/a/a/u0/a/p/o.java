package n0.a.a.a.u0.a.p;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.o.c;
import n0.z.c.i;

public final class o<N> implements c<N> {
    public final /* synthetic */ k a;

    public o(k kVar) {
        this.a = kVar;
    }

    @Override // n0.a.a.a.u0.o.c
    public Iterable a(Object obj) {
        e eVar = (e) obj;
        i.b(eVar, "it");
        v0 l = eVar.l();
        i.b(l, "it.typeConstructor");
        Collection<d0> e = l.e();
        i.b(e, "it.typeConstructor.supertypes");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = e.iterator();
        while (it.hasNext()) {
            h d = it.next().W0().d();
            n0.a.a.a.u0.d.a.b0.n.e eVar2 = null;
            h a2 = d != null ? d.a() : null;
            if (!(a2 instanceof e)) {
                a2 = null;
            }
            e eVar3 = (e) a2;
            if (eVar3 != null) {
                eVar2 = this.a.f(eVar3);
            }
            if (eVar2 != null) {
                arrayList.add(eVar2);
            }
        }
        return arrayList;
    }
}
