package n0.a.a.a;

import n0.a.a.a.g0;
import n0.k;
import n0.z.b.a;
import n0.z.c.j;

public final class f0 extends j implements a {
    public final /* synthetic */ g0.a g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f0(g0.a aVar) {
        super(0);
        this.g = aVar;
    }

    @Override // n0.z.b.a
    public Object invoke() {
        StringBuilder s = m0.b.a.a.a.s("Java type is not yet supported for type parameters: ");
        s.append(this.g.g.b);
        throw new k(m0.b.a.a.a.h("An operation is not implemented: ", s.toString()));
    }
}
