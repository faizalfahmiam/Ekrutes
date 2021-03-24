package n0.a.a.a.u0.m;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.j.g;
import n0.a.a.a.u0.l.j;
import n0.a.a.a.u0.o.l;

public abstract class b extends h implements v0 {
    public int b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(j jVar) {
        super(jVar);
        if (jVar != null) {
            this.b = 0;
            return;
        }
        n(0);
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void n(int r9) {
        /*
        // Method dump skipped, instructions count: 106
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.m.b.n(int):void");
    }

    public static boolean p(h hVar) {
        if (hVar != null) {
            return !w.j(hVar) && !g.t(hVar);
        }
        n(2);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0) || obj.hashCode() != hashCode()) {
            return false;
        }
        v0 v0Var = (v0) obj;
        if (v0Var.f().size() != f().size()) {
            return false;
        }
        e o = d();
        h d = v0Var.d();
        if (!p(o) || ((d != null && !p(d)) || !(d instanceof e))) {
            return false;
        }
        e eVar = (e) d;
        if (o.d().equals(eVar.d())) {
            k c = o.c();
            k c2 = eVar.c();
            while (c != null && c2 != null) {
                if (c instanceof w) {
                    return c2 instanceof w;
                }
                if (!(c2 instanceof w)) {
                    if (c instanceof y) {
                        return (c2 instanceof y) && ((y) c).f().equals(((y) c2).f());
                    }
                    if (!(c2 instanceof y) && c.d().equals(c2.d())) {
                        c = c.c();
                        c2 = c2.c();
                    }
                }
            }
            return true;
        }
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        e o = d();
        int hashCode = p(o) ? g.g(o).hashCode() : System.identityHashCode(this);
        this.b = hashCode;
        return hashCode;
    }

    @Override // n0.a.a.a.u0.m.h
    public d0 i() {
        if (n0.a.a.a.u0.a.g.K(d())) {
            return null;
        }
        return t().f();
    }

    @Override // n0.a.a.a.u0.m.h
    public Collection<d0> j(boolean z) {
        k c = d().c();
        if (!(c instanceof e)) {
            List emptyList = Collections.emptyList();
            if (emptyList != null) {
                return emptyList;
            }
            n(3);
            throw null;
        }
        l lVar = new l();
        e eVar = (e) c;
        lVar.add(eVar.p());
        e A0 = eVar.A0();
        if (z && A0 != null) {
            lVar.add(A0.p());
        }
        return lVar;
    }

    /* renamed from: o */
    public abstract e d();

    @Override // n0.a.a.a.u0.m.v0
    public n0.a.a.a.u0.a.g t() {
        n0.a.a.a.u0.a.g f = n0.a.a.a.u0.j.u.b.f(d());
        if (f != null) {
            return f;
        }
        n(1);
        throw null;
    }
}
