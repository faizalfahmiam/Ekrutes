package p0.a.a.a.u0.j.v;

import java.util.Objects;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.c.a.d;
import p0.a.a.a.u0.d.a.b0.g;
import p0.a.a.a.u0.d.a.b0.n.j;
import p0.a.a.a.u0.d.a.d0.a0;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.j.w.i;
import p0.v.f;

public final class a {
    public final g a;

    public a(g gVar, p0.a.a.a.u0.d.a.z.g gVar2) {
        this.a = gVar;
    }

    public final e a(p0.a.a.a.u0.d.a.d0.g gVar) {
        b f = gVar.f();
        e eVar = null;
        if (f != null && gVar.G() == a0.SOURCE) {
            return null;
        }
        p0.a.a.a.u0.d.a.d0.g m = gVar.m();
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
            p0.z.c.i.b(e, "fqName.parent()");
            p0.a.a.a.u0.d.a.b0.n.i iVar = (p0.a.a.a.u0.d.a.b0.n.i) f.q(gVar2.a(e));
            if (iVar == null) {
                return null;
            }
            j jVar = iVar.m.b;
            Objects.requireNonNull(jVar);
            return jVar.t(gVar.d(), gVar);
        }
    }
}
