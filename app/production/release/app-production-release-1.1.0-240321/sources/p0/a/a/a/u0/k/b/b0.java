package p0.a.a.a.u0.k.b;

import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.f.a;
import p0.z.b.l;
import p0.z.c.j;

public final class b0 extends j implements l<Integer, e> {
    public final /* synthetic */ c0 g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var) {
        super(1);
        this.g = c0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public e i(Integer num) {
        int intValue = num.intValue();
        c0 c0Var = this.g;
        a y02 = o0.k.a.a.y0(c0Var.d.d, intValue);
        if (y02.c) {
            return c0Var.d.c.b(y02);
        }
        return o0.k.a.a.h0(c0Var.d.c.c, y02);
    }
}
