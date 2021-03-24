package p0.a.a.a.u0.m;

import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.m.l1.f;
import p0.z.c.i;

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

    @Override // p0.a.a.a.u0.m.y0
    public y0 a(f fVar) {
        return this;
    }

    @Override // p0.a.a.a.u0.m.y0
    public d0 b() {
        return this.a;
    }

    @Override // p0.a.a.a.u0.m.y0
    public j1 c() {
        return j1.OUT_VARIANCE;
    }

    @Override // p0.a.a.a.u0.m.y0
    public boolean d() {
        return true;
    }
}
