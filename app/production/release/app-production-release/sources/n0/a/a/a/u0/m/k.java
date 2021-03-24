package n0.a.a.a.u0.m;

import java.util.Collection;
import n0.a.a.a.u0.m.h;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class k extends j implements l<v0, Collection<? extends d0>> {
    public final /* synthetic */ h.e g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(h.e eVar) {
        super(1);
        this.g = eVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public Collection<? extends d0> i(v0 v0Var) {
        v0 v0Var2 = v0Var;
        if (v0Var2 != null) {
            return h.g(this.g.g, v0Var2, false);
        }
        i.f("it");
        throw null;
    }
}
