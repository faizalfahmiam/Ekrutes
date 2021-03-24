package n0.a.a.a.u0.d.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.c;
import n0.a.a.a.u0.f.d;
import n0.v.f;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class g {
    public static final Map<b, d> a;
    public static final Map<d, List<d>> b;
    public static final Set<b> c;
    public static final Set<d> d;
    public static final g e = new g();

    public static final class a extends j implements l<n0.a.a.a.u0.b.b, Boolean> {
        public static final a g = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public Boolean i(n0.a.a.a.u0.b.b bVar) {
            n0.a.a.a.u0.b.b bVar2 = bVar;
            if (bVar2 != null) {
                return Boolean.valueOf(g.e.b(bVar2));
            }
            i.f("it");
            throw null;
        }
    }

    static {
        g.d dVar = n0.a.a.a.u0.a.g.k;
        c cVar = dVar.q;
        i.b(cVar, "BUILTIN_NAMES._enum");
        c cVar2 = dVar.q;
        i.b(cVar2, "BUILTIN_NAMES._enum");
        b bVar = dVar.I;
        i.b(bVar, "BUILTIN_NAMES.collection");
        b bVar2 = dVar.M;
        i.b(bVar2, "BUILTIN_NAMES.map");
        c cVar3 = dVar.e;
        i.b(cVar3, "BUILTIN_NAMES.charSequence");
        b bVar3 = dVar.M;
        i.b(bVar3, "BUILTIN_NAMES.map");
        b bVar4 = dVar.M;
        i.b(bVar4, "BUILTIN_NAMES.map");
        b bVar5 = dVar.M;
        i.b(bVar5, "BUILTIN_NAMES.map");
        Map<b, d> E = f.E(new n0.l(m0.k.a.a.f(cVar, "name"), d.n("name")), new n0.l(m0.k.a.a.f(cVar2, "ordinal"), d.n("ordinal")), new n0.l(m0.k.a.a.e(bVar, "size"), d.n("size")), new n0.l(m0.k.a.a.e(bVar2, "size"), d.n("size")), new n0.l(m0.k.a.a.f(cVar3, "length"), d.n("length")), new n0.l(m0.k.a.a.e(bVar3, "keys"), d.n("keySet")), new n0.l(m0.k.a.a.e(bVar4, "values"), d.n("values")), new n0.l(m0.k.a.a.e(bVar5, "entries"), d.n("entrySet")));
        a = E;
        Set<Map.Entry<b, d>> entrySet = E.entrySet();
        ArrayList<n0.l> arrayList = new ArrayList(m0.k.a.a.A(entrySet, 10));
        for (T t : entrySet) {
            arrayList.add(new n0.l(((b) t.getKey()).f(), t.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (n0.l lVar : arrayList) {
            B b2 = lVar.g;
            Object obj = linkedHashMap.get(b2);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(b2, obj);
            }
            ((List) obj).add(lVar.f);
        }
        b = linkedHashMap;
        Set<b> keySet = a.keySet();
        c = keySet;
        ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(keySet, 10));
        Iterator<T> it = keySet.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().f());
        }
        d = f.b0(arrayList2);
    }

    public final String a(n0.a.a.a.u0.b.b bVar) {
        d dVar;
        if (bVar != null) {
            n0.a.a.a.u0.a.g.B(bVar);
            n0.a.a.a.u0.b.b c2 = n0.a.a.a.u0.j.u.b.c(n0.a.a.a.u0.j.u.b.m(bVar), false, a.g, 1);
            if (c2 == null || (dVar = a.get(n0.a.a.a.u0.j.u.b.h(c2))) == null) {
                return null;
            }
            return dVar.j();
        }
        i.f("$this$getBuiltinSpecialPropertyGetterName");
        throw null;
    }

    public final boolean b(n0.a.a.a.u0.b.b bVar) {
        if (!d.contains(bVar.d())) {
            return false;
        }
        if (f.e(c, n0.a.a.a.u0.j.u.b.d(bVar)) && bVar.j().isEmpty()) {
            return true;
        }
        if (!n0.a.a.a.u0.a.g.B(bVar)) {
            return false;
        }
        Collection<? extends n0.a.a.a.u0.b.b> g = bVar.g();
        i.b(g, "overriddenDescriptors");
        if (g.isEmpty()) {
            return false;
        }
        for (T t : g) {
            g gVar = e;
            i.b(t, "it");
            if (gVar.b(t)) {
                return true;
            }
        }
        return false;
    }
}
