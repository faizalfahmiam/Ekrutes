package p0.a.a.a.u0.d.a;

import p0.a.a.a.u0.b.a;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.j.h;
import p0.z.c.i;

public final class m implements h {
    @Override // p0.a.a.a.u0.j.h
    public h.b a(a aVar, a aVar2, e eVar) {
        h.b bVar = h.b.UNKNOWN;
        if (!(aVar2 instanceof f0) || !(aVar instanceof f0)) {
            return bVar;
        }
        f0 f0Var = (f0) aVar2;
        f0 f0Var2 = (f0) aVar;
        return i.a(f0Var.d(), f0Var2.d()) ^ true ? bVar : (!o0.k.a.a.I1(f0Var) || !o0.k.a.a.I1(f0Var2)) ? (o0.k.a.a.I1(f0Var) || o0.k.a.a.I1(f0Var2)) ? h.b.INCOMPATIBLE : bVar : h.b.OVERRIDABLE;
    }

    @Override // p0.a.a.a.u0.j.h
    public h.a b() {
        return h.a.BOTH;
    }
}
