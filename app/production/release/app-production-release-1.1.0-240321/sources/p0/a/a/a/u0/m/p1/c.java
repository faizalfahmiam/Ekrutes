package p0.a.a.a.u0.m.p1;

import p0.a.a.a.u0.j.r.a.b;
import p0.a.a.a.u0.m.a1;
import p0.a.a.a.u0.m.j1;
import p0.a.a.a.u0.m.v0;
import p0.a.a.a.u0.m.x0;
import p0.a.a.a.u0.m.y0;
import p0.z.c.i;

public final class c extends x0 {
    @Override // p0.a.a.a.u0.m.x0
    public y0 h(v0 v0Var) {
        if (v0Var != null) {
            if (!(v0Var instanceof b)) {
                v0Var = null;
            }
            b bVar = (b) v0Var;
            if (bVar != null) {
                return bVar.c().d() ? new a1(j1.OUT_VARIANCE, bVar.c().b()) : bVar.c();
            }
            return null;
        }
        i.f("key");
        throw null;
    }
}
