package n0.a.a.a.u0.m.l1;

import java.util.List;
import n0.a.a.a.u0.m.i1;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.n1.b;
import n0.a.a.a.u0.m.n1.g;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.m.w;
import n0.a.a.a.u0.m.y0;
import n0.v.l;
import n0.z.c.i;

public final class h extends k0 implements g {
    public final b g;
    public final j h;
    public final i1 i;
    public final n0.a.a.a.u0.b.a1.h j;
    public final boolean k;

    public h(b bVar, j jVar, i1 i1Var, n0.a.a.a.u0.b.a1.h hVar, boolean z) {
        if (bVar == null) {
            i.f("captureStatus");
            throw null;
        } else if (jVar == null) {
            i.f("constructor");
            throw null;
        } else if (hVar != null) {
            this.g = bVar;
            this.h = jVar;
            this.i = i1Var;
            this.j = hVar;
            this.k = z;
        } else {
            i.f("annotations");
            throw null;
        }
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
        return this.k;
    }

    @Override // n0.a.a.a.u0.m.k0, n0.a.a.a.u0.m.i1
    public i1 a1(boolean z) {
        return new h(this.g, this.h, this.i, this.j, z);
    }

    @Override // n0.a.a.a.u0.m.k0
    public k0 d1(boolean z) {
        return new h(this.g, this.h, this.i, this.j, z);
    }

    /* renamed from: f1 */
    public h b1(f fVar) {
        i1 i1Var = null;
        if (fVar != null) {
            b bVar = this.g;
            j g2 = this.h.a(fVar);
            i1 i1Var2 = this.i;
            if (i1Var2 != null) {
                i1Var = fVar.g(i1Var2).Z0();
            }
            return new h(bVar, g2, i1Var, this.j, this.k);
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }

    /* renamed from: g1 */
    public h e1(n0.a.a.a.u0.b.a1.h hVar) {
        if (hVar != null) {
            return new h(this.g, this.h, this.i, hVar, this.k);
        }
        i.f("newAnnotations");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a1.a
    public n0.a.a.a.u0.b.a1.h r() {
        return this.j;
    }

    @Override // n0.a.a.a.u0.m.d0
    public n0.a.a.a.u0.j.w.i y() {
        n0.a.a.a.u0.j.w.i c = w.c("No member resolution should be done on captured type!", true);
        i.b(c, "ErrorUtils.createErrorSc…on captured type!\", true)");
        return c;
    }
}
