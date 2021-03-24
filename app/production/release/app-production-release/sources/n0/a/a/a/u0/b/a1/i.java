package n0.a.a.a.u0.b.a1;

import java.util.Iterator;
import java.util.List;
import m0.k.a.a;
import n0.a.a.a.u0.f.b;

public final class i implements h {
    public final List<c> f;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends n0.a.a.a.u0.b.a1.c> */
    /* JADX WARN: Multi-variable type inference failed */
    public i(List<? extends c> list) {
        this.f = list;
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public boolean isEmpty() {
        return this.f.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return this.f.iterator();
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public c k(b bVar) {
        if (bVar != null) {
            return a.e0(this, bVar);
        }
        n0.z.c.i.f("fqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public boolean q(b bVar) {
        if (bVar != null) {
            return a.f1(this, bVar);
        }
        n0.z.c.i.f("fqName");
        throw null;
    }

    public String toString() {
        return this.f.toString();
    }
}
