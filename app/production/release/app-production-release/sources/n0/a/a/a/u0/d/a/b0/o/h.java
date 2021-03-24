package n0.a.a.a.u0.d.a.b0.o;

import java.util.ArrayList;
import java.util.List;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.j.u.b;
import n0.a.a.a.u0.m.a1;
import n0.a.a.a.u0.m.b1;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.e0;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.l1.f;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.m.w;
import n0.a.a.a.u0.m.y0;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class h extends b1 {
    public static final a b;
    public static final a c;
    public static final h d = new h();

    public static final class a extends j implements l<f, k0> {
        public final /* synthetic */ e g;
        public final /* synthetic */ k0 h;
        public final /* synthetic */ a i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(e eVar, k0 k0Var, a aVar) {
            super(1);
            this.g = eVar;
            this.h = k0Var;
            this.i = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public k0 i(f fVar) {
            n0.a.a.a.u0.f.a g2;
            e a;
            f fVar2 = fVar;
            if (fVar2 != null) {
                e eVar = this.g;
                if (!(eVar instanceof e)) {
                    eVar = null;
                }
                if (eVar == null || (g2 = b.g(eVar)) == null || (a = fVar2.a(g2)) == null || i.a(a, this.g)) {
                    return null;
                }
                return h.d.i(this.h, a, this.i).f;
            }
            i.f("kotlinTypeRefiner");
            throw null;
        }
    }

    static {
        n0.a.a.a.u0.d.a.z.l lVar = n0.a.a.a.u0.d.a.z.l.COMMON;
        b = g.c(lVar, false, null, 3).a(b.FLEXIBLE_LOWER_BOUND);
        c = g.c(lVar, false, null, 3).a(b.FLEXIBLE_UPPER_BOUND);
    }

    @Override // n0.a.a.a.u0.m.b1
    public y0 e(d0 d0Var) {
        return new a1(j(d0Var));
    }

    @Override // n0.a.a.a.u0.m.b1
    public boolean f() {
        return false;
    }

    public final y0 h(r0 r0Var, a aVar, d0 d0Var) {
        j1 j1Var = j1.INVARIANT;
        if (r0Var == null) {
            i.f("parameter");
            throw null;
        } else if (aVar == null) {
            i.f("attr");
            throw null;
        } else if (d0Var != null) {
            int ordinal = aVar.b.ordinal();
            if (ordinal == 0 || ordinal == 1) {
                if (!r0Var.l0().g) {
                    return new a1(j1Var, b.f(r0Var).o());
                }
                List<r0> f = d0Var.W0().f();
                i.b(f, "erasedUpperBound.constructor.parameters");
                return f.isEmpty() ^ true ? new a1(j1.OUT_VARIANCE, d0Var) : g.b(r0Var, aVar);
            } else if (ordinal == 2) {
                return new a1(j1Var, d0Var);
            } else {
                throw new n0.j();
            }
        } else {
            i.f("erasedUpperBound");
            throw null;
        }
    }

    public final n0.l<k0, Boolean> i(k0 k0Var, e eVar, a aVar) {
        h hVar = d;
        Boolean bool = Boolean.FALSE;
        if (k0Var.W0().f().isEmpty()) {
            return new n0.l<>(k0Var, bool);
        }
        if (g.A(k0Var)) {
            y0 y0Var = k0Var.V0().get(0);
            j1 c2 = y0Var.c();
            d0 b2 = y0Var.b();
            i.b(b2, "componentTypeProjection.type");
            return new n0.l<>(e0.e(k0Var.r(), k0Var.W0(), m0.k.a.a.c2(new a1(c2, j(b2))), k0Var.X0(), null), bool);
        } else if (m0.k.a.a.A1(k0Var)) {
            StringBuilder s = m0.b.a.a.a.s("Raw error type: ");
            s.append(k0Var.W0());
            return new n0.l<>(w.d(s.toString()), bool);
        } else {
            n0.a.a.a.u0.j.w.i B = eVar.B(hVar);
            i.b(B, "declaration.getMemberScope(RawSubstitution)");
            n0.a.a.a.u0.b.a1.h r = k0Var.r();
            v0 l = eVar.l();
            i.b(l, "declaration.typeConstructor");
            v0 l2 = eVar.l();
            i.b(l2, "declaration.typeConstructor");
            List<r0> f = l2.f();
            i.b(f, "declaration.typeConstructor.parameters");
            ArrayList arrayList = new ArrayList(m0.k.a.a.A(f, 10));
            for (T t : f) {
                i.b(t, "parameter");
                arrayList.add(hVar.h(t, aVar, g.a(t, null, new f(t))));
            }
            return new n0.l<>(e0.g(r, l, arrayList, k0Var.X0(), B, new a(eVar, k0Var, aVar)), Boolean.TRUE);
        }
    }

    public final d0 j(d0 d0Var) {
        n0.a.a.a.u0.b.h d2 = d0Var.W0().d();
        if (d2 instanceof r0) {
            r0 r0Var = (r0) d2;
            return j(g.a(r0Var, null, new f(r0Var)));
        } else if (d2 instanceof e) {
            n0.a.a.a.u0.b.h d3 = m0.k.a.a.j3(d0Var).W0().d();
            if (d3 instanceof e) {
                n0.l<k0, Boolean> i = i(m0.k.a.a.f2(d0Var), (e) d2, b);
                A a2 = i.f;
                boolean booleanValue = i.g.booleanValue();
                n0.l<k0, Boolean> i2 = i(m0.k.a.a.j3(d0Var), (e) d3, c);
                A a3 = i2.f;
                return (booleanValue || i2.g.booleanValue()) ? new i(a2, a3) : e0.b(a2, a3);
            }
            throw new IllegalStateException(("For some reason declaration for upper bound is not a class " + "but \"" + d3 + "\" while for lower it's \"" + d2 + '\"').toString());
        } else {
            throw new IllegalStateException(("Unexpected declaration kind: " + d2).toString());
        }
    }
}
