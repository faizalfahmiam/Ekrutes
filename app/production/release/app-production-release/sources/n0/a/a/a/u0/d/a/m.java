package n0.a.a.a.u0.d.a;

import n0.a.a.a.u0.b.a;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.j.h;
import n0.z.c.i;

public final class m implements h {
    @Override // n0.a.a.a.u0.j.h
    public h.b a(a aVar, a aVar2, e eVar) {
        h.b bVar = h.b.UNKNOWN;
        if (!(aVar2 instanceof f0) || !(aVar instanceof f0)) {
            return bVar;
        }
        f0 f0Var = (f0) aVar2;
        f0 f0Var2 = (f0) aVar;
        return i.a(f0Var.d(), f0Var2.d()) ^ true ? bVar : (!m0.k.a.a.I1(f0Var) || !m0.k.a.a.I1(f0Var2)) ? (m0.k.a.a.I1(f0Var) || m0.k.a.a.I1(f0Var2)) ? h.b.INCOMPATIBLE : bVar : h.b.OVERRIDABLE;
    }

    @Override // n0.a.a.a.u0.j.h
    public h.a b() {
        return h.a.BOTH;
    }
}
