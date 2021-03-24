package n0.a.a.a.u0.j.v;

import java.util.Objects;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.c.a.d;
import n0.a.a.a.u0.d.a.b0.g;
import n0.a.a.a.u0.d.a.b0.n.j;
import n0.a.a.a.u0.d.a.d0.a0;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.j.w.i;
import n0.v.f;

public final class a {
    public final g a;

    public a(g gVar, n0.a.a.a.u0.d.a.z.g gVar2) {
        this.a = gVar;
    }

    public final e a(n0.a.a.a.u0.d.a.d0.g gVar) {
        b f = gVar.f();
        e eVar = null;
        if (f != null && gVar.G() == a0.SOURCE) {
            return null;
        }
        n0.a.a.a.u0.d.a.d0.g m = gVar.m();
        if (m != null) {
            e a2 = a(m);
            i u02 = a2 != null ? a2.u0() : null;
            h b = u02 != null ? u02.b(gVar.d(), d.n) : null;
            if (b instanceof e) {
                eVar = b;
            }
            return eVar;
        } else if (f == null) {
            return null;
        } else {
            g gVar2 = this.a;
            b e = f.e();
            n0.z.c.i.b(e, "fqName.parent()");
            n0.a.a.a.u0.d.a.b0.n.i iVar = (n0.a.a.a.u0.d.a.b0.n.i) f.q(gVar2.a(e));
            if (iVar == null) {
                return null;
            }
            j jVar = iVar.m.b;
            Objects.requireNonNull(jVar);
            return jVar.t(gVar.d(), gVar);
        }
    }
}
