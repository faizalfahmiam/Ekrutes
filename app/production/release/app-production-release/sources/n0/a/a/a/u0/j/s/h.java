package n0.a.a.a.u0.j.s;

import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.m.d0;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class h extends j implements l<w, d0> {
    public final /* synthetic */ d0 g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(d0 d0Var) {
        super(1);
        this.g = d0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public d0 i(w wVar) {
        if (wVar != null) {
            return this.g;
        }
        i.f("it");
        throw null;
    }
}
