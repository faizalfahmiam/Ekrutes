package n0.a.a.a.u0.d.a.e0;

import m0.k.a.a;
import n0.a.a.a.u0.d.a.t;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.e0;
import n0.a.a.a.u0.m.e1;
import n0.a.a.a.u0.m.i1;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.n1.f;
import n0.a.a.a.u0.m.x;
import n0.j;
import n0.z.b.l;
import n0.z.c.i;

public final class y {
    public static final b a;
    public static final b b;

    static {
        b bVar = t.j;
        i.b(bVar, "JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION");
        a = new b(bVar);
        b bVar2 = t.k;
        i.b(bVar2, "JvmAnnotationNames.ENHANCED_MUTABILITY_ANNOTATION");
        b = new b(bVar2);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:84:0x01bf */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0168 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0172  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0179  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final n0.a.a.a.u0.d.a.e0.u a(n0.a.a.a.u0.m.k0 r17, n0.z.b.l<? super java.lang.Integer, n0.a.a.a.u0.d.a.e0.d> r18, int r19, n0.a.a.a.u0.d.a.e0.w r20) {
        /*
        // Method dump skipped, instructions count: 482
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.a.e0.y.a(n0.a.a.a.u0.m.k0, n0.z.b.l, int, n0.a.a.a.u0.d.a.e0.w):n0.a.a.a.u0.d.a.e0.u");
    }

    public static final k b(i1 i1Var, l<? super Integer, d> lVar, int i) {
        i1 i1Var2;
        boolean z = false;
        if (a.A1(i1Var)) {
            return new k(i1Var, 1, false);
        }
        if (i1Var instanceof x) {
            x xVar = (x) i1Var;
            u a2 = a(xVar.g, lVar, i, w.FLEXIBLE_LOWER);
            u a3 = a(xVar.h, lVar, i, w.FLEXIBLE_UPPER);
            int i2 = a2.b;
            int i3 = a3.b;
            if (a2.c || a3.c) {
                z = true;
            }
            d0 C0 = a.C0(a2.d);
            if (C0 == null) {
                C0 = a.C0(a3.d);
            }
            if (z) {
                if (i1Var instanceof n0.a.a.a.u0.d.a.b0.o.i) {
                    i1Var2 = new n0.a.a.a.u0.d.a.b0.o.i(a2.d, a3.d);
                } else {
                    i1Var2 = e0.b(a2.d, a3.d);
                }
                i1Var = a.l3(i1Var2, C0);
            }
            return new k(i1Var, a2.b, z);
        } else if (i1Var instanceof k0) {
            return a((k0) i1Var, lVar, i, w.INFLEXIBLE);
        } else {
            throw new j();
        }
    }

    public static final boolean c(e1 e1Var, f fVar) {
        b bVar = t.j;
        i.b(bVar, "JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION");
        return e1Var.q(fVar, bVar);
    }

    public static final <T> c<T> d(T t) {
        return new c<>(t, null);
    }

    public static final boolean e(w wVar) {
        if (wVar != null) {
            return wVar != w.INFLEXIBLE;
        }
        i.f("$this$shouldEnhance");
        throw null;
    }
}
