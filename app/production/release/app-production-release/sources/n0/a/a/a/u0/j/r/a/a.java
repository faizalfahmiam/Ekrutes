package n0.a.a.a.u0.j.r.a;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.i1;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.l1.f;
import n0.a.a.a.u0.m.n1.g;
import n0.a.a.a.u0.m.o1.c;
import n0.a.a.a.u0.m.r0;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.m.w;
import n0.a.a.a.u0.m.y0;
import n0.v.l;
import n0.z.c.i;

public final class a extends k0 implements r0, g {
    public final y0 g;
    public final b h;
    public final boolean i;
    public final h j;

    public a(y0 y0Var, b bVar, boolean z, h hVar) {
        if (y0Var == null) {
            i.f("typeProjection");
            throw null;
        } else if (bVar == null) {
            i.f("constructor");
            throw null;
        } else if (hVar != null) {
            this.g = y0Var;
            this.h = bVar;
            this.i = z;
            this.j = hVar;
        } else {
            i.f("annotations");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.m.r0
    public d0 P0() {
        j1 j1Var = j1.OUT_VARIANCE;
        d0 p = c.E(this).p();
        i.b(p, "builtIns.nullableAnyType");
        if (this.g.c() == j1Var) {
            p = this.g.b();
        }
        i.b(p, "if (typeProjection.proje…jection.type else default");
        return p;
    }

    @Override // n0.a.a.a.u0.m.r0
    public boolean R0(d0 d0Var) {
        return this.h == d0Var.W0();
    }

    @Override // n0.a.a.a.u0.m.d0
    public List<y0> V0() {
        return l.f;
    }

    @Override // n0.a.a.a.u0.m.d0
    public v0 W0() {
        return this.h;
    }

    @Override // n0.a.a.a.u0.m.d0
    public boolean X0() {
        return this.i;
    }

    @Override // n0.a.a.a.u0.m.k0, n0.a.a.a.u0.m.i1
    public i1 a1(boolean z) {
        return z == this.i ? this : new a(this.g, this.h, z, this.j);
    }

    @Override // n0.a.a.a.u0.m.k0
    public k0 d1(boolean z) {
        return z == this.i ? this : new a(this.g, this.h, z, this.j);
    }

    /* renamed from: f1 */
    public a b1(f fVar) {
        if (fVar != null) {
            y0 a = this.g.a(fVar);
            i.b(a, "typeProjection.refine(kotlinTypeRefiner)");
            return new a(a, this.h, this.i, this.j);
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }

    /* renamed from: g1 */
    public a e1(h hVar) {
        if (hVar != null) {
            return new a(this.g, this.h, this.i, hVar);
        }
        i.f("newAnnotations");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a1.a
    public h r() {
        return this.j;
    }

    @Override // n0.a.a.a.u0.m.k0
    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("Captured(");
        s.append(this.g);
        s.append(')');
        s.append(this.i ? "?" : BuildConfig.FLAVOR);
        return s.toString();
    }

    @Override // n0.a.a.a.u0.m.r0
    public d0 v0() {
        j1 j1Var = j1.IN_VARIANCE;
        d0 o = c.E(this).o();
        i.b(o, "builtIns.nothingType");
        if (this.g.c() == j1Var) {
            o = this.g.b();
        }
        i.b(o, "if (typeProjection.proje…jection.type else default");
        return o;
    }

    @Override // n0.a.a.a.u0.m.d0
    public n0.a.a.a.u0.j.w.i y() {
        n0.a.a.a.u0.j.w.i c = w.c("No member resolution should be done on captured type, it used only during constraint system resolution", true);
        i.b(c, "ErrorUtils.createErrorSc…solution\", true\n        )");
        return c;
    }
}
