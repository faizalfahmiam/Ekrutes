package n0.a.a.a.u0.k.b.g0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import m0.k.a.a;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;
import n0.v.f;
import n0.v.n;
import n0.z.b.l;

public class i extends h {
    public final b m;
    public final y n;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public i(n0.a.a.a.u0.b.y r15, n0.a.a.a.u0.e.l r16, n0.a.a.a.u0.e.z.c r17, n0.a.a.a.u0.e.z.a r18, n0.a.a.a.u0.k.b.g0.f r19, n0.a.a.a.u0.k.b.j r20, n0.z.b.a<? extends java.util.Collection<n0.a.a.a.u0.f.d>> r21) {
        /*
        // Method dump skipped, instructions count: 103
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.k.b.g0.i.<init>(n0.a.a.a.u0.b.y, n0.a.a.a.u0.e.l, n0.a.a.a.u0.e.z.c, n0.a.a.a.u0.e.z.a, n0.a.a.a.u0.k.b.g0.f, n0.a.a.a.u0.k.b.j, n0.z.b.a):void");
    }

    @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.k.b.g0.h, n0.a.a.a.u0.j.w.j
    public h b(d dVar, n0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            n0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            a.s2(this.k.c.i, bVar, this.n, dVar);
            return super.b(dVar, bVar);
        } else {
            n0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.j.w.j
    public Collection c(n0.a.a.a.u0.j.w.d dVar, l lVar) {
        if (dVar == null) {
            n0.z.c.i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            Collection<k> h = h(dVar, lVar, n0.a.a.a.u0.c.a.d.j);
            Iterable<n0.a.a.a.u0.b.b1.b> iterable = this.k.c.k;
            ArrayList arrayList = new ArrayList();
            for (n0.a.a.a.u0.b.b1.b bVar : iterable) {
                f.b(arrayList, bVar.a(this.m));
            }
            return f.I(h, arrayList);
        } else {
            n0.z.c.i.f("nameFilter");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.k.b.g0.h
    public void g(Collection<k> collection, l<? super d, Boolean> lVar) {
    }

    @Override // n0.a.a.a.u0.k.b.g0.h
    public n0.a.a.a.u0.f.a k(d dVar) {
        if (dVar != null) {
            return new n0.a.a.a.u0.f.a(this.m, dVar);
        }
        n0.z.c.i.f("name");
        throw null;
    }

    @Override // n0.a.a.a.u0.k.b.g0.h
    public Set<d> m() {
        return n.f;
    }

    @Override // n0.a.a.a.u0.k.b.g0.h
    public Set<d> n() {
        return n.f;
    }

    @Override // n0.a.a.a.u0.k.b.g0.h
    public boolean o(d dVar) {
        boolean z;
        if (!l().contains(dVar)) {
            Iterable<n0.a.a.a.u0.b.b1.b> iterable = this.k.c.k;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator<n0.a.a.a.u0.b.b1.b> it = iterable.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().b(this.m, dVar)) {
                            z = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            z = false;
            if (z) {
                return true;
            }
            return false;
        }
        return true;
    }
}
