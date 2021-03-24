package p0.a.a.a.u0.a.p;

import p0.a.a.a.u0.a.p.g;
import p0.z.b.a;
import p0.z.c.j;

public final class i extends j implements a<Boolean> {
    public final /* synthetic */ g.b g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(g.b bVar) {
        super(0);
        this.g = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public Boolean invoke() {
        g gVar = this.g.g;
        if (gVar.m != null) {
            return Boolean.valueOf(gVar.n);
        }
        throw new AssertionError("JvmBuiltins has not been initialized properly");
    }
}
