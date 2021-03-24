package n0.a.a.a.u0.k.b;

import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.q0;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.f.a;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class d0 extends j implements l<Integer, h> {
    public final /* synthetic */ c0 g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d0(c0 c0Var) {
        super(1);
        this.g = c0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public h i(Integer num) {
        int intValue = num.intValue();
        c0 c0Var = this.g;
        a y02 = m0.k.a.a.y0(c0Var.d.d, intValue);
        q0 q0Var = null;
        if (y02.c) {
            return null;
        }
        w wVar = c0Var.d.c.c;
        if (wVar != null) {
            h i0 = m0.k.a.a.i0(wVar, y02);
            if (i0 instanceof q0) {
                q0Var = i0;
            }
            return q0Var;
        }
        i.f("$this$findTypeAliasAcrossModuleDependencies");
        throw null;
    }
}
