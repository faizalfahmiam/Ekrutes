package p0.a.a.a.u0.j.w;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import o0.b.a.a.a;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.q0;
import p0.a.a.a.u0.c.a.b;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.j.w.d;
import p0.z.b.l;
import p0.z.c.i;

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

    @Override // p0.a.a.a.u0.j.w.k, p0.a.a.a.u0.j.w.j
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

    @Override // p0.a.a.a.u0.j.w.k, p0.a.a.a.u0.j.w.j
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
                return p0.v.l.f;
            }
            Collection<k> c = this.b.c(dVar2, lVar);
            ArrayList arrayList = new ArrayList();
            for (T t : c) {
                if (t instanceof p0.a.a.a.u0.b.i) {
                    arrayList.add(t);
                }
            }
            return arrayList;
        } else {
            i.f("nameFilter");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.j, p0.a.a.a.u0.j.w.i
    public Set<p0.a.a.a.u0.f.d> e() {
        return this.b.e();
    }

    @Override // p0.a.a.a.u0.j.w.j, p0.a.a.a.u0.j.w.i
    public Set<p0.a.a.a.u0.f.d> f() {
        return this.b.f();
    }

    public String toString() {
        StringBuilder s = a.s("Classes from ");
        s.append(this.b);
        return s.toString();
    }
}
