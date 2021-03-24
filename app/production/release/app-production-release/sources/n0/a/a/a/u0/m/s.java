package n0.a.a.a.u0.m;

import n0.a.a.a.u0.b.a1.h;
import n0.z.c.i;

public abstract class s extends r {
    public final k0 g;

    public s(k0 k0Var) {
        this.g = k0Var;
    }

    @Override // n0.a.a.a.u0.m.k0
    public k0 d1(boolean z) {
        if (z == X0()) {
            return this;
        }
        return this.g.a1(z).e1(r());
    }

    @Override // n0.a.a.a.u0.m.r
    public k0 f1() {
        return this.g;
    }

    /* renamed from: i1 */
    public s e1(h hVar) {
        if (hVar != null) {
            return hVar != r() ? new m(this, hVar) : this;
        }
        i.f("newAnnotations");
        throw null;
    }
}
