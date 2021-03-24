package p0.a.a.a.u0.j.r.a;

import java.util.Collection;
import java.util.List;
import o0.k.a.a;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.j1;
import p0.a.a.a.u0.m.l1.f;
import p0.a.a.a.u0.m.l1.j;
import p0.a.a.a.u0.m.v0;
import p0.a.a.a.u0.m.y0;
import p0.v.l;
import p0.z.c.i;

public final class c implements b {
    public j a;
    public final y0 b;

    public c(y0 y0Var) {
        if (y0Var != null) {
            this.b = y0Var;
            y0Var.c();
            j1 j1Var = j1.INVARIANT;
            return;
        }
        i.f("projection");
        throw null;
    }

    @Override // p0.a.a.a.u0.m.v0
    public v0 a(f fVar) {
        y0 a2 = this.b.a(fVar);
        i.b(a2, "projection.refine(kotlinTypeRefiner)");
        return new c(a2);
    }

    @Override // p0.a.a.a.u0.m.v0
    public boolean b() {
        return false;
    }

    @Override // p0.a.a.a.u0.j.r.a.b
    public y0 c() {
        return this.b;
    }

    @Override // p0.a.a.a.u0.m.v0
    public /* bridge */ /* synthetic */ h d() {
        return null;
    }

    @Override // p0.a.a.a.u0.m.v0
    public Collection<d0> e() {
        d0 b2 = this.b.c() == j1.OUT_VARIANCE ? this.b.b() : t().p();
        i.b(b2, "if (projection.projectio… builtIns.nullableAnyType");
        return a.c2(b2);
    }

    @Override // p0.a.a.a.u0.m.v0
    public List<r0> f() {
        return l.f;
    }

    @Override // p0.a.a.a.u0.m.v0
    public g t() {
        g t = this.b.b().W0().t();
        i.b(t, "projection.type.constructor.builtIns");
        return t;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("CapturedTypeConstructor(");
        s.append(this.b);
        s.append(')');
        return s.toString();
    }
}
