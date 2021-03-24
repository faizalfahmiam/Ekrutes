package n0.a.a.a.u0.k.b.g0;

import java.util.List;
import m0.b.a.a.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.c1.f0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.v;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.e.n;
import n0.a.a.a.u0.e.z.c;
import n0.a.a.a.u0.e.z.e;
import n0.a.a.a.u0.e.z.f;
import n0.a.a.a.u0.e.z.g;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.h.p;
import n0.z.c.i;

public final class j extends f0 implements b {
    public final n F;
    public final c G;
    public final e H;
    public final g I;
    public final f J;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(k kVar, n0.a.a.a.u0.b.f0 f0Var, h hVar, v vVar, z0 z0Var, boolean z, d dVar, b.a aVar, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, n nVar, c cVar, e eVar, g gVar, f fVar) {
        super(kVar, f0Var, hVar, vVar, z0Var, z, dVar, aVar, m0.a, z2, z3, z6, false, z4, z5);
        if (kVar == null) {
            i.f("containingDeclaration");
            throw null;
        } else if (hVar == null) {
            i.f("annotations");
            throw null;
        } else if (nVar == null) {
            i.f("proto");
            throw null;
        } else if (cVar == null) {
            i.f("nameResolver");
            throw null;
        } else if (eVar == null) {
            i.f("typeTable");
            throw null;
        } else if (gVar != null) {
            this.F = nVar;
            this.G = cVar;
            this.H = eVar;
            this.I = gVar;
            this.J = fVar;
        } else {
            i.f("versionRequirementTable");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.u, n0.a.a.a.u0.b.c1.f0
    public boolean H() {
        return a.F(n0.a.a.a.u0.e.z.b.z, this.F.i, "Flags.IS_EXTERNAL_PROPERTY.get(proto.flags)");
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public g K0() {
        return this.I;
    }

    @Override // n0.a.a.a.u0.b.c1.f0
    public f0 P0(k kVar, v vVar, z0 z0Var, n0.a.a.a.u0.b.f0 f0Var, b.a aVar, d dVar, m0 m0Var) {
        if (kVar == null) {
            i.f("newOwner");
            throw null;
        } else if (vVar == null) {
            i.f("newModality");
            throw null;
        } else if (z0Var == null) {
            i.f("newVisibility");
            throw null;
        } else if (aVar == null) {
            i.f("kind");
            throw null;
        } else if (dVar != null) {
            return new j(kVar, f0Var, r(), vVar, z0Var, this.k, dVar, aVar, this.r, this.s, H(), this.w, this.t, this.F, this.G, this.H, this.I, this.J);
        } else {
            i.f("newName");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public c Q0() {
        return this.G;
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public List<f> T0() {
        return m0.k.a.a.d1(this);
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public p U() {
        return this.F;
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public e z0() {
        return this.H;
    }
}
