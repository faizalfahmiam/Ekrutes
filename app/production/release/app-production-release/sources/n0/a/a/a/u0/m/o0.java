package n0.a.a.a.u0.m;

import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.m.l1.f;
import n0.z.c.i;

public final class o0 extends z0 {
    public final d0 a;

    public o0(g gVar) {
        if (gVar != null) {
            k0 p = gVar.p();
            i.b(p, "kotlinBuiltIns.nullableAnyType");
            this.a = p;
            return;
        }
        i.f("kotlinBuiltIns");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.y0
    public y0 a(f fVar) {
        return this;
    }

    @Override // n0.a.a.a.u0.m.y0
    public d0 b() {
        return this.a;
    }

    @Override // n0.a.a.a.u0.m.y0
    public j1 c() {
        return j1.OUT_VARIANCE;
    }

    @Override // n0.a.a.a.u0.m.y0
    public boolean d() {
        return true;
    }
}
