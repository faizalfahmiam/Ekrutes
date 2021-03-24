package p0.a.a.a.u0.m;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p0.a.a.a.u0.b.a1.c;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.j.w.i;
import p0.z.c.f;
import p0.z.c.i;

public final class s0 {
    public static final a c = new a(null);
    public final u0 a;
    public final boolean b;

    public static final class a {
        public a(f fVar) {
        }
    }

    public s0(u0 u0Var, boolean z) {
        this.a = u0Var;
        this.b = z;
    }

    public final void a(h hVar, h hVar2) {
        HashSet hashSet = new HashSet();
        Iterator it = hVar.iterator();
        while (it.hasNext()) {
            hashSet.add(((c) it.next()).f());
        }
        Iterator it2 = hVar2.iterator();
        while (it2.hasNext()) {
            c cVar = (c) it2.next();
            if (hashSet.contains(cVar.f())) {
                this.a.a(cVar);
            }
        }
    }

    public final k0 b(k0 k0Var, h hVar) {
        if (o0.k.a.a.A1(k0Var)) {
            return k0Var;
        }
        boolean A1 = o0.k.a.a.A1(k0Var);
        h r = k0Var.r();
        if (!A1) {
            r = o0.k.a.a.C(hVar, r);
        }
        return o0.k.a.a.x2(k0Var, null, r, 1);
    }

    public final k0 c(t0 t0Var, h hVar, boolean z, int i, boolean z2) {
        y0 d = d(new a1(j1.INVARIANT, t0Var.b.J()), t0Var, null, i);
        d0 b2 = d.b();
        i.b(b2, "expandedProjection.type");
        k0 r = o0.k.a.a.r(b2);
        if (o0.k.a.a.A1(r)) {
            return r;
        }
        d.c();
        a(r.r(), hVar);
        k0 l = f1.l(b(r, hVar), z);
        i.b(l, "expandedType.combineAnno…fNeeded(it, isNullable) }");
        if (!z2) {
            return l;
        }
        v0 l2 = t0Var.b.l();
        i.b(l2, "descriptor.typeConstructor");
        return n0.c(l, e0.f(hVar, l2, t0Var.c, z, i.b.b));
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ca  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final p0.a.a.a.u0.m.y0 d(p0.a.a.a.u0.m.y0 r16, p0.a.a.a.u0.m.t0 r17, p0.a.a.a.u0.b.r0 r18, int r19) {
        /*
        // Method dump skipped, instructions count: 731
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.m.s0.d(p0.a.a.a.u0.m.y0, p0.a.a.a.u0.m.t0, p0.a.a.a.u0.b.r0, int):p0.a.a.a.u0.m.y0");
    }

    public final k0 e(k0 k0Var, t0 t0Var, int i) {
        v0 W0 = k0Var.W0();
        List<y0> V0 = k0Var.V0();
        ArrayList arrayList = new ArrayList(o0.k.a.a.A(V0, 10));
        int i2 = 0;
        for (T t : V0) {
            int i3 = i2 + 1;
            if (i2 >= 0) {
                T t2 = t;
                y0 d = d(t2, t0Var, W0.f().get(i2), i + 1);
                if (!d.d()) {
                    d = new a1(d.c(), f1.k(d.b(), t2.b().X0()));
                }
                arrayList.add(d);
                i2 = i3;
            } else {
                p0.v.f.T();
                throw null;
            }
        }
        return o0.k.a.a.x2(k0Var, arrayList, null, 2);
    }
}
