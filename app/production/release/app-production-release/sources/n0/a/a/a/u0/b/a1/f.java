package n0.a.a.a.u0.b.a1;

import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.k0;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class f extends j implements l<w, k0> {
    public final /* synthetic */ g g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(1);
        this.g = gVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public k0 i(w wVar) {
        w wVar2 = wVar;
        if (wVar2 != null) {
            k0 h = wVar2.t().h(j1.INVARIANT, this.g.w());
            i.b(h, "module.builtIns.getArray…ce.INVARIANT, stringType)");
            return h;
        }
        i.f("module");
        throw null;
    }
}
