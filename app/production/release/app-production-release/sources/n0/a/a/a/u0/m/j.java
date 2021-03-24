package n0.a.a.a.u0.m;

import java.util.Objects;
import n0.a.a.a.u0.m.h;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;

public final class j extends n0.z.c.j implements l<d0, t> {
    public final /* synthetic */ h.e g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(h.e eVar) {
        super(1);
        this.g = eVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(d0 d0Var) {
        if (d0Var != null) {
            Objects.requireNonNull(this.g.g);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
