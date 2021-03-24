package p0.a.a.a.u0.m;

import java.util.ArrayList;
import java.util.List;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.a1.k;
import p0.a.a.a.u0.b.a1.l;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.m.o1.c;
import p0.z.c.i;

public class d1 {
    public static final d1 b = e(b1.a);
    public final b1 a;

    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    public enum b {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    public d1(b1 b1Var) {
        if (b1Var != null) {
            this.a = b1Var;
        } else {
            a(5);
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x002b A[FALL_THROUGH] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x009f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0017 A[FALL_THROUGH] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void a(int r12) {
        /*
        // Method dump skipped, instructions count: 504
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.m.d1.a(int):void");
    }

    public static j1 b(j1 j1Var, j1 j1Var2) {
        if (j1Var == null) {
            a(28);
            throw null;
        } else if (j1Var2 != null) {
            j1 j1Var3 = j1.INVARIANT;
            if (j1Var == j1Var3) {
                if (j1Var2 != null) {
                    return j1Var2;
                }
                a(30);
                throw null;
            } else if (j1Var2 == j1Var3) {
                if (j1Var != null) {
                    return j1Var;
                }
                a(31);
                throw null;
            } else if (j1Var != j1Var2) {
                throw new AssertionError("Variance conflict: type parameter variance '" + j1Var + "' and " + "projection kind '" + j1Var2 + "' cannot be combined");
            } else if (j1Var2 != null) {
                return j1Var2;
            } else {
                a(32);
                throw null;
            }
        } else {
            a(29);
            throw null;
        }
    }

    public static b c(j1 j1Var, j1 j1Var2) {
        j1 j1Var3 = j1.OUT_VARIANCE;
        j1 j1Var4 = j1.IN_VARIANCE;
        return (j1Var == j1Var4 && j1Var2 == j1Var3) ? b.OUT_IN_IN_POSITION : (j1Var == j1Var3 && j1Var2 == j1Var4) ? b.IN_IN_OUT_POSITION : b.NO_CONFLICT;
    }

    public static d1 d(d0 d0Var) {
        if (d0Var != null) {
            return e(x0.b.b(d0Var.W0(), d0Var.V0()));
        }
        a(4);
        throw null;
    }

    public static d1 e(b1 b1Var) {
        return new d1(b1Var);
    }

    public static d1 f(b1 b1Var, b1 b1Var2) {
        if (b1Var == null) {
            a(1);
            throw null;
        } else if (b1Var2 == null) {
            a(2);
            throw null;
        } else if (b1Var == null) {
            i.f("first");
            throw null;
        } else if (b1Var2 != null) {
            if (b1Var.f()) {
                b1Var = b1Var2;
            } else if (!b1Var2.f()) {
                b1Var = new t(b1Var, b1Var2, null);
            }
            return e(b1Var);
        } else {
            i.f("second");
            throw null;
        }
    }

    public static String j(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (!c.S(th)) {
                return "[Exception while computing toString(): " + th + "]";
            }
            throw th;
        }
    }

    public b1 g() {
        b1 b1Var = this.a;
        if (b1Var != null) {
            return b1Var;
        }
        a(6);
        throw null;
    }

    public boolean h() {
        return this.a.f();
    }

    public d0 i(d0 d0Var, j1 j1Var) {
        if (d0Var == null) {
            a(7);
            throw null;
        } else if (h()) {
            return d0Var;
        } else {
            try {
                d0 b2 = m(new a1(j1Var, d0Var), 0).b();
                if (b2 != null) {
                    return b2;
                }
                a(10);
                throw null;
            } catch (a e) {
                return w.d(e.getMessage());
            }
        }
    }

    public d0 k(d0 d0Var, j1 j1Var) {
        a1 a1Var;
        if (d0Var == null) {
            a(12);
            throw null;
        } else if (j1Var != null) {
            y0 l = l(new a1(j1Var, g().g(d0Var, j1Var)));
            if (this.a.a() || this.a.b()) {
                boolean b2 = this.a.b();
                if (l == null) {
                    l = null;
                } else if (!l.d()) {
                    d0 b3 = l.b();
                    i.b(b3, "typeProjection.type");
                    if (f1.c(b3, p0.a.a.a.u0.m.p1.b.g)) {
                        j1 c = l.c();
                        i.b(c, "typeProjection.projectionKind");
                        if (c == j1.OUT_VARIANCE) {
                            a1Var = new a1(c, c.g(b3).b);
                        } else if (b2) {
                            a1Var = new a1(c, c.g(b3).a);
                        } else {
                            d1 e = e(new p0.a.a.a.u0.m.p1.c());
                            i.b(e, "TypeSubstitutor.create(o…ojection\n        }\n    })");
                            l = e.l(l);
                        }
                        l = a1Var;
                    }
                }
            }
            if (l == null) {
                return null;
            }
            return l.b();
        } else {
            a(13);
            throw null;
        }
    }

    public y0 l(y0 y0Var) {
        if (y0Var == null) {
            a(15);
            throw null;
        } else if (h()) {
            return y0Var;
        } else {
            try {
                return m(y0Var, 0);
            } catch (a unused) {
                return null;
            }
        }
    }

    public final y0 m(y0 y0Var, int i) {
        d0 d0Var = null;
        if (y0Var != null) {
            b1 b1Var = this.a;
            if (i > 100) {
                StringBuilder s = o0.b.a.a.a.s("Recursion too deep. Most likely infinite loop while substituting ");
                s.append(j(y0Var));
                s.append("; substitution: ");
                s.append(j(b1Var));
                throw new IllegalStateException(s.toString());
            } else if (y0Var.d()) {
                return y0Var;
            } else {
                d0 b2 = y0Var.b();
                if (b2 instanceof g1) {
                    g1 g1Var = (g1) b2;
                    i1 J0 = g1Var.J0();
                    d0 b0 = g1Var.b0();
                    y0 m = m(new a1(y0Var.c(), J0), i + 1);
                    return new a1(m.c(), o0.k.a.a.l3(m.b().Z0(), k(b0, y0Var.c())));
                } else if (o0.k.a.a.w1(b2) || (b2.Z0() instanceof j0)) {
                    return y0Var;
                } else {
                    y0 e = this.a.e(b2);
                    j1 c = y0Var.c();
                    if (e == null && o0.k.a.a.C1(b2)) {
                        i1 Z0 = b2.Z0();
                        if (!(Z0 instanceof o)) {
                            Z0 = null;
                        }
                        o oVar = (o) Z0;
                        if (!(oVar != null ? oVar.Z() : false)) {
                            x o = o0.k.a.a.o(b2);
                            int i2 = i + 1;
                            y0 m2 = m(new a1(c, o.g), i2);
                            y0 m3 = m(new a1(c, o.h), i2);
                            j1 c2 = m2.c();
                            if (m2.b() == o.g && m3.b() == o.h) {
                                return y0Var;
                            }
                            return new a1(c2, e0.b(o0.k.a.a.r(m2.b()), o0.k.a.a.r(m3.b())));
                        }
                    }
                    if (g.G(b2) || o0.k.a.a.A1(b2)) {
                        return y0Var;
                    }
                    if (e != null) {
                        b c3 = c(c, e.c());
                        if (!o0.k.a.a.t1(b2)) {
                            int ordinal = c3.ordinal();
                            if (ordinal == 1) {
                                return new a1(j1.OUT_VARIANCE, b2.W0().t().p());
                            }
                            if (ordinal == 2) {
                                throw new a("Out-projection in in-position");
                            }
                        }
                        i1 Z02 = b2.Z0();
                        if (!(Z02 instanceof o)) {
                            Z02 = null;
                        }
                        o oVar2 = (o) Z02;
                        if (oVar2 == null || !oVar2.Z()) {
                            oVar2 = null;
                        }
                        if (e.d()) {
                            return e;
                        }
                        d0 g0 = oVar2 != null ? oVar2.g0(e.b()) : f1.k(e.b(), b2.X0());
                        if (!b2.r().isEmpty()) {
                            h d = this.a.d(b2.r());
                            if (d != null) {
                                if (d.q(g.k.F)) {
                                    d = new l(d, new c1());
                                }
                                g0 = c.b0(g0, new k(g0.r(), d));
                            } else {
                                a(23);
                                throw null;
                            }
                        }
                        if (c3 == b.NO_CONFLICT) {
                            c = b(c, e.c());
                        }
                        return new a1(c, g0);
                    }
                    j1 j1Var = j1.INVARIANT;
                    d0 b3 = y0Var.b();
                    j1 c4 = y0Var.c();
                    if (b3.W0().d() instanceof r0) {
                        return y0Var;
                    }
                    i1 Z03 = b3.Z0();
                    if (!(Z03 instanceof a)) {
                        Z03 = null;
                    }
                    a aVar = (a) Z03;
                    k0 k0Var = aVar != null ? aVar.h : null;
                    if (k0Var != null) {
                        d0Var = k(k0Var, j1Var);
                    }
                    List<r0> f = b3.W0().f();
                    List<y0> V0 = b3.V0();
                    ArrayList arrayList = new ArrayList(f.size());
                    boolean z = false;
                    for (int i3 = 0; i3 < f.size(); i3++) {
                        r0 r0Var = f.get(i3);
                        y0 y0Var2 = V0.get(i3);
                        y0 m4 = m(y0Var2, i + 1);
                        int ordinal2 = c(r0Var.l0(), m4.c()).ordinal();
                        if (ordinal2 != 0) {
                            if (ordinal2 == 1 || ordinal2 == 2) {
                                m4 = f1.m(r0Var);
                            }
                        } else if (r0Var.l0() != j1Var && !m4.d()) {
                            m4 = new a1(j1Var, m4.b());
                        }
                        if (m4 != y0Var2) {
                            z = true;
                        }
                        arrayList.add(m4);
                    }
                    if (z) {
                        V0 = arrayList;
                    }
                    d0 v2 = o0.k.a.a.v2(b3, V0, this.a.d(b3.r()));
                    if ((v2 instanceof k0) && (d0Var instanceof k0)) {
                        v2 = n0.c((k0) v2, (k0) d0Var);
                    }
                    return new a1(c4, v2);
                }
            }
        } else {
            a(16);
            throw null;
        }
    }
}
