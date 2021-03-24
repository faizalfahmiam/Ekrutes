package n0.a.a.a.u0.b;

import java.util.List;
import n0.c0.h;
import n0.v.f;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class u0 extends j implements l<k, h<? extends r0>> {
    public static final u0 g = new u0();

    public u0() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public h<? extends r0> i(k kVar) {
        k kVar2 = kVar;
        if (kVar2 != null) {
            List<r0> A = ((a) kVar2).A();
            i.b(A, "(it as CallableDescriptor).typeParameters");
            return f.d(A);
        }
        i.f("it");
        throw null;
    }
}
