package n0.a.a.a.u0.b;

import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class t0 extends j implements l<k, Boolean> {
    public static final t0 g = new t0();

    public t0() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public Boolean i(k kVar) {
        k kVar2 = kVar;
        if (kVar2 != null) {
            return Boolean.valueOf(!(kVar2 instanceof j));
        }
        i.f("it");
        throw null;
    }
}
