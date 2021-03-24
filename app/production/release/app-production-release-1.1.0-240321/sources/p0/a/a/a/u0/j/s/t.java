package p0.a.a.a.u0.j.s;

import java.util.Objects;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.a.i;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.k0;

public final class t extends q<Long> {
    public t(long j) {
        super(Long.valueOf(j));
    }

    @Override // p0.a.a.a.u0.j.s.g
    public d0 a(w wVar) {
        if (wVar != null) {
            g t = wVar.t();
            Objects.requireNonNull(t);
            k0 u = t.u(i.LONG);
            if (u != null) {
                p0.z.c.i.b(u, "module.builtIns.longType");
                return u;
            }
            g.a(58);
            throw null;
        }
        p0.z.c.i.f("module");
        throw null;
    }

    @Override // p0.a.a.a.u0.j.s.g
    public String toString() {
        return this.a.longValue() + ".toLong()";
    }
}
