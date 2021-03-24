package p0.a.a.a.u0.j.w;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.m.o1.c;
import p0.v.f;
import p0.v.n;
import p0.z.b.l;
import p0.z.c.i;

public final class b implements i {
    public final String b;
    public final List<i> c;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends p0.a.a.a.u0.j.w.i> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(String str, List<? extends i> list) {
        if (str != null) {
            this.b = str;
            this.c = list;
            return;
        }
        i.f("debugName");
        throw null;
    }

    @Override // p0.a.a.a.u0.j.w.i
    public Collection<l0> a(d dVar, p0.a.a.a.u0.c.a.b bVar) {
        n nVar = n.f;
        Collection<l0> collection = null;
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            List<i> list = this.c;
            if (list.isEmpty()) {
                return nVar;
            }
            for (i iVar : list) {
                collection = c.r(collection, iVar.a(dVar, bVar));
            }
            return collection != null ? collection : nVar;
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.k
    public h b(d dVar, p0.a.a.a.u0.c.a.b bVar) {
        h hVar = null;
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            for (i iVar : this.c) {
                h b2 = iVar.b(dVar, bVar);
                if (b2 != null) {
                    if (!(b2 instanceof p0.a.a.a.u0.b.i) || !((p0.a.a.a.u0.b.i) b2).j0()) {
                        return b2;
                    }
                    if (hVar == null) {
                        hVar = b2;
                    }
                }
            }
            return hVar;
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.k
    public Collection<k> c(d dVar, l<? super d, Boolean> lVar) {
        n nVar = n.f;
        Collection<k> collection = null;
        if (dVar == null) {
            i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            List<i> list = this.c;
            if (list.isEmpty()) {
                return nVar;
            }
            for (i iVar : list) {
                collection = c.r(collection, iVar.c(dVar, lVar));
            }
            return collection != null ? collection : nVar;
        } else {
            i.f("nameFilter");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.i
    public Collection<f0> d(d dVar, p0.a.a.a.u0.c.a.b bVar) {
        n nVar = n.f;
        Collection<f0> collection = null;
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            List<i> list = this.c;
            if (list.isEmpty()) {
                return nVar;
            }
            for (i iVar : list) {
                collection = c.r(collection, iVar.d(dVar, bVar));
            }
            return collection != null ? collection : nVar;
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.i
    public Set<d> e() {
        List<i> list = this.c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            f.b(linkedHashSet, it.next().e());
        }
        return linkedHashSet;
    }

    @Override // p0.a.a.a.u0.j.w.i
    public Set<d> f() {
        List<i> list = this.c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            f.b(linkedHashSet, it.next().f());
        }
        return linkedHashSet;
    }

    public String toString() {
        return this.b;
    }
}
