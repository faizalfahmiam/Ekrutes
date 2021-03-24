package a1.a.c.o;

import a1.a.c.j.c;
import a1.a.c.j.d;
import java.util.HashMap;
import n0.j;
import n0.z.c.i;

public final class a {
    public final HashMap<String, c<?>> a = new HashMap<>();
    public final a1.a.c.a b;
    public final a1.a.c.p.a c;

    public a(a1.a.c.a aVar, a1.a.c.p.a aVar2) {
        this.b = aVar;
        this.c = aVar2;
    }

    public final void a(a1.a.c.h.a<?> aVar, boolean z) {
        c<?> cVar;
        if (aVar != null) {
            boolean z2 = aVar.g.b || z;
            a1.a.c.a aVar2 = this.b;
            int ordinal = aVar.e.ordinal();
            if (ordinal == 0) {
                cVar = new d<>(aVar2, aVar);
            } else if (ordinal == 1) {
                cVar = new a1.a.c.j.a<>(aVar2, aVar);
            } else {
                throw new j();
            }
            b(n0.a.a.a.u0.m.o1.c.M(aVar.b, aVar.c), cVar, z2);
            for (T t : aVar.f) {
                if (z2) {
                    b(n0.a.a.a.u0.m.o1.c.M(t, aVar.c), cVar, z2);
                } else {
                    String M = n0.a.a.a.u0.m.o1.c.M(t, aVar.c);
                    if (!this.a.containsKey(M)) {
                        this.a.put(M, cVar);
                    }
                }
            }
            return;
        }
        i.f("definition");
        throw null;
    }

    public final void b(String str, c<?> cVar, boolean z) {
        if (!this.a.containsKey(str) || z) {
            this.a.put(str, cVar);
            return;
        }
        throw new IllegalStateException(("InstanceRegistry already contains index '" + str + '\'').toString());
    }
}
