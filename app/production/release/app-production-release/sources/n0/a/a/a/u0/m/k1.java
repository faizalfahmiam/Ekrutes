package n0.a.a.a.u0.m;

import java.util.List;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.j.w.i;
import n0.q;

public abstract class k1 extends d0 {
    public k1() {
        super(null);
    }

    @Override // n0.a.a.a.u0.m.d0
    public List<y0> V0() {
        return a1().V0();
    }

    @Override // n0.a.a.a.u0.m.d0
    public v0 W0() {
        return a1().W0();
    }

    @Override // n0.a.a.a.u0.m.d0
    public boolean X0() {
        return a1().X0();
    }

    @Override // n0.a.a.a.u0.m.d0
    public final i1 Z0() {
        d0 a12 = a1();
        while (a12 instanceof k1) {
            a12 = ((k1) a12).a1();
        }
        if (a12 != null) {
            return (i1) a12;
        }
        throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
    }

    public abstract d0 a1();

    public boolean b1() {
        return true;
    }

    @Override // n0.a.a.a.u0.b.a1.a
    public h r() {
        return a1().r();
    }

    public String toString() {
        return b1() ? a1().toString() : "<Not computed yet>";
    }

    @Override // n0.a.a.a.u0.m.d0
    public i y() {
        return a1().y();
    }
}
