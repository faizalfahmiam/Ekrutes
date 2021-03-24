package n0.a.a.a.u0.k.b;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.e.c;
import n0.a.a.a.u0.e.m;
import n0.a.a.a.u0.f.a;
import n0.z.b.l;
import n0.z.c.i;

public final class x implements g {
    public final Map<a, c> a;
    public final n0.a.a.a.u0.e.z.c b;
    public final n0.a.a.a.u0.e.z.a c;
    public final l<a, m0> d;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: n0.z.b.l<? super n0.a.a.a.u0.f.a, ? extends n0.a.a.a.u0.b.m0> */
    /* JADX WARN: Multi-variable type inference failed */
    public x(m mVar, n0.a.a.a.u0.e.z.c cVar, n0.a.a.a.u0.e.z.a aVar, l<? super a, ? extends m0> lVar) {
        this.b = cVar;
        this.c = aVar;
        this.d = lVar;
        List<c> list = mVar.l;
        i.b(list, "proto.class_List");
        int h2 = m0.k.a.a.h2(m0.k.a.a.A(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(h2 < 16 ? 16 : h2);
        for (T t : list) {
            T t2 = t;
            n0.a.a.a.u0.e.z.c cVar2 = this.b;
            i.b(t2, "klass");
            linkedHashMap.put(m0.k.a.a.y0(cVar2, t2.j), t);
        }
        this.a = linkedHashMap;
    }

    @Override // n0.a.a.a.u0.k.b.g
    public f a(a aVar) {
        if (aVar != null) {
            c cVar = this.a.get(aVar);
            if (cVar != null) {
                return new f(this.b, cVar, this.c, this.d.i(aVar));
            }
            return null;
        }
        i.f("classId");
        throw null;
    }
}
