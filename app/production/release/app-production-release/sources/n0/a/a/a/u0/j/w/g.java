package n0.a.a.a.u0.j.w;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import m0.b.a.a.a;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.q0;
import n0.a.a.a.u0.c.a.b;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.j.w.d;
import n0.z.b.l;
import n0.z.c.i;

public final class g extends j {
    public final i b;

    public g(i iVar) {
        if (iVar != null) {
            this.b = iVar;
        } else {
            i.f("workerScope");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.j.w.j
    public h b(d dVar, b bVar) {
        q0 q0Var = null;
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            h b2 = this.b.b(dVar, bVar);
            if (b2 == null) {
                return null;
            }
            e eVar = (e) (!(b2 instanceof e) ? null : b2);
            if (eVar != null) {
                return eVar;
            }
            if (b2 instanceof q0) {
                q0Var = b2;
            }
            return q0Var;
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.j.w.j
    public Collection c(d dVar, l lVar) {
        d dVar2 = null;
        if (dVar == null) {
            i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            d.a aVar = d.u;
            int i = d.k & dVar.a;
            if (i != 0) {
                dVar2 = new d(i, dVar.b);
            }
            if (dVar2 == null) {
                return n0.v.l.f;
            }
            Collection<k> c = this.b.c(dVar2, lVar);
            ArrayList arrayList = new ArrayList();
            for (T t : c) {
                if (t instanceof n0.a.a.a.u0.b.i) {
                    arrayList.add(t);
                }
            }
            return arrayList;
        } else {
            i.f("nameFilter");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Set<n0.a.a.a.u0.f.d> e() {
        return this.b.e();
    }

    @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Set<n0.a.a.a.u0.f.d> f() {
        return this.b.f();
    }

    public String toString() {
        StringBuilder s = a.s("Classes from ");
        s.append(this.b);
        return s.toString();
    }
}
