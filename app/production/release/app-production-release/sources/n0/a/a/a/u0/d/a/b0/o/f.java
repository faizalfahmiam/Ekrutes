package n0.a.a.a.u0.d.a.b0.o;

import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.w;
import n0.z.b.a;
import n0.z.c.i;
import n0.z.c.j;

public final class f extends j implements a<k0> {
    public final /* synthetic */ r0 g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(r0 r0Var) {
        super(0);
        this.g = r0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.z.b.a
    public k0 invoke() {
        StringBuilder s = m0.b.a.a.a.s("Can't compute erased upper bound of type parameter `");
        s.append(this.g);
        s.append('`');
        k0 d = w.d(s.toString());
        i.b(d, "ErrorUtils.createErrorTy… type parameter `$this`\")");
        return d;
    }
}
