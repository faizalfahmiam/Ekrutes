package p0.a.a.a.u0.m;

import java.util.List;
import java.util.Map;
import p0.a.a.a.u0.b.q0;
import p0.a.a.a.u0.b.r0;
import p0.z.c.f;
import p0.z.c.i;

public final class t0 {
    public final t0 a;
    public final q0 b;
    public final List<y0> c;
    public final Map<r0, y0> d;

    public t0(t0 t0Var, q0 q0Var, List list, Map map, f fVar) {
        this.a = t0Var;
        this.b = q0Var;
        this.c = list;
        this.d = map;
    }

    public final boolean a(q0 q0Var) {
        if (q0Var != null) {
            if (!i.a(this.b, q0Var)) {
                t0 t0Var = this.a;
                return t0Var != null ? t0Var.a(q0Var) : false;
            }
        }
        i.f("descriptor");
        throw null;
    }
}
