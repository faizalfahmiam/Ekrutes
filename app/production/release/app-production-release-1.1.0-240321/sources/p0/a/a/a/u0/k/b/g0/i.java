package p0.a.a.a.u0.k.b.g0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import o0.k.a.a;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.v.f;
import p0.v.n;
import p0.z.b.l;

public class i extends h {
    public final b m;
    public final y n;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public i(p0.a.a.a.u0.b.y r15, p0.a.a.a.u0.e.l r16, p0.a.a.a.u0.e.z.c r17, p0.a.a.a.u0.e.z.a r18, p0.a.a.a.u0.k.b.g0.f r19, p0.a.a.a.u0.k.b.j r20, p0.z.b.a<? extends java.util.Collection<p0.a.a.a.u0.f.d>> r21) {
        /*
        // Method dump skipped, instructions count: 103
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.k.b.g0.i.<init>(p0.a.a.a.u0.b.y, p0.a.a.a.u0.e.l, p0.a.a.a.u0.e.z.c, p0.a.a.a.u0.e.z.a, p0.a.a.a.u0.k.b.g0.f, p0.a.a.a.u0.k.b.j, p0.z.b.a):void");
    }

    @Override // p0.a.a.a.u0.j.w.k, p0.a.a.a.u0.j.w.j, p0.a.a.a.u0.k.b.g0.h
    public h b(d dVar, p0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            p0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            a.s2(this.k.c.i, bVar, this.n, dVar);
            return super.b(dVar, bVar);
        } else {
            p0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.k, p0.a.a.a.u0.j.w.j
    public Collection c(p0.a.a.a.u0.j.w.d dVar, l lVar) {
        if (dVar == null) {
            p0.z.c.i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            Collection<k> h = h(dVar, lVar, p0.a.a.a.u0.c.a.d.j);
            Iterable<p0.a.a.a.u0.b.b1.b> iterable = this.k.c.k;
            ArrayList arrayList = new ArrayList();
            for (p0.a.a.a.u0.b.b1.b bVar : iterable) {
                f.b(arrayList, bVar.a(this.m));
            }
            return f.I(h, arrayList);
        } else {
            p0.z.c.i.f("nameFilter");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.k.b.g0.h
    public void g(Collection<k> collection, l<? super d, Boolean> lVar) {
    }

    @Override // p0.a.a.a.u0.k.b.g0.h
    public p0.a.a.a.u0.f.a k(d dVar) {
        if (dVar != null) {
            return new p0.a.a.a.u0.f.a(this.m, dVar);
        }
        p0.z.c.i.f("name");
        throw null;
    }

    @Override // p0.a.a.a.u0.k.b.g0.h
    public Set<d> m() {
        return n.f;
    }

    @Override // p0.a.a.a.u0.k.b.g0.h
    public Set<d> n() {
        return n.f;
    }

    @Override // p0.a.a.a.u0.k.b.g0.h
    public boolean o(d dVar) {
        boolean z;
        if (!l().contains(dVar)) {
            Iterable<p0.a.a.a.u0.b.b1.b> iterable = this.k.c.k;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator<p0.a.a.a.u0.b.b1.b> it = iterable.iterator();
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
