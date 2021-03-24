package n0.a.a.a.u0.k.b.g0;

import java.util.Iterator;
import java.util.List;
import n0.a.a.a.u0.b.a1.c;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.l.g;
import n0.a.j;
import n0.z.c.i;
import n0.z.c.p;
import n0.z.c.u;

public class a implements h {
    public static final /* synthetic */ j[] g = {u.c(new p(u.a(a.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    public final g f;

    public a(n0.a.a.a.u0.l.j jVar, n0.z.b.a<? extends List<? extends c>> aVar) {
        if (jVar != null) {
            this.f = jVar.a(aVar);
        } else {
            i.f("storageManager");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public boolean isEmpty() {
        return ((List) m0.k.a.a.b1(this.f, g[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return ((List) m0.k.a.a.b1(this.f, g[0])).iterator();
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public c k(b bVar) {
        if (bVar != null) {
            return m0.k.a.a.e0(this, bVar);
        }
        i.f("fqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public boolean q(b bVar) {
        if (bVar != null) {
            return m0.k.a.a.f1(this, bVar);
        }
        i.f("fqName");
        throw null;
    }
}
