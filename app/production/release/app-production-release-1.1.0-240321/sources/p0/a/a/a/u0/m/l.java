package p0.a.a.a.u0.m;

import p0.a.a.a.u0.m.h;
import p0.t;
import p0.z.c.i;
import p0.z.c.j;

public final class l extends j implements p0.z.b.l<d0, t> {
    public final /* synthetic */ h.e g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(h.e eVar) {
        super(1);
        this.g = eVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(d0 d0Var) {
        d0 d0Var2 = d0Var;
        if (d0Var2 != null) {
            this.g.g.m(d0Var2);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
