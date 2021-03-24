package m0.h.a.a.j.s;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import m0.h.a.a.d;
import m0.h.a.a.j.s.h.b;
import m0.h.a.a.j.s.h.c;
import m0.h.a.a.j.s.h.f;
import w0.a.a;

public final class f implements Object<m0.h.a.a.j.s.h.f> {
    public final a<m0.h.a.a.j.u.a> a;

    public f(a<m0.h.a.a.j.u.a> aVar) {
        this.a = aVar;
    }

    public Object get() {
        m0.h.a.a.j.u.a aVar = this.a.get();
        HashMap hashMap = new HashMap();
        d dVar = d.DEFAULT;
        f.a.AbstractC0056a a2 = f.a.a();
        a2.b(30000);
        a2.c(86400000);
        hashMap.put(dVar, a2.a());
        d dVar2 = d.HIGHEST;
        f.a.AbstractC0056a a3 = f.a.a();
        a3.b(1000);
        a3.c(86400000);
        hashMap.put(dVar2, a3.a());
        d dVar3 = d.VERY_LOW;
        f.a.AbstractC0056a a4 = f.a.a();
        a4.b(86400000);
        a4.c(86400000);
        Set<f.b> unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(f.b.NETWORK_UNMETERED, f.b.DEVICE_IDLE)));
        c.b bVar = (c.b) a4;
        Objects.requireNonNull(unmodifiableSet, "Null flags");
        bVar.c = unmodifiableSet;
        hashMap.put(dVar3, bVar.a());
        Objects.requireNonNull(aVar, "missing required property: clock");
        int size = hashMap.keySet().size();
        d.values();
        if (size >= 3) {
            new HashMap();
            return new b(aVar, hashMap);
        }
        throw new IllegalStateException("Not all priorities have been configured");
    }
}
