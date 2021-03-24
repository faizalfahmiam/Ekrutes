package p0.a.a.a.u0.m.p1;

import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.m.d0;
import p0.z.c.i;

public final class d {
    public final r0 a;
    public final d0 b;
    public final d0 c;

    public d(r0 r0Var, d0 d0Var, d0 d0Var2) {
        if (r0Var == null) {
            i.f("typeParameter");
            throw null;
        } else if (d0Var == null) {
            i.f("inProjection");
            throw null;
        } else if (d0Var2 != null) {
            this.a = r0Var;
            this.b = d0Var;
            this.c = d0Var2;
        } else {
            i.f("outProjection");
            throw null;
        }
    }
}
