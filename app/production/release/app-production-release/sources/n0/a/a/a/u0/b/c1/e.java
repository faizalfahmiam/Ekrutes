package n0.a.a.a.u0.b.c1;

import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.l1.f;
import n0.z.b.l;
import n0.z.c.j;

public final class e extends j implements l<f, k0> {
    public final /* synthetic */ f g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(1);
        this.g = fVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public k0 i(f fVar) {
        h e = fVar.e(this.g);
        if (e != null) {
            return e.p();
        }
        return null;
    }
}
