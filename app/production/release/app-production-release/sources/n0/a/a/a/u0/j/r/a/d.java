package n0.a.a.a.u0.j.r.a;

import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.y0;
import n0.z.b.a;
import n0.z.c.i;
import n0.z.c.j;

public final class d extends j implements a<d0> {
    public final /* synthetic */ y0 g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(y0 y0Var) {
        super(0);
        this.g = y0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.z.b.a
    public d0 invoke() {
        d0 b = this.g.b();
        i.b(b, "this@createCapturedIfNeeded.type");
        return b;
    }
}
