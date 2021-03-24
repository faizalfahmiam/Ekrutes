package p0.a.a.a.u0.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.f.a;
import p0.a.a.a.u0.f.b;
import p0.v.f;
import p0.z.c.i;

public final class c {
    public static final LinkedHashSet<a> a;
    public static final c b = null;

    static {
        Set<i> set = i.r;
        i.b(set, "PrimitiveType.NUMBER_TYPES");
        ArrayList arrayList = new ArrayList(o0.k.a.a.A(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(g.t(it.next()));
        }
        g.d dVar = g.k;
        List<b> J = f.J(f.J(f.J(arrayList, dVar.f.i()), dVar.h.i()), dVar.q.i());
        LinkedHashSet<a> linkedHashSet = new LinkedHashSet<>();
        for (b bVar : J) {
            linkedHashSet.add(a.l(bVar));
        }
        a = linkedHashSet;
    }

    public static final boolean a(e eVar) {
        a aVar = null;
        if (eVar != null) {
            if (p0.a.a.a.u0.j.g.p(eVar)) {
                LinkedHashSet<a> linkedHashSet = a;
                a g = p0.a.a.a.u0.j.u.b.g(eVar);
                if (g != null) {
                    aVar = g.g();
                }
                if (f.e(linkedHashSet, aVar)) {
                    return true;
                }
            }
            return false;
        }
        i.f("classDescriptor");
        throw null;
    }
}
