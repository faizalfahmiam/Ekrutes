package n0.a.a.a.u0.m.l1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import m0.k.a.a;
import n0.a.a.a.u0.j.l;
import n0.a.a.a.u0.j.r.a.c;
import n0.a.a.a.u0.j.s.r;
import n0.a.a.a.u0.m.b0;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.e0;
import n0.a.a.a.u0.m.f;
import n0.a.a.a.u0.m.i1;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.n1.b;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.m.x;
import n0.a.a.a.u0.m.y0;
import n0.j;
import n0.z.c.i;

public final class m implements l {
    public final l c;
    public final f d;

    public m(f fVar) {
        this.d = fVar;
        l lVar = new l(l.e, fVar);
        i.b(lVar, "OverridingUtil.createWit…efiner(kotlinTypeRefiner)");
        this.c = lVar;
    }

    @Override // n0.a.a.a.u0.m.l1.l
    public l a() {
        return this.c;
    }

    @Override // n0.a.a.a.u0.m.l1.d
    public boolean b(d0 d0Var, d0 d0Var2) {
        if (d0Var == null) {
            i.f("a");
            throw null;
        } else if (d0Var2 != null) {
            b bVar = new b(false, false, false, this.d, 6);
            i1 Z0 = d0Var.Z0();
            i1 Z02 = d0Var2.Z0();
            if (Z0 == null) {
                i.f("a");
                throw null;
            } else if (Z02 != null) {
                return f.c(bVar, Z0, Z02);
            } else {
                i.f("b");
                throw null;
            }
        } else {
            i.f("b");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.m.l1.l
    public f c() {
        return this.d;
    }

    @Override // n0.a.a.a.u0.m.l1.d
    public boolean d(d0 d0Var, d0 d0Var2) {
        if (d0Var == null) {
            i.f("subtype");
            throw null;
        } else if (d0Var2 != null) {
            b bVar = new b(true, false, false, this.d, 6);
            i1 Z0 = d0Var.Z0();
            i1 Z02 = d0Var2.Z0();
            if (Z0 == null) {
                i.f("subType");
                throw null;
            } else if (Z02 != null) {
                return f.f(bVar, Z0, Z02);
            } else {
                i.f("superType");
                throw null;
            }
        } else {
            i.f("supertype");
            throw null;
        }
    }

    public final k0 e(k0 k0Var) {
        d0 b;
        b0 b0Var = null;
        if (k0Var != null) {
            v0 W0 = k0Var.W0();
            boolean z = false;
            if (W0 instanceof c) {
                c cVar = (c) W0;
                y0 y0Var = cVar.b;
                if (y0Var.c() == j1.IN_VARIANCE) {
                    z = true;
                }
                if (!z) {
                    y0Var = null;
                }
                i1 Z0 = (y0Var == null || (b = y0Var.b()) == null) ? null : b.Z0();
                if (cVar.a == null) {
                    y0 y0Var2 = cVar.b;
                    Collection<d0> e = cVar.e();
                    ArrayList arrayList = new ArrayList(a.A(e, 10));
                    Iterator<T> it = e.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().Z0());
                    }
                    if (y0Var2 != null) {
                        cVar.a = new j(y0Var2, new i(arrayList), null, null, 8);
                    } else {
                        i.f("projection");
                        throw null;
                    }
                }
                b bVar = b.f;
                j jVar = cVar.a;
                if (jVar != null) {
                    return new h(bVar, jVar, Z0, k0Var.r(), k0Var.X0());
                }
                i.e();
                throw null;
            } else if (W0 instanceof r) {
                Objects.requireNonNull((r) W0);
                throw null;
            } else if (!(W0 instanceof b0) || !k0Var.X0()) {
                return k0Var;
            } else {
                b0 b0Var2 = (b0) W0;
                LinkedHashSet<d0> linkedHashSet = b0Var2.a;
                ArrayList arrayList2 = new ArrayList(a.A(linkedHashSet, 10));
                Iterator<T> it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(n0.a.a.a.u0.m.o1.c.X(it2.next()));
                    z = true;
                }
                if (z) {
                    b0Var = new b0(arrayList2);
                }
                if (b0Var != null) {
                    b0Var2 = b0Var;
                }
                return b0Var2.g();
            }
        } else {
            i.f("type");
            throw null;
        }
    }

    public i1 f(i1 i1Var) {
        i1 i1Var2;
        if (i1Var != null) {
            if (i1Var instanceof k0) {
                i1Var2 = e((k0) i1Var);
            } else if (i1Var instanceof x) {
                x xVar = (x) i1Var;
                k0 e = e(xVar.g);
                k0 e2 = e(xVar.h);
                if (e == xVar.g && e2 == xVar.h) {
                    i1Var2 = i1Var;
                } else {
                    i1Var2 = e0.b(e, e2);
                }
            } else {
                throw new j();
            }
            return a.r1(i1Var2, i1Var);
        }
        i.f("type");
        throw null;
    }
}
