package n0.a.a.a.u0.m;

import java.util.List;
import n0.a.a.a.u0.b.a1.a;
import n0.a.a.a.u0.m.l1.o;
import n0.a.a.a.u0.m.n1.f;
import n0.z.c.i;

public abstract class d0 implements a, f {
    public int f;

    public d0() {
    }

    public d0(n0.z.c.f fVar) {
    }

    public abstract List<y0> V0();

    public abstract v0 W0();

    public abstract boolean X0();

    public abstract d0 Y0(n0.a.a.a.u0.m.l1.f fVar);

    public abstract i1 Z0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (X0() == d0Var.X0()) {
            i1 Z0 = Z0();
            i1 Z02 = d0Var.Z0();
            if (Z0 == null) {
                i.f("a");
                throw null;
            } else if (Z02 == null) {
                i.f("b");
                throw null;
            } else if (d.b(o.a, Z0, Z02)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = this.f;
        if (i2 != 0) {
            return i2;
        }
        if (m0.k.a.a.A1(this)) {
            i = super.hashCode();
        } else {
            int hashCode = V0().hashCode();
            i = (X0() ? 1 : 0) + ((hashCode + (W0().hashCode() * 31)) * 31);
        }
        this.f = i;
        return i;
    }

    public abstract n0.a.a.a.u0.j.w.i y();
}
