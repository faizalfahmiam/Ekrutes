package n0.a.a.a.u0.n;

import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.a.j;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.f.a;
import n0.a.a.a.u0.j.u.b;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.e0;
import n0.a.a.a.u0.m.f1;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.o1.c;
import n0.a.a.a.u0.m.p0;
import n0.a.a.a.u0.m.v0;
import n0.z.c.i;

public final class f implements b {
    public static final f a = new f();

    @Override // n0.a.a.a.u0.n.b
    public String a(s sVar) {
        if (!b(sVar)) {
            return "second parameter must be of type KProperty<*> or its supertype";
        }
        return null;
    }

    @Override // n0.a.a.a.u0.n.b
    public boolean b(s sVar) {
        k0 k0Var;
        w0 w0Var = sVar.j().get(1);
        j.b bVar = j.e;
        i.b(w0Var, "secondParameter");
        w k = b.k(w0Var);
        Objects.requireNonNull(bVar);
        a aVar = g.k.Y;
        i.b(aVar, "KotlinBuiltIns.FQ_NAMES.kProperty");
        e h0 = m0.k.a.a.h0(k, aVar);
        if (h0 != null) {
            Objects.requireNonNull(h.c);
            h hVar = h.a.a;
            v0 l = h0.l();
            i.b(l, "kPropertyClass.typeConstructor");
            List<r0> f = l.f();
            i.b(f, "kPropertyClass.typeConstructor.parameters");
            Object O = n0.v.f.O(f);
            i.b(O, "kPropertyClass.typeConstructor.parameters.single()");
            k0Var = e0.d(hVar, h0, m0.k.a.a.c2(new p0((r0) O)));
        } else {
            k0Var = null;
        }
        if (k0Var == null) {
            return false;
        }
        d0 b = w0Var.b();
        i.b(b, "secondParameter.type");
        d0 i = f1.i(b);
        i.b(i, "TypeUtils.makeNotNullable(this)");
        return c.T(k0Var, i);
    }
}
