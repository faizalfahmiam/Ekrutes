package n0.a.a.a.u0.a.p;

import n0.a.a.a.u0.a.p.g;
import n0.a.a.a.u0.b.w;
import n0.z.b.a;
import n0.z.c.j;

public final class h extends j implements a<w> {
    public final /* synthetic */ g.b g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(g.b bVar) {
        super(0);
        this.g = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.z.b.a
    public w invoke() {
        w wVar = this.g.g.m;
        if (wVar != null) {
            return wVar;
        }
        throw new AssertionError("JvmBuiltins has not been initialized properly");
    }
}
