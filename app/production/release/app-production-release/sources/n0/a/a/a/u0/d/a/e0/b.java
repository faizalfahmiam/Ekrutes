package n0.a.a.a.u0.d.a.e0;

import java.util.Iterator;
import m0.k.a.a;
import n0.a.a.a.u0.b.a1.c;
import n0.a.a.a.u0.b.a1.h;
import n0.v.k;
import n0.z.c.i;

public final class b implements h {
    public final n0.a.a.a.u0.f.b f;

    public b(n0.a.a.a.u0.f.b bVar) {
        this.f = bVar;
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return k.f;
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public c k(n0.a.a.a.u0.f.b bVar) {
        if (bVar == null) {
            i.f("fqName");
            throw null;
        } else if (i.a(bVar, this.f)) {
            return a.a;
        } else {
            return null;
        }
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public boolean q(n0.a.a.a.u0.f.b bVar) {
        if (bVar != null) {
            return a.f1(this, bVar);
        }
        i.f("fqName");
        throw null;
    }
}
