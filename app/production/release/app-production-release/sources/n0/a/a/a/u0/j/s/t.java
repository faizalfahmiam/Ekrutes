package n0.a.a.a.u0.j.s;

import java.util.Objects;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.a.i;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.k0;

public final class t extends q<Long> {
    public t(long j) {
        super(Long.valueOf(j));
    }

    @Override // n0.a.a.a.u0.j.s.g
    public d0 a(w wVar) {
        if (wVar != null) {
            g t = wVar.t();
            Objects.requireNonNull(t);
            k0 u = t.u(i.LONG);
            if (u != null) {
                n0.z.c.i.b(u, "module.builtIns.longType");
                return u;
            }
            g.a(58);
            throw null;
        }
        n0.z.c.i.f("module");
        throw null;
    }

    @Override // n0.a.a.a.u0.j.s.g
    public String toString() {
        return this.a.longValue() + ".toLong()";
    }
}
