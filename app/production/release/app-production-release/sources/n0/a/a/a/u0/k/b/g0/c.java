package n0.a.a.a.u0.k.b.g0;

import java.util.List;
import m0.k.a.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.c1.i;
import n0.a.a.a.u0.b.c1.s;
import n0.a.a.a.u0.b.j;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.e.d;
import n0.a.a.a.u0.e.z.e;
import n0.a.a.a.u0.e.z.f;
import n0.a.a.a.u0.h.p;
import n0.a.a.a.u0.k.b.g0.g;

public final class c extends i implements b {
    public g.a K;
    public final d L;
    public final n0.a.a.a.u0.e.z.c M;
    public final e N;
    public final n0.a.a.a.u0.e.z.g O;
    public final f P;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(n0.a.a.a.u0.b.e eVar, j jVar, h hVar, boolean z, b.a aVar, d dVar, n0.a.a.a.u0.e.z.c cVar, e eVar2, n0.a.a.a.u0.e.z.g gVar, f fVar, m0 m0Var) {
        super(eVar, jVar, hVar, z, aVar, m0Var != null ? m0Var : m0.a);
        if (eVar == null) {
            n0.z.c.i.f("containingDeclaration");
            throw null;
        } else if (hVar == null) {
            n0.z.c.i.f("annotations");
            throw null;
        } else if (aVar == null) {
            n0.z.c.i.f("kind");
            throw null;
        } else if (dVar == null) {
            n0.z.c.i.f("proto");
            throw null;
        } else if (cVar == null) {
            n0.z.c.i.f("nameResolver");
            throw null;
        } else if (eVar2 == null) {
            n0.z.c.i.f("typeTable");
            throw null;
        } else if (gVar != null) {
            this.L = dVar;
            this.M = cVar;
            this.N = eVar2;
            this.O = gVar;
            this.P = fVar;
            this.K = g.a.COMPATIBLE;
        } else {
            n0.z.c.i.f("versionRequirementTable");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.c1.s, n0.a.a.a.u0.b.u
    public boolean H() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.c1.i, n0.a.a.a.u0.b.c1.s
    public /* bridge */ /* synthetic */ s J0(k kVar, n0.a.a.a.u0.b.s sVar, b.a aVar, n0.a.a.a.u0.f.d dVar, h hVar, m0 m0Var) {
        return f1(kVar, sVar, aVar, hVar, m0Var);
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public n0.a.a.a.u0.e.z.g K0() {
        return this.O;
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public n0.a.a.a.u0.e.z.c Q0() {
        return this.M;
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public List<f> T0() {
        return a.d1(this);
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public p U() {
        return this.L;
    }

    @Override // n0.a.a.a.u0.b.c1.i
    public /* bridge */ /* synthetic */ i b1(k kVar, n0.a.a.a.u0.b.s sVar, b.a aVar, n0.a.a.a.u0.f.d dVar, h hVar, m0 m0Var) {
        return f1(kVar, sVar, aVar, hVar, m0Var);
    }

    public c f1(k kVar, n0.a.a.a.u0.b.s sVar, b.a aVar, h hVar, m0 m0Var) {
        if (kVar == null) {
            n0.z.c.i.f("newOwner");
            throw null;
        } else if (aVar == null) {
            n0.z.c.i.f("kind");
            throw null;
        } else if (hVar == null) {
            n0.z.c.i.f("annotations");
            throw null;
        } else if (m0Var != null) {
            c cVar = new c((n0.a.a.a.u0.b.e) kVar, (j) sVar, hVar, this.I, aVar, this.L, this.M, this.N, this.O, this.P, m0Var);
            g.a aVar2 = this.K;
            if (aVar2 != null) {
                cVar.K = aVar2;
                return cVar;
            }
            n0.z.c.i.f("<set-?>");
            throw null;
        } else {
            n0.z.c.i.f("source");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.s, n0.a.a.a.u0.b.c1.s
    public boolean q0() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.s, n0.a.a.a.u0.b.c1.s
    public boolean s0() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.s, n0.a.a.a.u0.b.c1.s
    public boolean u() {
        return false;
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public e z0() {
        return this.N;
    }
}
