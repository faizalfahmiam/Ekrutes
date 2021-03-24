package p0.a.a.a.u0.k.b.g0;

import java.util.List;
import o0.k.a.a;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.b.c1.j0;
import p0.a.a.a.u0.b.c1.s;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.e.i;
import p0.a.a.a.u0.e.z.c;
import p0.a.a.a.u0.e.z.e;
import p0.a.a.a.u0.e.z.f;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.k.b.g0.g;

public final class k extends j0 implements b {
    public g.a I;
    public final i J;
    public final c K;
    public final e L;
    public final p0.a.a.a.u0.e.z.g M;
    public final f N;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(p0.a.a.a.u0.b.k kVar, l0 l0Var, h hVar, d dVar, b.a aVar, i iVar, c cVar, e eVar, p0.a.a.a.u0.e.z.g gVar, f fVar, m0 m0Var) {
        super(kVar, l0Var, hVar, dVar, aVar, m0Var != null ? m0Var : m0.a);
        if (kVar == null) {
            p0.z.c.i.f("containingDeclaration");
            throw null;
        } else if (hVar == null) {
            p0.z.c.i.f("annotations");
            throw null;
        } else if (dVar == null) {
            p0.z.c.i.f("name");
            throw null;
        } else if (aVar == null) {
            p0.z.c.i.f("kind");
            throw null;
        } else if (iVar == null) {
            p0.z.c.i.f("proto");
            throw null;
        } else if (cVar == null) {
            p0.z.c.i.f("nameResolver");
            throw null;
        } else if (eVar == null) {
            p0.z.c.i.f("typeTable");
            throw null;
        } else if (gVar != null) {
            this.J = iVar;
            this.K = cVar;
            this.L = eVar;
            this.M = gVar;
            this.N = fVar;
            this.I = g.a.COMPATIBLE;
        } else {
            p0.z.c.i.f("versionRequirementTable");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.c1.s, p0.a.a.a.u0.b.c1.j0
    public s J0(p0.a.a.a.u0.b.k kVar, p0.a.a.a.u0.b.s sVar, b.a aVar, d dVar, h hVar, m0 m0Var) {
        d dVar2;
        if (kVar == null) {
            p0.z.c.i.f("newOwner");
            throw null;
        } else if (aVar == null) {
            p0.z.c.i.f("kind");
            throw null;
        } else if (hVar == null) {
            p0.z.c.i.f("annotations");
            throw null;
        } else if (m0Var != null) {
            l0 l0Var = (l0) sVar;
            if (dVar != null) {
                dVar2 = dVar;
            } else {
                d d = d();
                p0.z.c.i.b(d, "name");
                dVar2 = d;
            }
            k kVar2 = new k(kVar, l0Var, hVar, dVar2, aVar, this.J, this.K, this.L, this.M, this.N, m0Var);
            kVar2.I = this.I;
            return kVar2;
        } else {
            p0.z.c.i.f("source");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.k.b.g0.g
    public p0.a.a.a.u0.e.z.g K0() {
        return this.M;
    }

    @Override // p0.a.a.a.u0.k.b.g0.g
    public c Q0() {
        return this.K;
    }

    @Override // p0.a.a.a.u0.k.b.g0.g
    public List<f> T0() {
        return a.d1(this);
    }

    @Override // p0.a.a.a.u0.k.b.g0.g
    public p U() {
        return this.J;
    }

    @Override // p0.a.a.a.u0.k.b.g0.g
    public e z0() {
        return this.L;
    }
}
