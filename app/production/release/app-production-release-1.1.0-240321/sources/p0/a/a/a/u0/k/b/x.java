package p0.a.a.a.u0.k.b;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.e.c;
import p0.a.a.a.u0.e.m;
import p0.a.a.a.u0.f.a;
import p0.z.b.l;
import p0.z.c.i;

public final class x implements g {
    public final Map<a, c> a;
    public final p0.a.a.a.u0.e.z.c b;
    public final p0.a.a.a.u0.e.z.a c;
    public final l<a, m0> d;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: p0.z.b.l<? super p0.a.a.a.u0.f.a, ? extends p0.a.a.a.u0.b.m0> */
    /* JADX WARN: Multi-variable type inference failed */
    public x(m mVar, p0.a.a.a.u0.e.z.c cVar, p0.a.a.a.u0.e.z.a aVar, l<? super a, ? extends m0> lVar) {
        this.b = cVar;
        this.c = aVar;
        this.d = lVar;
        List<c> list = mVar.l;
        i.b(list, "proto.class_List");
        int h2 = o0.k.a.a.h2(o0.k.a.a.A(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(h2 < 16 ? 16 : h2);
        for (T t : list) {
            T t2 = t;
            p0.a.a.a.u0.e.z.c cVar2 = this.b;
            i.b(t2, "klass");
            linkedHashMap.put(o0.k.a.a.y0(cVar2, t2.j), t);
        }
        this.a = linkedHashMap;
    }

    @Override // p0.a.a.a.u0.k.b.g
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
