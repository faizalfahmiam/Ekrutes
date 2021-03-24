package n0.a.a.a.u0.b.c1;

import n0.a.a.a.u0.f.b;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class a0 extends j implements l<b, u> {
    public final /* synthetic */ b0 g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var) {
        super(1);
        this.g = b0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public u i(b bVar) {
        b bVar2 = bVar;
        if (bVar2 != null) {
            b0 b0Var = this.g;
            return new u(b0Var, bVar2, b0Var.n);
        }
        i.f("fqName");
        throw null;
    }
}
