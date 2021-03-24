package p0.a.a.a.u0.b;

import java.util.List;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.j1;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.v0;
import p0.z.c.i;

public final class c implements r0 {
    public final r0 f;
    public final k g;
    public final int h;

    public c(r0 r0Var, k kVar, int i) {
        if (r0Var == null) {
            i.f("originalDescriptor");
            throw null;
        } else if (kVar != null) {
            this.f = r0Var;
            this.g = kVar;
            this.h = i;
        } else {
            i.f("declarationDescriptor");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.r0
    public j K() {
        return this.f.K();
    }

    @Override // p0.a.a.a.u0.b.r0
    public boolean V() {
        return true;
    }

    @Override // p0.a.a.a.u0.b.r0
    public boolean W() {
        return this.f.W();
    }

    @Override // p0.a.a.a.u0.b.h, p0.a.a.a.u0.b.k, p0.a.a.a.u0.b.r0
    public r0 a() {
        r0 a = this.f.a();
        i.b(a, "originalDescriptor.original");
        return a;
    }

    @Override // p0.a.a.a.u0.b.k, p0.a.a.a.u0.b.l
    public k c() {
        return this.g;
    }

    @Override // p0.a.a.a.u0.b.k
    public d d() {
        return this.f.d();
    }

    @Override // p0.a.a.a.u0.b.r0
    public List<d0> getUpperBounds() {
        return this.f.getUpperBounds();
    }

    @Override // p0.a.a.a.u0.b.k
    public <R, D> R i0(m<R, D> mVar, D d) {
        return (R) this.f.i0(mVar, d);
    }

    @Override // p0.a.a.a.u0.b.h, p0.a.a.a.u0.b.r0
    public v0 l() {
        return this.f.l();
    }

    @Override // p0.a.a.a.u0.b.r0
    public j1 l0() {
        return this.f.l0();
    }

    @Override // p0.a.a.a.u0.b.h
    public k0 p() {
        return this.f.p();
    }

    @Override // p0.a.a.a.u0.b.a1.a
    public h r() {
        return this.f.r();
    }

    @Override // p0.a.a.a.u0.b.r0
    public int s() {
        return this.f.s() + this.h;
    }

    public String toString() {
        return this.f + "[inner-copy]";
    }

    @Override // p0.a.a.a.u0.b.n
    public m0 v() {
        return this.f.v();
    }
}
