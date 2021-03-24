package a1.a.d;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import n0.a.c;
import n0.z.c.i;

public final class a {
    public static final Map<c<?>, String> a = new ConcurrentHashMap();

    public static final String a(c<?> cVar) {
        if (cVar != null) {
            Map<c<?>, String> map = a;
            String str = map.get(cVar);
            if (str != null) {
                return str;
            }
            String name = m0.k.a.a.H0(cVar).getName();
            i.b(name, "name");
            map.put(cVar, name);
            return name;
        }
        i.f("$this$getFullName");
        throw null;
    }
}
