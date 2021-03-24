package c1.a.c;

import c1.a.c.j.d;
import c1.a.c.k.c;
import c1.a.c.o.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p0.z.c.i;

public final class a {
    public final b a = new b(this);
    public c b;
    public final HashSet<c1.a.c.l.a> c;

    public a() {
        new ConcurrentHashMap();
        this.b = new c1.a.c.k.a();
        this.c = new HashSet<>();
    }

    public final void a() {
        b bVar = this.a;
        if (bVar.c == null) {
            bVar.a();
        }
        c1.a.c.p.a aVar = this.a.c;
        if (aVar == null) {
            throw new IllegalStateException("No root scoped initialized".toString());
        } else if (aVar.f.b) {
            c1.a.c.o.a aVar2 = aVar.b;
            Collection<c1.a.c.j.c<?>> values = aVar2.a.values();
            ArrayList arrayList = new ArrayList();
            for (T t : values) {
                if (t instanceof d) {
                    arrayList.add(t);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((d) next).b.g.a) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((d) it2.next()).b(new c1.a.c.j.b(aVar2.b, aVar2.c, null));
            }
        }
    }

    public final void b(List<c1.a.c.l.a> list) {
        if (list != null) {
            synchronized (this) {
                this.c.addAll(list);
                this.a.c(list);
            }
            return;
        }
        i.f("modules");
        throw null;
    }
}
