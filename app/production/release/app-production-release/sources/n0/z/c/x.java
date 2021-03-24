package n0.z.c;

import java.util.Set;
import n0.c;
import n0.z.b.b;
import n0.z.b.d;
import n0.z.b.e;
import n0.z.b.f;
import n0.z.b.g;
import n0.z.b.h;
import n0.z.b.i;
import n0.z.b.j;
import n0.z.b.k;
import n0.z.b.l;
import n0.z.b.m;
import n0.z.b.n;
import n0.z.b.o;
import n0.z.b.p;
import n0.z.b.q;
import n0.z.b.r;
import n0.z.b.s;
import n0.z.b.t;
import n0.z.b.u;
import n0.z.b.v;
import n0.z.b.w;
import n0.z.c.y.a;

public class x {
    public static Set a(Object obj) {
        if (!(obj instanceof a)) {
            try {
                return (Set) obj;
            } catch (ClassCastException e) {
                i.d(e, x.class.getName());
                throw e;
            }
        } else {
            c(obj, "kotlin.collections.MutableSet");
            throw null;
        }
    }

    public static boolean b(Object obj, int i) {
        if (obj instanceof c) {
            if ((obj instanceof g ? ((g) obj).b() : obj instanceof n0.z.b.a ? 0 : obj instanceof l ? 1 : obj instanceof p ? 2 : obj instanceof q ? 3 : obj instanceof r ? 4 : obj instanceof s ? 5 : obj instanceof t ? 6 : obj instanceof u ? 7 : obj instanceof v ? 8 : obj instanceof w ? 9 : obj instanceof b ? 10 : obj instanceof n0.z.b.c ? 11 : obj instanceof d ? 12 : obj instanceof e ? 13 : obj instanceof f ? 14 : obj instanceof g ? 15 : obj instanceof h ? 16 : obj instanceof i ? 17 : obj instanceof j ? 18 : obj instanceof k ? 19 : obj instanceof m ? 20 : obj instanceof n ? 21 : obj instanceof o ? 22 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static void c(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(m0.b.a.a.a.i(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        i.d(classCastException, x.class.getName());
        throw classCastException;
    }
}
