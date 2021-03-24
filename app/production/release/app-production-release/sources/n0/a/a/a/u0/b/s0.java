package n0.a.a.a.u0.b;

import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class s0 extends j implements l<k, Boolean> {
    public static final s0 g = new s0();

    public s0() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public Boolean i(k kVar) {
        k kVar2 = kVar;
        if (kVar2 != null) {
            return Boolean.valueOf(kVar2 instanceof a);
        }
        i.f("it");
        throw null;
    }
}
