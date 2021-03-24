package p0.a.a.a.u0.k.b.g0;

import java.util.Iterator;
import java.util.List;
import p0.a.a.a.u0.b.a1.c;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.l.g;
import p0.a.j;
import p0.z.c.i;
import p0.z.c.p;
import p0.z.c.u;

public class a implements h {
    public static final /* synthetic */ j[] g = {u.c(new p(u.a(a.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    public final g f;

    public a(p0.a.a.a.u0.l.j jVar, p0.z.b.a<? extends List<? extends c>> aVar) {
        if (jVar != null) {
            this.f = jVar.a(aVar);
        } else {
            i.f("storageManager");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.a1.h
    public boolean isEmpty() {
        return ((List) o0.k.a.a.b1(this.f, g[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return ((List) o0.k.a.a.b1(this.f, g[0])).iterator();
    }

    @Override // p0.a.a.a.u0.b.a1.h
    public c k(b bVar) {
        if (bVar != null) {
            return o0.k.a.a.e0(this, bVar);
        }
        i.f("fqName");
        throw null;
    }

    @Override // p0.a.a.a.u0.b.a1.h
    public boolean q(b bVar) {
        if (bVar != null) {
            return o0.k.a.a.f1(this, bVar);
        }
        i.f("fqName");
        throw null;
    }
}
