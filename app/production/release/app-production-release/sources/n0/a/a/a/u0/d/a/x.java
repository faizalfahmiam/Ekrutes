package n0.a.a.a.u0.d.a;

import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.l0;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class x extends j implements l<b, Boolean> {
    public static final x g = new x();

    public x() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public Boolean i(b bVar) {
        b bVar2 = bVar;
        if (bVar2 != null) {
            d dVar = d.f;
            l0 l0Var = (l0) bVar2;
            boolean z = true;
            if (!g.B(l0Var) || n0.a.a.a.u0.j.u.b.c(l0Var, false, new c(l0Var), 1) == null) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        i.f("it");
        throw null;
    }
}
