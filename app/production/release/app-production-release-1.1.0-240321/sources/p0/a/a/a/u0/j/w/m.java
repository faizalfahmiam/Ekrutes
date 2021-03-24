package p0.a.a.a.u0.j.w;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.b.o0;
import p0.a.a.a.u0.c.a.b;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.m.b1;
import p0.a.a.a.u0.m.d1;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class m implements i {
    public final d1 b;
    public Map<k, k> c;
    public final g d;
    public final i e;

    public static final class a extends j implements p0.z.b.a<Collection<? extends k>> {
        public final /* synthetic */ m g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(m mVar) {
            super(0);
            this.g = mVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public Collection<? extends k> invoke() {
            m mVar = this.g;
            return mVar.g(o0.k.a.a.z0(mVar.e, null, null, 3, null));
        }
    }

    public m(i iVar, d1 d1Var) {
        if (iVar == null) {
            i.f("workerScope");
            throw null;
        } else if (d1Var != null) {
            this.e = iVar;
            b1 g = d1Var.g();
            i.b(g, "givenSubstitutor.substitution");
            this.b = o0.k.a.a.m3(g, false, 1).c();
            this.d = o0.k.a.a.Y1(new a(this));
        } else {
            i.f("givenSubstitutor");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.i
    public Collection<? extends l0> a(d dVar, b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return g(this.e.a(dVar, bVar));
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.k
    public h b(d dVar, b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            h b2 = this.e.b(dVar, bVar);
            if (b2 != null) {
                return (h) h(b2);
            }
            return null;
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.k
    public Collection<k> c(d dVar, l<? super d, Boolean> lVar) {
        if (dVar == null) {
            i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            return (Collection) this.d.getValue();
        } else {
            i.f("nameFilter");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.i
    public Collection<? extends f0> d(d dVar, b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return g(this.e.d(dVar, bVar));
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.i
    public Set<d> e() {
        return this.e.e();
    }

    @Override // p0.a.a.a.u0.j.w.i
    public Set<d> f() {
        return this.e.f();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.a.a.a.u0.j.w.m */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Collection<? extends D extends p0.a.a.a.u0.b.k> */
    /* JADX WARN: Multi-variable type inference failed */
    public final <D extends k> Collection<D> g(Collection<? extends D> collection) {
        if (this.b.h() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(c.m(collection.size()));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(h((k) it.next()));
        }
        return linkedHashSet;
    }

    public final <D extends k> D h(D d2) {
        if (this.b.h()) {
            return d2;
        }
        if (this.c == null) {
            this.c = new HashMap();
        }
        Map<k, k> map = this.c;
        if (map != null) {
            k kVar = map.get(d2);
            if (kVar == null) {
                if (d2 instanceof o0) {
                    kVar = ((o0) d2).e(this.b);
                    if (kVar != null) {
                        map.put(d2, kVar);
                    } else {
                        throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, " + "but " + d2 + " substitution fails");
                    }
                } else {
                    throw new IllegalStateException(("Unknown descriptor in scope: " + d2).toString());
                }
            }
            return (D) kVar;
        }
        i.e();
        throw null;
    }
}
