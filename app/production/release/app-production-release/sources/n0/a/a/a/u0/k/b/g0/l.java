package n0.a.a.a.u0.k.b.g0;

import java.util.Collection;
import java.util.List;
import m0.k.a.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.c1.f;
import n0.a.a.a.u0.b.c1.l0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.e.r;
import n0.a.a.a.u0.e.z.c;
import n0.a.a.a.u0.e.z.e;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.h.p;
import n0.a.a.a.u0.k.b.g0.g;
import n0.a.a.a.u0.l.j;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.d1;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.k0;
import n0.z.c.i;

public final class l extends f implements g {
    public Collection<? extends l0> m;
    public k0 n;
    public k0 o;
    public List<? extends r0> p;
    public k0 q;
    public g.a r;
    public final j s;
    public final r t;
    public final c u;
    public final e v;
    public final n0.a.a.a.u0.e.z.g w;
    public final f x;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public l(n0.a.a.a.u0.l.j r13, n0.a.a.a.u0.b.k r14, n0.a.a.a.u0.b.a1.h r15, n0.a.a.a.u0.f.d r16, n0.a.a.a.u0.b.z0 r17, n0.a.a.a.u0.e.r r18, n0.a.a.a.u0.e.z.c r19, n0.a.a.a.u0.e.z.e r20, n0.a.a.a.u0.e.z.g r21, n0.a.a.a.u0.k.b.g0.f r22) {
        /*
        // Method dump skipped, instructions count: 111
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.k.b.g0.l.<init>(n0.a.a.a.u0.l.j, n0.a.a.a.u0.b.k, n0.a.a.a.u0.b.a1.h, n0.a.a.a.u0.f.d, n0.a.a.a.u0.b.z0, n0.a.a.a.u0.e.r, n0.a.a.a.u0.e.z.c, n0.a.a.a.u0.e.z.e, n0.a.a.a.u0.e.z.g, n0.a.a.a.u0.k.b.g0.f):void");
    }

    @Override // n0.a.a.a.u0.b.q0
    public k0 E0() {
        k0 k0Var = this.o;
        if (k0Var != null) {
            return k0Var;
        }
        i.g("expandedType");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.q0
    public k0 J() {
        k0 k0Var = this.n;
        if (k0Var != null) {
            return k0Var;
        }
        i.g("underlyingType");
        throw null;
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public n0.a.a.a.u0.e.z.g K0() {
        return this.w;
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public c Q0() {
        return this.u;
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public List<n0.a.a.a.u0.e.z.f> T0() {
        return a.d1(this);
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public p U() {
        return this.t;
    }

    /* Return type fixed from 'n0.a.a.a.u0.b.l' to match base method */
    @Override // n0.a.a.a.u0.b.o0
    public n0.a.a.a.u0.b.i e(d1 d1Var) {
        if (d1Var == null) {
            i.f("substitutor");
            throw null;
        } else if (d1Var.h()) {
            return this;
        } else {
            j jVar = this.s;
            k c = c();
            i.b(c, "containingDeclaration");
            h r2 = r();
            i.b(r2, "annotations");
            d d = d();
            i.b(d, "name");
            l lVar = new l(jVar, c, r2, d, this.l, this.t, this.u, this.v, this.w, this.x);
            List<r0> z = z();
            k0 J = J();
            j1 j1Var = j1.INVARIANT;
            d0 i = d1Var.i(J, j1Var);
            i.b(i, "substitutor.safeSubstitu…Type, Variance.INVARIANT)");
            k0 r3 = a.r(i);
            d0 i2 = d1Var.i(E0(), j1Var);
            i.b(i2, "substitutor.safeSubstitu…Type, Variance.INVARIANT)");
            lVar.v0(z, r3, a.r(i2), this.r);
            return lVar;
        }
    }

    @Override // n0.a.a.a.u0.b.q0
    public n0.a.a.a.u0.b.e k() {
        n0.a.a.a.u0.b.e eVar = null;
        if (a.A1(E0())) {
            return null;
        }
        n0.a.a.a.u0.b.h d = E0().W0().d();
        if (d instanceof n0.a.a.a.u0.b.e) {
            eVar = d;
        }
        return eVar;
    }

    @Override // n0.a.a.a.u0.b.h
    public k0 p() {
        k0 k0Var = this.q;
        if (k0Var != null) {
            return k0Var;
        }
        i.g("defaultTypeImpl");
        throw null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:0x012f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.Collection<? extends n0.a.a.a.u0.b.c1.l0>] */
    /* JADX WARN: Type inference failed for: r11v1, types: [n0.v.l] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayList] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0052 A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v0(java.util.List<? extends n0.a.a.a.u0.b.r0> r26, n0.a.a.a.u0.m.k0 r27, n0.a.a.a.u0.m.k0 r28, n0.a.a.a.u0.k.b.g0.g.a r29) {
        /*
        // Method dump skipped, instructions count: 320
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.k.b.g0.l.v0(java.util.List, n0.a.a.a.u0.m.k0, n0.a.a.a.u0.m.k0, n0.a.a.a.u0.k.b.g0.g$a):void");
    }

    @Override // n0.a.a.a.u0.k.b.g0.g
    public e z0() {
        return this.v;
    }
}
