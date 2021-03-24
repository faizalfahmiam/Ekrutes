package n0.a.a.a.u0.a;

import n0.a.a.a.u0.b.c1.b0;
import n0.z.b.a;

public class h implements a<Void> {
    public final /* synthetic */ b0 f;
    public final /* synthetic */ g g;

    public h(g gVar, b0 b0Var) {
        this.g = gVar;
        this.f = b0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.z.b.a
    public Void invoke() {
        g gVar = this.g;
        if (gVar.a == null) {
            gVar.a = this.f;
            return null;
        }
        StringBuilder s = m0.b.a.a.a.s("Built-ins module is already set: ");
        s.append(this.g.a);
        s.append(" (attempting to reset to ");
        s.append(this.f);
        s.append(")");
        throw new AssertionError(s.toString());
    }
}
