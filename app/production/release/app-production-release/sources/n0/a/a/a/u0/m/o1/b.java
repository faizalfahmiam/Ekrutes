package n0.a.a.a.u0.m.o1;

import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.q0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.m.i1;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class b extends j implements l<i1, Boolean> {
    public static final b g = new b();

    public b() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public Boolean i(i1 i1Var) {
        i1 i1Var2 = i1Var;
        if (i1Var2 != null) {
            h d = i1Var2.W0().d();
            boolean z = false;
            if (d != null && ((d instanceof q0) || (d instanceof r0))) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        i.f("it");
        throw null;
    }
}
