package n0.a.a.a.u0.j.w;

import java.util.Collection;
import java.util.Set;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.c.a.b;
import n0.a.a.a.u0.f.d;
import n0.z.b.l;
import n0.z.c.i;

public abstract class a implements i {
    /* JADX DEBUG: Type inference failed for r2v3. Raw type applied. Possible types: java.util.Collection<? extends n0.a.a.a.u0.b.l0>, java.util.Collection<n0.a.a.a.u0.b.l0> */
    @Override // n0.a.a.a.u0.j.w.i
    public Collection<l0> a(d dVar, b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return g().a(dVar, bVar);
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k
    public h b(d dVar, b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return g().b(dVar, bVar);
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k
    public Collection<k> c(d dVar, l<? super d, Boolean> lVar) {
        if (dVar == null) {
            i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            return g().c(dVar, lVar);
        } else {
            i.f("nameFilter");
            throw null;
        }
    }

    /* JADX DEBUG: Type inference failed for r2v3. Raw type applied. Possible types: java.util.Collection<? extends n0.a.a.a.u0.b.f0>, java.util.Collection<n0.a.a.a.u0.b.f0> */
    @Override // n0.a.a.a.u0.j.w.i
    public Collection<f0> d(d dVar, b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return g().d(dVar, bVar);
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.i
    public Set<d> e() {
        return g().e();
    }

    @Override // n0.a.a.a.u0.j.w.i
    public Set<d> f() {
        return g().f();
    }

    public abstract i g();
}
