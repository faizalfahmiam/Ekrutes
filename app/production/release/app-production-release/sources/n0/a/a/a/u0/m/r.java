package n0.a.a.a.u0.m;

import java.util.List;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.m.l1.f;
import n0.q;
import n0.z.c.i;

public abstract class r extends k0 {
    @Override // n0.a.a.a.u0.m.d0
    public List<y0> V0() {
        return f1().V0();
    }

    @Override // n0.a.a.a.u0.m.d0
    public v0 W0() {
        return f1().W0();
    }

    @Override // n0.a.a.a.u0.m.d0
    public boolean X0() {
        return f1().X0();
    }

    public abstract k0 f1();

    /* renamed from: g1 */
    public k0 b1(f fVar) {
        if (fVar != null) {
            d0 g = fVar.g(f1());
            if (g != null) {
                return h1((k0) g);
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }

    public abstract r h1(k0 k0Var);

    @Override // n0.a.a.a.u0.b.a1.a
    public h r() {
        return f1().r();
    }

    @Override // n0.a.a.a.u0.m.d0
    public n0.a.a.a.u0.j.w.i y() {
        return f1().y();
    }
}
