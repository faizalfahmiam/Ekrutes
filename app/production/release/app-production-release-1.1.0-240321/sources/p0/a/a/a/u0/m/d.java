package p0.a.a.a.u0.m;

import p0.a.a.a.u0.m.n1.e;
import p0.a.a.a.u0.m.n1.f;
import p0.a.a.a.u0.m.n1.g;
import p0.a.a.a.u0.m.n1.i;
import p0.a.a.a.u0.m.n1.l;

public final class d {
    public static final boolean a(l lVar, g gVar, g gVar2) {
        if (lVar.c(gVar) == lVar.c(gVar2) && lVar.f(gVar) == lVar.f(gVar2)) {
            if ((lVar.w(gVar) == null) == (lVar.w(gVar2) == null) && lVar.b(lVar.d(gVar), lVar.d(gVar2))) {
                if (lVar.x(gVar, gVar2)) {
                    return true;
                }
                int c = lVar.c(gVar);
                for (int i = 0; i < c; i++) {
                    i m = lVar.m(gVar, i);
                    i m2 = lVar.m(gVar2, i);
                    if (lVar.u(m) != lVar.u(m2)) {
                        return false;
                    }
                    if (!(lVar.u(m) || (lVar.p(m) == lVar.p(m2) && c(lVar, lVar.y(m), lVar.y(m2))))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean b(l lVar, f fVar, f fVar2) {
        if (fVar == null) {
            p0.z.c.i.f("a");
            throw null;
        } else if (fVar2 != null) {
            return c(lVar, fVar, fVar2);
        } else {
            p0.z.c.i.f("b");
            throw null;
        }
    }

    public static final boolean c(l lVar, f fVar, f fVar2) {
        if (fVar == fVar2) {
            return true;
        }
        g a = lVar.a(fVar);
        g a2 = lVar.a(fVar2);
        if (a != null && a2 != null) {
            return a(lVar, a, a2);
        }
        e v = lVar.v(fVar);
        e v2 = lVar.v(fVar2);
        return v != null && v2 != null && a(lVar, lVar.B(v), lVar.B(v2)) && a(lVar, lVar.k(v), lVar.k(v2));
    }
}
