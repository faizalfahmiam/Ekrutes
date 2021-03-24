package n0.a.a.a.u0.m;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import m0.k.a.a;
import n0.z.c.i;

public final class n0 {
    public static final i1 a(i1 i1Var) {
        if (i1Var != null) {
            i1 i1 = p.i1(i1Var);
            if (i1 == null) {
                i1 = b(i1Var);
            }
            return i1 != null ? i1 : i1Var.a1(false);
        }
        i.f("$this$makeDefinitelyNotNullOrNotNull");
        throw null;
    }

    public static final k0 b(d0 d0Var) {
        v0 W0 = d0Var.W0();
        if (!(W0 instanceof b0)) {
            W0 = null;
        }
        b0 b0Var = (b0) W0;
        if (b0Var != null) {
            LinkedHashSet<d0> linkedHashSet = b0Var.a;
            ArrayList arrayList = new ArrayList(a.A(linkedHashSet, 10));
            boolean z = false;
            for (T t : linkedHashSet) {
                if (f1.g(t)) {
                    z = true;
                    t = (T) a(t.Z0());
                }
                arrayList.add(t);
            }
            b0 b0Var2 = !z ? null : new b0(arrayList);
            if (b0Var2 != null) {
                return b0Var2.g();
            }
        }
        return null;
    }

    public static final k0 c(k0 k0Var, k0 k0Var2) {
        if (k0Var == null) {
            i.f("$this$withAbbreviation");
            throw null;
        } else if (k0Var2 != null) {
            return a.A1(k0Var) ? k0Var : new a(k0Var, k0Var2);
        } else {
            i.f("abbreviatedType");
            throw null;
        }
    }
}
