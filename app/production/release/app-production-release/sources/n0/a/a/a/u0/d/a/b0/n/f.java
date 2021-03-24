package n0.a.a.a.u0.d.a.b0.n;

import n0.a.a.a.u0.d.a.d0.p;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class f extends j implements l<p, Boolean> {
    public static final f g = new f();

    public f() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public Boolean i(p pVar) {
        p pVar2 = pVar;
        if (pVar2 != null) {
            return Boolean.valueOf(!pVar2.R());
        }
        i.f("it");
        throw null;
    }
}
