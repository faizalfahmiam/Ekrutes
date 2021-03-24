package p0.a.a.a.u0.d.a.e0;

import java.util.Iterator;
import o0.k.a.a;
import p0.a.a.a.u0.b.a1.c;
import p0.a.a.a.u0.b.a1.h;
import p0.v.k;
import p0.z.c.i;

public final class b implements h {
    public final p0.a.a.a.u0.f.b f;

    public b(p0.a.a.a.u0.f.b bVar) {
        this.f = bVar;
    }

    @Override // p0.a.a.a.u0.b.a1.h
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return k.f;
    }

    @Override // p0.a.a.a.u0.b.a1.h
    public c k(p0.a.a.a.u0.f.b bVar) {
        if (bVar == null) {
            i.f("fqName");
            throw null;
        } else if (i.a(bVar, this.f)) {
            return a.a;
        } else {
            return null;
        }
    }

    @Override // p0.a.a.a.u0.b.a1.h
    public boolean q(p0.a.a.a.u0.f.b bVar) {
        if (bVar != null) {
            return a.f1(this, bVar);
        }
        i.f("fqName");
        throw null;
    }
}
