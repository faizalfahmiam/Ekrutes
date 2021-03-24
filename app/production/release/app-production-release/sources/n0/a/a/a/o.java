package n0.a.a.a;

import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.i.c;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class o extends j implements l<f0, String> {
    public static final o g = new o();

    public o() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public String i(f0 f0Var) {
        f0 f0Var2 = f0Var;
        if (f0Var2 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(c.b.q(f0Var2));
            sb.append(" | ");
            p0 p0Var = p0.b;
            sb.append(p0.c(f0Var2).a());
            return sb.toString();
        }
        i.f("descriptor");
        throw null;
    }
}
