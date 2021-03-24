package n0.a.a.a.u0.d.a.b0.n;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.c.a.b;
import n0.a.a.a.u0.d.a.b0.h;
import n0.a.a.a.u0.d.a.d0.t;
import n0.a.a.a.u0.d.b.l;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.j.w.i;
import n0.a.a.a.u0.l.g;
import n0.a.j;
import n0.v.f;
import n0.v.n;
import n0.z.c.p;
import n0.z.c.u;

public final class c implements i {
    public static final /* synthetic */ j[] f = {u.c(new p(u.a(c.class), "kotlinScopes", "getKotlinScopes()Ljava/util/List;"))};
    public final j b;
    public final g c;
    public final h d;
    public final i e;

    public static final class a extends n0.z.c.j implements n0.z.b.a<List<? extends i>> {
        public final /* synthetic */ c g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(c cVar) {
            super(0);
            this.g = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public List<? extends i> invoke() {
            Collection<l> values = this.g.e.v0().values();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = values.iterator();
            while (it.hasNext()) {
                c cVar = this.g;
                i a = cVar.d.c.d.a(cVar.e, it.next());
                if (a != null) {
                    arrayList.add(a);
                }
            }
            return f.V(arrayList);
        }
    }

    public c(h hVar, t tVar, i iVar) {
        this.d = hVar;
        this.e = iVar;
        this.b = new j(hVar, tVar, iVar);
        this.c = hVar.c.a.a(new a(this));
    }

    @Override // n0.a.a.a.u0.j.w.i
    public Collection<l0> a(d dVar, b bVar) {
        if (dVar == null) {
            n0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            h(dVar, bVar);
            j jVar = this.b;
            List<i> g = g();
            Collection<? extends l0> a2 = jVar.a(dVar, bVar);
            Collection collection = a2;
            for (i iVar : g) {
                collection = n0.a.a.a.u0.m.o1.c.r(collection, iVar.a(dVar, bVar));
            }
            return collection != null ? collection : n.f;
        } else {
            n0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k
    public n0.a.a.a.u0.b.h b(d dVar, b bVar) {
        n0.a.a.a.u0.b.h hVar = null;
        if (dVar == null) {
            n0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            h(dVar, bVar);
            e u = this.b.b(dVar, bVar);
            if (u != null) {
                return u;
            }
            for (i iVar : g()) {
                n0.a.a.a.u0.b.h b2 = iVar.b(dVar, bVar);
                if (b2 != null) {
                    if (!(b2 instanceof n0.a.a.a.u0.b.i) || !((n0.a.a.a.u0.b.i) b2).j0()) {
                        return b2;
                    }
                    if (hVar == null) {
                        hVar = b2;
                    }
                }
            }
            return hVar;
        } else {
            n0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k
    public Collection<k> c(n0.a.a.a.u0.j.w.d dVar, n0.z.b.l<? super d, Boolean> lVar) {
        if (dVar == null) {
            n0.z.c.i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            j jVar = this.b;
            List<i> g = g();
            Collection<k> c2 = jVar.c(dVar, lVar);
            for (i iVar : g) {
                c2 = n0.a.a.a.u0.m.o1.c.r(c2, iVar.c(dVar, lVar));
            }
            return c2 != null ? c2 : n.f;
        } else {
            n0.z.c.i.f("nameFilter");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.i
    public Collection<f0> d(d dVar, b bVar) {
        if (dVar == null) {
            n0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            h(dVar, bVar);
            j jVar = this.b;
            List<i> g = g();
            Collection<? extends f0> d2 = jVar.d(dVar, bVar);
            Collection collection = d2;
            for (i iVar : g) {
                collection = n0.a.a.a.u0.m.o1.c.r(collection, iVar.d(dVar, bVar));
            }
            return collection != null ? collection : n.f;
        } else {
            n0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.i
    public Set<d> e() {
        List<i> g = g();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = g.iterator();
        while (it.hasNext()) {
            f.b(linkedHashSet, it.next().e());
        }
        linkedHashSet.addAll(this.b.e());
        return linkedHashSet;
    }

    @Override // n0.a.a.a.u0.j.w.i
    public Set<d> f() {
        List<i> g = g();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = g.iterator();
        while (it.hasNext()) {
            f.b(linkedHashSet, it.next().f());
        }
        linkedHashSet.addAll(this.b.f());
        return linkedHashSet;
    }

    public final List<i> g() {
        return (List) m0.k.a.a.b1(this.c, f[0]);
    }

    public void h(d dVar, b bVar) {
        m0.k.a.a.s2(this.d.c.n, bVar, this.e, dVar);
    }
}
