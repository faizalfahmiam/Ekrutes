package n0.a.a.a.u0.d.a;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m0.k.a.a;
import n0.a.a.a.u0.d.b.r;
import n0.a.a.a.u0.j.v.c;
import n0.l;
import n0.v.f;
import n0.z.c.i;

public final class d {
    public static final v a;
    public static final Map<v, n0.a.a.a.u0.f.d> b;
    public static final Map<String, n0.a.a.a.u0.f.d> c;
    public static final List<n0.a.a.a.u0.f.d> d;
    public static final Map<n0.a.a.a.u0.f.d, List<n0.a.a.a.u0.f.d>> e;
    public static final d f = new d();

    static {
        c cVar = c.INT;
        String m = cVar.m();
        i.b(m, "JvmPrimitiveType.INT.desc");
        v j = a.j("java/util/List", "removeAt", m, "Ljava/lang/Object;");
        a = j;
        r rVar = r.a;
        String f2 = rVar.f("Number");
        String m2 = c.BYTE.m();
        i.b(m2, "JvmPrimitiveType.BYTE.desc");
        String f3 = rVar.f("Number");
        String m3 = c.SHORT.m();
        i.b(m3, "JvmPrimitiveType.SHORT.desc");
        String f4 = rVar.f("Number");
        String m4 = cVar.m();
        i.b(m4, "JvmPrimitiveType.INT.desc");
        String f5 = rVar.f("Number");
        String m5 = c.LONG.m();
        i.b(m5, "JvmPrimitiveType.LONG.desc");
        String f6 = rVar.f("Number");
        String m6 = c.FLOAT.m();
        i.b(m6, "JvmPrimitiveType.FLOAT.desc");
        String f7 = rVar.f("Number");
        String m7 = c.DOUBLE.m();
        i.b(m7, "JvmPrimitiveType.DOUBLE.desc");
        String f8 = rVar.f("CharSequence");
        String m8 = cVar.m();
        i.b(m8, "JvmPrimitiveType.INT.desc");
        String m9 = c.CHAR.m();
        i.b(m9, "JvmPrimitiveType.CHAR.desc");
        Map<v, n0.a.a.a.u0.f.d> E = f.E(new l(a.j(f2, "toByte", BuildConfig.FLAVOR, m2), n0.a.a.a.u0.f.d.n("byteValue")), new l(a.j(f3, "toShort", BuildConfig.FLAVOR, m3), n0.a.a.a.u0.f.d.n("shortValue")), new l(a.j(f4, "toInt", BuildConfig.FLAVOR, m4), n0.a.a.a.u0.f.d.n("intValue")), new l(a.j(f5, "toLong", BuildConfig.FLAVOR, m5), n0.a.a.a.u0.f.d.n("longValue")), new l(a.j(f6, "toFloat", BuildConfig.FLAVOR, m6), n0.a.a.a.u0.f.d.n("floatValue")), new l(a.j(f7, "toDouble", BuildConfig.FLAVOR, m7), n0.a.a.a.u0.f.d.n("doubleValue")), new l(j, n0.a.a.a.u0.f.d.n("remove")), new l(a.j(f8, "get", m8, m9), n0.a.a.a.u0.f.d.n("charAt")));
        b = E;
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.h2(E.size()));
        for (T t : E.entrySet()) {
            linkedHashMap.put(((v) t.getKey()).b, t.getValue());
        }
        c = linkedHashMap;
        Set<v> keySet = b.keySet();
        ArrayList arrayList = new ArrayList(a.A(keySet, 10));
        Iterator<T> it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a);
        }
        d = arrayList;
        Set<Map.Entry<v, n0.a.a.a.u0.f.d>> entrySet = b.entrySet();
        ArrayList<l> arrayList2 = new ArrayList(a.A(entrySet, 10));
        for (T t2 : entrySet) {
            arrayList2.add(new l(((v) t2.getKey()).a, t2.getValue()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (l lVar : arrayList2) {
            B b2 = lVar.g;
            Object obj = linkedHashMap2.get(b2);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap2.put(b2, obj);
            }
            ((List) obj).add(lVar.f);
        }
        e = linkedHashMap2;
    }
}
