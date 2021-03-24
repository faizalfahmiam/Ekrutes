package n0.a.a.a.u0.d.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.f.b;
import n0.z.c.i;

public final class l {
    public static final HashMap<b, b> a = new HashMap<>();
    public static final l b = null;

    static {
        g.d dVar = g.k;
        b bVar = dVar.R;
        i.b(bVar, "FQ_NAMES.mutableList");
        b(bVar, a("java.util.ArrayList", "java.util.LinkedList"));
        b bVar2 = dVar.T;
        i.b(bVar2, "FQ_NAMES.mutableSet");
        b(bVar2, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b bVar3 = dVar.U;
        i.b(bVar3, "FQ_NAMES.mutableMap");
        b(bVar3, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        b(new b("java.util.function.Function"), a("java.util.function.UnaryOperator"));
        b(new b("java.util.function.BiFunction"), a("java.util.function.BinaryOperator"));
    }

    public static final List<b> a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(new b(str));
        }
        return arrayList;
    }

    public static final void b(b bVar, List<b> list) {
        HashMap<b, b> hashMap = a;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            hashMap.put(it.next(), bVar);
        }
    }
}
