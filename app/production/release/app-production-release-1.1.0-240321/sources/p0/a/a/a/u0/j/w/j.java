package p0.a.a.a.u0.j.w;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.b.x0;
import p0.a.a.a.u0.c.a.b;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.o.g;
import p0.v.l;
import p0.z.c.i;

public abstract class j implements i {
    @Override // p0.a.a.a.u0.j.w.i
    public Collection<? extends l0> a(d dVar, b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return l.f;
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
            return null;
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.k
    public Collection<k> c(d dVar, p0.z.b.l<? super d, Boolean> lVar) {
        if (dVar == null) {
            i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            return l.f;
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
            return l.f;
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.i
    public Set<d> e() {
        d dVar = d.q;
        int i = g.a;
        Collection<k> c = c(dVar, g.a.g);
        ArrayList<l0> arrayList = new ArrayList();
        for (T t : c) {
            if (t instanceof l0) {
                arrayList.add(t);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (l0 l0Var : arrayList) {
            linkedHashSet.add(l0Var.d());
        }
        return linkedHashSet;
    }

    @Override // p0.a.a.a.u0.j.w.i
    public Set<d> f() {
        d dVar = d.r;
        int i = g.a;
        Collection<k> c = c(dVar, g.a.g);
        ArrayList<x0> arrayList = new ArrayList();
        for (T t : c) {
            if (t instanceof x0) {
                arrayList.add(t);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (x0 x0Var : arrayList) {
            linkedHashSet.add(x0Var.d());
        }
        return linkedHashSet;
    }
}
