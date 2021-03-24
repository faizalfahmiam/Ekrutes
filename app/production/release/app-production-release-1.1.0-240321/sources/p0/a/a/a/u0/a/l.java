package p0.a.a.a.u0.a;

import java.util.Objects;
import o0.k.a.a;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.c1.c0;
import p0.a.a.a.u0.b.c1.n0;
import p0.a.a.a.u0.b.c1.p;
import p0.a.a.a.u0.b.f;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.v;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.y0;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.j.g;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.m.j1;
import p0.z.c.i;

public final class l {
    public static final c0 a;
    public static final c0 b;

    static {
        w i = p0.a.a.a.u0.m.w.i();
        i.b(i, "ErrorUtils.getErrorModule()");
        b bVar = g.d;
        i.b(bVar, "DescriptorUtils.COROUTIN…KAGE_FQ_NAME_EXPERIMENTAL");
        p pVar = new p(i, bVar);
        f fVar = f.INTERFACE;
        d f = g.e.f();
        m0 m0Var = m0.a;
        j jVar = p0.a.a.a.u0.l.b.e;
        c0 c0Var = new c0(pVar, fVar, false, false, f, m0Var, jVar);
        v vVar = v.ABSTRACT;
        c0Var.o = vVar;
        z0 z0Var = y0.e;
        if (z0Var != null) {
            c0Var.p = z0Var;
            Objects.requireNonNull(h.c);
            h hVar = h.a.a;
            j1 j1Var = j1.IN_VARIANCE;
            c0Var.P0(a.c2(n0.W0(c0Var, hVar, false, j1Var, d.n("T"), 0, jVar)));
            c0Var.J0();
            a = c0Var;
            w i2 = p0.a.a.a.u0.m.w.i();
            i.b(i2, "ErrorUtils.getErrorModule()");
            b bVar2 = g.c;
            i.b(bVar2, "DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_RELEASE");
            c0 c0Var2 = new c0(new p(i2, bVar2), fVar, false, false, g.f.f(), m0Var, jVar);
            c0Var2.o = vVar;
            c0Var2.p = z0Var;
            c0Var2.P0(a.c2(n0.W0(c0Var2, hVar, false, j1Var, d.n("T"), 0, jVar)));
            c0Var2.J0();
            b = c0Var2;
            return;
        }
        c0.g0(9);
        throw null;
    }

    public static final boolean a(b bVar, boolean z) {
        return i.a(bVar, z ? g.f : g.e);
    }
}
