package n0.a.a.a.u0.j;

import java.util.Collection;
import n0.a.a.a.u0.b.a;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.u;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.j.l;
import n0.a.a.a.u0.m.l1.f;
import n0.z.b.p;
import n0.z.c.i;

public final class e {
    public static final e a = new e();

    public final boolean a(k kVar, k kVar2, boolean z) {
        if ((kVar instanceof n0.a.a.a.u0.b.e) && (kVar2 instanceof n0.a.a.a.u0.b.e)) {
            return i.a(((n0.a.a.a.u0.b.e) kVar).l(), ((n0.a.a.a.u0.b.e) kVar2).l());
        }
        if ((kVar instanceof r0) && (kVar2 instanceof r0)) {
            return b((r0) kVar, (r0) kVar2, z, d.g);
        }
        if (!(kVar instanceof a) || !(kVar2 instanceof a)) {
            boolean z2 = kVar instanceof y;
            b bVar = kVar;
            b bVar2 = kVar2;
            if (z2) {
                boolean z3 = kVar2 instanceof y;
                bVar = kVar;
                bVar2 = kVar2;
                if (z3) {
                    bVar = ((y) kVar).f();
                    bVar2 = ((y) kVar2).f();
                }
            }
            return i.a(bVar, bVar2);
        }
        a aVar = (a) kVar;
        a aVar2 = (a) kVar2;
        if (aVar == null) {
            i.f("a");
            throw null;
        } else if (aVar2 != null) {
            if (!i.a(aVar, aVar2)) {
                if (!(!i.a(aVar.d(), aVar2.d())) && ((!i.a(aVar.c(), aVar2.c()) || (z && !(!i.a(d(aVar), d(aVar2))) && (!(aVar instanceof u) || !(aVar2 instanceof u) || ((u) aVar).j0() == ((u) aVar2).j0()))) && !g.t(aVar) && !g.t(aVar2) && c(aVar, aVar2, a.g, z))) {
                    l lVar = new l(new c(z, aVar, aVar2), f.a.a);
                    i.b(lVar, "OverridingUtil.createWit…= a && y == b }\n        }");
                    l.d m = lVar.m(aVar, aVar2, null, true);
                    i.b(m, "overridingUtil.isOverrid… null, !ignoreReturnType)");
                    l.d.a c = m.c();
                    l.d.a aVar3 = l.d.a.OVERRIDABLE;
                    if (c == aVar3) {
                        l.d m2 = lVar.m(aVar2, aVar, null, true);
                        i.b(m2, "overridingUtil.isOverrid… null, !ignoreReturnType)");
                        if (m2.c() == aVar3) {
                            return true;
                        }
                    }
                }
                return false;
            }
            return true;
        } else {
            i.f("b");
            throw null;
        }
    }

    public final boolean b(r0 r0Var, r0 r0Var2, boolean z, p<? super k, ? super k, Boolean> pVar) {
        if (i.a(r0Var, r0Var2)) {
            return true;
        }
        return !i.a(r0Var.c(), r0Var2.c()) && c(r0Var, r0Var2, pVar, z) && r0Var.s() == r0Var2.s();
    }

    public final boolean c(k kVar, k kVar2, p<? super k, ? super k, Boolean> pVar, boolean z) {
        k c = kVar.c();
        k c2 = kVar2.c();
        return ((c instanceof n0.a.a.a.u0.b.b) || (c2 instanceof n0.a.a.a.u0.b.b)) ? pVar.h(c, c2).booleanValue() : a(c, c2, z);
    }

    public final m0 d(a aVar) {
        while (aVar instanceof n0.a.a.a.u0.b.b) {
            n0.a.a.a.u0.b.b bVar = (n0.a.a.a.u0.b.b) aVar;
            if (bVar.o() != b.a.FAKE_OVERRIDE) {
                break;
            }
            Collection<? extends n0.a.a.a.u0.b.b> g = bVar.g();
            i.b(g, "overriddenDescriptors");
            aVar = (n0.a.a.a.u0.b.b) n0.v.f.P(g);
            if (aVar == null) {
                return null;
            }
        }
        return aVar.v();
    }
}
