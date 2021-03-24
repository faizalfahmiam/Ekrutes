package p0.a.a.a.u0.d.a.b0.o;

import p0.a.a.a.u0.d.a.b0.h;
import p0.a.a.a.u0.d.a.b0.m;
import p0.a.a.a.u0.d.a.d0.f;
import p0.a.a.a.u0.d.a.d0.j;
import p0.a.a.a.u0.d.a.d0.u;
import p0.a.a.a.u0.d.a.d0.v;
import p0.a.a.a.u0.d.a.d0.z;
import p0.a.a.a.u0.d.a.z.l;
import p0.a.a.a.u0.f.a;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.e0;
import p0.a.a.a.u0.m.j1;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.v0;
import p0.a.a.a.u0.m.w;
import p0.z.c.i;

public final class e {
    public final h a;
    public final m b;

    public e(h hVar, m mVar) {
        this.a = hVar;
        this.b = mVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01c2, code lost:
        if ((!r2.isEmpty()) != false) goto L_0x01c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x010f, code lost:
        if (r13 == false) goto L_0x0117;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x012a, code lost:
        if (r4 != null) goto L_0x0174;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01d5  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x023e  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0320  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0177  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final p0.a.a.a.u0.m.k0 a(p0.a.a.a.u0.d.a.d0.j r19, p0.a.a.a.u0.d.a.b0.o.a r20, p0.a.a.a.u0.m.k0 r21) {
        /*
        // Method dump skipped, instructions count: 802
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.a.b0.o.e.a(p0.a.a.a.u0.d.a.d0.j, p0.a.a.a.u0.d.a.b0.o.a, p0.a.a.a.u0.m.k0):p0.a.a.a.u0.m.k0");
    }

    public final v0 b(j jVar) {
        a l = a.l(new b(jVar.Q()));
        i.b(l, "ClassId.topLevel(FqName(…classifierQualifiedName))");
        v0 l2 = this.a.c.d.b().l.a(l, o0.k.a.a.c2(0)).l();
        i.b(l2, "c.components.deserialize…istOf(0)).typeConstructor");
        return l2;
    }

    public final d0 c(f fVar, a aVar, boolean z) {
        j1 j1Var = j1.OUT_VARIANCE;
        j1 j1Var2 = j1.INVARIANT;
        if (fVar == null) {
            i.f("arrayType");
            throw null;
        } else if (aVar != null) {
            v t = fVar.t();
            u uVar = (u) (!(t instanceof u) ? null : t);
            p0.a.a.a.u0.a.i b2 = uVar != null ? uVar.b() : null;
            if (b2 != null) {
                k0 r = this.a.c.o.t().r(b2);
                i.b(r, "c.module.builtIns.getPri…KotlinType(primitiveType)");
                return aVar.c ? r : e0.b(r, r.a1(true));
            }
            d0 d = d(t, g.c(l.COMMON, aVar.c, null, 2));
            if (aVar.c) {
                if (!z) {
                    j1Var = j1Var2;
                }
                k0 h = this.a.c.o.t().h(j1Var, d);
                i.b(h, "c.module.builtIns.getArr…ctionKind, componentType)");
                return h;
            }
            k0 h2 = this.a.c.o.t().h(j1Var2, d);
            i.b(h2, "c.module.builtIns.getArr…INVARIANT, componentType)");
            return e0.b(h2, this.a.c.o.t().h(j1Var, d).a1(true));
        } else {
            i.f("attr");
            throw null;
        }
    }

    public final d0 d(v vVar, a aVar) {
        d0 d;
        StringBuilder sb;
        k0 k0Var;
        if (aVar == null) {
            i.f("attr");
            throw null;
        } else if (vVar instanceof u) {
            p0.a.a.a.u0.a.i b2 = ((u) vVar).b();
            if (b2 != null) {
                k0Var = this.a.c.o.t().u(b2);
            } else {
                k0Var = this.a.c.o.t().y();
            }
            i.b(k0Var, "if (primitiveType != nul….module.builtIns.unitType");
            return k0Var;
        } else {
            boolean z = false;
            if (vVar instanceof j) {
                j jVar = (j) vVar;
                if (!aVar.c && aVar.a != l.SUPERTYPE) {
                    z = true;
                }
                boolean P = jVar.P();
                if (P || z) {
                    k0 a2 = a(jVar, aVar.a(b.FLEXIBLE_LOWER_BOUND), null);
                    if (a2 != null) {
                        k0 a3 = a(jVar, aVar.a(b.FLEXIBLE_UPPER_BOUND), a2);
                        if (a3 != null) {
                            return P ? new i(a2, a3) : e0.b(a2, a3);
                        }
                        sb = new StringBuilder();
                    } else {
                        sb = new StringBuilder();
                    }
                    sb.append("Unresolved java class ");
                } else {
                    k0 a4 = a(jVar, aVar, null);
                    if (a4 != null) {
                        return a4;
                    }
                    sb = o0.b.a.a.a.s("Unresolved java class ");
                }
                sb.append(jVar.z());
                k0 d2 = w.d(sb.toString());
                i.b(d2, "ErrorUtils.createErrorTy…vaType.presentableText}\")");
                return d2;
            } else if (vVar instanceof f) {
                return c((f) vVar, aVar, false);
            } else {
                if (vVar instanceof z) {
                    v q = ((z) vVar).q();
                    if (!(q == null || (d = d(q, aVar)) == null)) {
                        return d;
                    }
                } else if (vVar != null) {
                    throw new UnsupportedOperationException("Unsupported type: " + vVar);
                }
                k0 l = this.a.c.o.t().l();
                i.b(l, "c.module.builtIns.defaultBound");
                return l;
            }
        }
    }
}
