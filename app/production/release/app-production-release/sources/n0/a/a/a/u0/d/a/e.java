package n0.a.a.a.u0.d.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.d.b.r;
import n0.a.a.a.u0.f.d;
import n0.z.b.l;
import n0.z.c.f;
import n0.z.c.i;
import n0.z.c.j;

public final class e {
    public static final List<v> a;
    public static final List<String> b;
    public static final Map<v, b> c;
    public static final Map<String, b> d;
    public static final Set<d> e;
    public static final Set<String> f;
    public static final e g = new e();

    public enum a {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);

        /* access modifiers changed from: public */
        a(String str, boolean z) {
        }
    }

    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    public static final class b extends Enum<b> {
        public static final b g;
        public static final b h;
        public static final b i;
        public static final b j;
        public static final /* synthetic */ b[] k;
        public final Object f;

        public static final class a extends b {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public a(String str, int i) {
                super(str, i, null, null);
            }
        }

        static {
            b bVar = new b("NULL", 0, null);
            g = bVar;
            b bVar2 = new b("INDEX", 1, -1);
            h = bVar2;
            b bVar3 = new b("FALSE", 2, Boolean.FALSE);
            i = bVar3;
            a aVar = new a("MAP_GET_OR_DEFAULT", 3);
            j = aVar;
            k = new b[]{bVar, bVar2, bVar3, aVar};
        }

        public b(String str, int i2, Object obj) {
            this.f = obj;
        }

        public b(String str, int i2, Object obj, f fVar) {
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) k.clone();
        }
    }

    public static final class c extends j implements l<n0.a.a.a.u0.b.b, Boolean> {
        public static final c g = new c();

        public c() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public Boolean i(n0.a.a.a.u0.b.b bVar) {
            n0.a.a.a.u0.b.b bVar2 = bVar;
            if (bVar2 != null) {
                e eVar = e.g;
                return Boolean.valueOf(n0.v.f.e(e.f, m0.k.a.a.G(bVar2)));
            }
            i.f("it");
            throw null;
        }
    }

    static {
        Set<String> M = n0.v.f.M("containsAll", "removeAll", "retainAll");
        ArrayList<v> arrayList = new ArrayList(m0.k.a.a.A(M, 10));
        for (String str : M) {
            String m = n0.a.a.a.u0.j.v.c.BOOLEAN.m();
            i.b(m, "JvmPrimitiveType.BOOLEAN.desc");
            arrayList.add(m0.k.a.a.j("java/util/Collection", str, "Ljava/util/Collection;", m));
        }
        a = arrayList;
        ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(arrayList, 10));
        for (v vVar : arrayList) {
            arrayList2.add(vVar.b);
        }
        b = arrayList2;
        List<v> list = a;
        ArrayList arrayList3 = new ArrayList(m0.k.a.a.A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(it.next().a.j());
        }
        r rVar = r.a;
        String g2 = rVar.g("Collection");
        n0.a.a.a.u0.j.v.c cVar = n0.a.a.a.u0.j.v.c.BOOLEAN;
        String m2 = cVar.m();
        i.b(m2, "JvmPrimitiveType.BOOLEAN.desc");
        v j = m0.k.a.a.j(g2, "contains", "Ljava/lang/Object;", m2);
        b bVar = b.i;
        String g3 = rVar.g("Collection");
        String m3 = cVar.m();
        i.b(m3, "JvmPrimitiveType.BOOLEAN.desc");
        String g4 = rVar.g("Map");
        String m4 = cVar.m();
        i.b(m4, "JvmPrimitiveType.BOOLEAN.desc");
        String g5 = rVar.g("Map");
        String m5 = cVar.m();
        i.b(m5, "JvmPrimitiveType.BOOLEAN.desc");
        String g6 = rVar.g("Map");
        String m6 = cVar.m();
        i.b(m6, "JvmPrimitiveType.BOOLEAN.desc");
        v j2 = m0.k.a.a.j(rVar.g("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        b bVar2 = b.g;
        String g7 = rVar.g("List");
        n0.a.a.a.u0.j.v.c cVar2 = n0.a.a.a.u0.j.v.c.INT;
        String m7 = cVar2.m();
        i.b(m7, "JvmPrimitiveType.INT.desc");
        v j3 = m0.k.a.a.j(g7, "indexOf", "Ljava/lang/Object;", m7);
        b bVar3 = b.h;
        String g8 = rVar.g("List");
        String m8 = cVar2.m();
        i.b(m8, "JvmPrimitiveType.INT.desc");
        Map<v, b> E = n0.v.f.E(new n0.l(j, bVar), new n0.l(m0.k.a.a.j(g3, "remove", "Ljava/lang/Object;", m3), bVar), new n0.l(m0.k.a.a.j(g4, "containsKey", "Ljava/lang/Object;", m4), bVar), new n0.l(m0.k.a.a.j(g5, "containsValue", "Ljava/lang/Object;", m5), bVar), new n0.l(m0.k.a.a.j(g6, "remove", "Ljava/lang/Object;Ljava/lang/Object;", m6), bVar), new n0.l(m0.k.a.a.j(rVar.g("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), b.j), new n0.l(j2, bVar2), new n0.l(m0.k.a.a.j(rVar.g("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), bVar2), new n0.l(j3, bVar3), new n0.l(m0.k.a.a.j(g8, "lastIndexOf", "Ljava/lang/Object;", m8), bVar3));
        c = E;
        LinkedHashMap linkedHashMap = new LinkedHashMap(m0.k.a.a.h2(E.size()));
        for (T t : E.entrySet()) {
            linkedHashMap.put(((v) t.getKey()).b, t.getValue());
        }
        d = linkedHashMap;
        Set<v> K = n0.v.f.K(c.keySet(), a);
        ArrayList arrayList4 = new ArrayList(m0.k.a.a.A(K, 10));
        for (v vVar2 : K) {
            arrayList4.add(vVar2.a);
        }
        e = n0.v.f.b0(arrayList4);
        ArrayList arrayList5 = new ArrayList(m0.k.a.a.A(K, 10));
        for (v vVar3 : K) {
            arrayList5.add(vVar3.b);
        }
        f = n0.v.f.b0(arrayList5);
    }

    public static final s a(s sVar) {
        if (sVar != null) {
            d d2 = sVar.d();
            i.b(d2, "functionDescriptor.name");
            if (!e.contains(d2)) {
                return null;
            }
            return (s) n0.a.a.a.u0.j.u.b.c(sVar, false, c.g, 1);
        }
        i.f("functionDescriptor");
        throw null;
    }

    public final boolean b(d dVar) {
        return e.contains(dVar);
    }
}
