package n0.a.a.a.u0.a.p;

import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.c1.j0;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.b.v;
import n0.a.a.a.u0.b.y0;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.j.w.e;
import n0.a.a.a.u0.l.j;
import n0.v.l;
import n0.z.c.i;

public final class a extends e {
    public static final d e;
    public static final a f = null;

    static {
        d n = d.n("clone");
        i.b(n, "Name.identifier(\"clone\")");
        e = n;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(j jVar, n0.a.a.a.u0.b.e eVar) {
        super(jVar, eVar);
        if (jVar != null) {
        } else {
            i.f("storageManager");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.e
    public List<s> g() {
        n0.a.a.a.u0.b.e eVar = this.c;
        Objects.requireNonNull(h.c);
        j0 c12 = j0.c1(eVar, h.a.a, e, b.a.DECLARATION, m0.a);
        i0 U0 = this.c.U0();
        l lVar = l.f;
        c12.V0(null, U0, lVar, lVar, n0.a.a.a.u0.j.u.b.f(this.c).f(), v.OPEN, y0.c);
        return m0.k.a.a.c2(c12);
    }
}
