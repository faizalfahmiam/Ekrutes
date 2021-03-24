package n0.a.a.a;

import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.w0;
import n0.z.b.a;
import n0.z.c.i;
import n0.z.c.j;

public final class h extends j implements a<w0> {
    public final /* synthetic */ b g;
    public final /* synthetic */ int h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(b bVar, int i) {
        super(0);
        this.g = bVar;
        this.h = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.z.b.a
    public w0 invoke() {
        w0 w0Var = this.g.j().get(this.h);
        i.b(w0Var, "descriptor.valueParameters[i]");
        return w0Var;
    }
}
