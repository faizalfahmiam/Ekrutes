package p0.a.a.a.u0.d.a.e0;

import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.m.d0;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class s extends j implements l<b, d0> {
    public final /* synthetic */ w0 g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s(w0 w0Var) {
        super(1);
        this.g = w0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public d0 i(b bVar) {
        b bVar2 = bVar;
        if (bVar2 != null) {
            w0 w0Var = bVar2.j().get(this.g.s());
            i.b(w0Var, "it.valueParameters[p.index]");
            d0 b = w0Var.b();
            i.b(b, "it.valueParameters[p.index].type");
            return b;
        }
        i.f("it");
        throw null;
    }
}
