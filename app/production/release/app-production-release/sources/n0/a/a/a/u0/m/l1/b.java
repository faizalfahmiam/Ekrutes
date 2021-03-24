package n0.a.a.a.u0.m.l1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import m0.k.a.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.j.s.o;
import n0.a.a.a.u0.m.b0;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.d1;
import n0.a.a.a.u0.m.e0;
import n0.a.a.a.u0.m.g;
import n0.a.a.a.u0.m.i1;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.l1.f;
import n0.a.a.a.u0.m.l1.l;
import n0.a.a.a.u0.m.n1.d;
import n0.a.a.a.u0.m.n1.e;
import n0.a.a.a.u0.m.n1.h;
import n0.a.a.a.u0.m.n1.j;
import n0.a.a.a.u0.m.n1.k;
import n0.a.a.a.u0.m.n1.n;
import n0.a.a.a.u0.m.o1.c;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.m.x0;
import n0.a.a.a.u0.m.y0;
import n0.q;
import n0.z.c.i;
import n0.z.c.u;

public class b extends g implements c {
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final f h;

    public b(boolean z, boolean z2, boolean z3, f fVar, int i) {
        z2 = (i & 2) != 0 ? true : z2;
        z3 = (i & 4) != 0 ? true : z3;
        fVar = (i & 8) != 0 ? f.a.a : fVar;
        if (fVar != null) {
            this.e = z;
            this.f = z2;
            this.g = z3;
            this.h = fVar;
            return;
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.e1
    public n0.a.a.a.u0.m.n1.f A(n0.a.a.a.u0.m.n1.f fVar) {
        return a.g2(this, fVar);
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public n0.a.a.a.u0.m.n1.g B(e eVar) {
        return a.d2(eVar);
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public boolean C(n0.a.a.a.u0.m.n1.g gVar) {
        return a.O1(gVar);
    }

    @Override // n0.a.a.a.u0.m.g
    public boolean E(j jVar, j jVar2) {
        if (jVar == null) {
            i.f("a");
            throw null;
        } else if (jVar2 == null) {
            i.f("b");
            throw null;
        } else if (!(jVar instanceof v0)) {
            throw new IllegalArgumentException(a.h(jVar).toString());
        } else if (jVar2 instanceof v0) {
            v0 v0Var = (v0) jVar;
            v0 v0Var2 = (v0) jVar2;
            if (v0Var instanceof o) {
                return ((o) v0Var).g(v0Var2);
            }
            return v0Var2 instanceof o ? ((o) v0Var2).g(v0Var) : i.a(v0Var, v0Var2);
        } else {
            throw new IllegalArgumentException(a.h(jVar2).toString());
        }
    }

    @Override // n0.a.a.a.u0.m.g
    public List<n0.a.a.a.u0.m.n1.g> G(n0.a.a.a.u0.m.n1.g gVar, j jVar) {
        if (gVar == null) {
            i.f("$this$fastCorrespondingSupertypes");
            throw null;
        } else if (jVar != null) {
            return null;
        } else {
            i.f("constructor");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.m.g
    public n0.a.a.a.u0.m.n1.i H(h hVar, int i) {
        return a.n0(this, hVar, i);
    }

    @Override // n0.a.a.a.u0.m.g
    public n0.a.a.a.u0.m.n1.i I(n0.a.a.a.u0.m.n1.g gVar, int i) {
        if (gVar != null) {
            return a.t0(this, gVar, i);
        }
        i.f("$this$getArgumentOrNull");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.g
    public boolean J(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.h1(this, fVar);
        }
        i.f("$this$hasFlexibleNullability");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.g
    public boolean L(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar != null) {
            return X(d(gVar));
        }
        i.f("$this$isClassType");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.g
    public boolean M(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.v1(this, fVar);
        }
        i.f("$this$isDefinitelyNotNullType");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.g
    public boolean N(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.x1(this, fVar);
        }
        i.f("$this$isDynamic");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.g
    public boolean O() {
        return this.e;
    }

    @Override // n0.a.a.a.u0.m.g
    public boolean P(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar != null) {
            return Z(d(gVar));
        }
        i.f("$this$isIntegerLiteralType");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.g
    public n0.a.a.a.u0.m.n1.f Q(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar == null) {
            i.f("type");
            throw null;
        } else if (fVar instanceof d0) {
            Objects.requireNonNull(l.b);
            return l.a.a.f(((d0) fVar).Z0());
        } else {
            throw new IllegalArgumentException(a.h(fVar).toString());
        }
    }

    @Override // n0.a.a.a.u0.m.g
    public n0.a.a.a.u0.m.n1.f R(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar instanceof d0) {
            return this.h.g((d0) fVar);
        }
        throw new IllegalArgumentException(a.h(fVar).toString());
    }

    @Override // n0.a.a.a.u0.m.g
    public g.a S(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar instanceof k0) {
            return new a(this, x0.b.a((d0) gVar).c());
        }
        throw new IllegalArgumentException(a.h(gVar).toString());
    }

    public h T(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar == null) {
            i.f("$this$asArgumentList");
            throw null;
        } else if (gVar instanceof k0) {
            return (h) gVar;
        } else {
            throw new IllegalArgumentException(m0.b.a.a.a.n(gVar, m0.b.a.a.a.y("ClassicTypeSystemContext couldn't handle: ", gVar, ", ")).toString());
        }
    }

    public n0.a.a.a.u0.m.n1.g U(n0.a.a.a.u0.m.n1.g gVar, n0.a.a.a.u0.m.n1.b bVar) {
        boolean z;
        if (gVar instanceof k0) {
            k0 k0Var = (k0) gVar;
            j1 j1Var = j1.INVARIANT;
            if (k0Var.V0().size() != k0Var.W0().f().size()) {
                return null;
            }
            List<y0> V0 = k0Var.V0();
            boolean z2 = true;
            if (!(V0 instanceof Collection) || !V0.isEmpty()) {
                Iterator<T> it = V0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (it.next().c() == j1Var) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (!z) {
                        z2 = false;
                        break;
                    }
                }
            }
            if (z2) {
                return null;
            }
            List<r0> f2 = k0Var.W0().f();
            i.b(f2, "type.constructor.parameters");
            List d0 = n0.v.f.d0(V0, f2);
            ArrayList arrayList = new ArrayList(a.A(d0, 10));
            Iterator it2 = ((ArrayList) d0).iterator();
            while (it2.hasNext()) {
                n0.l lVar = (n0.l) it2.next();
                A a = lVar.f;
                B b = lVar.g;
                if (a.c() != j1Var) {
                    i1 Z0 = (a.d() || a.c() != j1.IN_VARIANCE) ? null : a.b().Z0();
                    i.b(b, "parameter");
                    j jVar = new j(a, null, null, b, 6);
                    Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
                    a = (A) c.i(new h(bVar, jVar, Z0, h.a.a, false));
                }
                arrayList.add(a);
            }
            d1 c = x0.b.b(k0Var.W0(), arrayList).c();
            int size = V0.size();
            for (int i = 0; i < size; i++) {
                y0 y0Var = V0.get(i);
                y0 y0Var2 = (y0) arrayList.get(i);
                if (y0Var.c() != j1Var) {
                    r0 r0Var = k0Var.W0().f().get(i);
                    i.b(r0Var, "type.constructor.parameters[index]");
                    List<d0> upperBounds = r0Var.getUpperBounds();
                    i.b(upperBounds, "type.constructor.parameters[index].upperBounds");
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it3 = upperBounds.iterator();
                    while (it3.hasNext()) {
                        Objects.requireNonNull(l.b);
                        arrayList2.add(l.a.a.f(c.i(it3.next(), j1Var).Z0()));
                    }
                    if (!y0Var.d() && y0Var.c() == j1.OUT_VARIANCE) {
                        Objects.requireNonNull(l.b);
                        arrayList2.add(l.a.a.f(y0Var.b().Z0()));
                    }
                    d0 b2 = y0Var2.b();
                    if (b2 != null) {
                        j jVar2 = ((h) b2).h;
                        n0.z.b.a<? extends List<? extends i1>> aVar = jVar2.c;
                        jVar2.c = new k(arrayList2);
                    } else {
                        throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                    }
                }
            }
            return e0.e(k0Var.r(), k0Var.W0(), arrayList, k0Var.X0(), null);
        }
        throw new IllegalArgumentException(m0.b.a.a.a.n(gVar, m0.b.a.a.a.y("ClassicTypeSystemContext couldn't handle: ", gVar, ", ")).toString());
    }

    public k V(j jVar, int i) {
        r0 r0Var = ((v0) jVar).f().get(i);
        i.b(r0Var, "this.parameters[index]");
        return r0Var;
    }

    public n W(k kVar) {
        if (kVar instanceof r0) {
            j1 l0 = ((r0) kVar).l0();
            i.b(l0, "this.variance");
            return a.J(l0);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + u.a(kVar.getClass())).toString());
    }

    public boolean X(j jVar) {
        if (jVar != null) {
            return a.u1(jVar);
        }
        i.f("$this$isClassTypeConstructor");
        throw null;
    }

    public boolean Y(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar == null) {
            i.f("$this$isError");
            throw null;
        } else if (fVar instanceof d0) {
            return a.A1((d0) fVar);
        } else {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + fVar + ", " + u.a(fVar.getClass())).toString());
        }
    }

    public boolean Z(j jVar) {
        if (jVar != null) {
            return a.H1(jVar);
        }
        i.f("$this$isIntegerLiteralTypeConstructor");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.l, n0.a.a.a.u0.m.l1.c
    public n0.a.a.a.u0.m.n1.g a(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.s(fVar);
        }
        i.f("$this$asSimpleType");
        throw null;
    }

    public boolean a0(j jVar) {
        if (jVar == null) {
            i.f("$this$isIntersection");
            throw null;
        } else if (jVar instanceof v0) {
            return jVar instanceof b0;
        } else {
            throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
        }
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public boolean b(j jVar, j jVar2) {
        if (jVar == null) {
            i.f("c1");
            throw null;
        } else if (jVar2 != null) {
            return a.z1(jVar, jVar2);
        } else {
            i.f("c2");
            throw null;
        }
    }

    public boolean b0(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.L1(this, fVar);
        }
        i.f("$this$isNothing");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public int c(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.l(fVar);
        }
        i.f("$this$argumentsCount");
        throw null;
    }

    public boolean c0(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar == null) {
            i.f("$this$isStubType");
            throw null;
        } else if (gVar instanceof k0) {
            return false;
        } else {
            throw new IllegalArgumentException(m0.b.a.a.a.n(gVar, m0.b.a.a.a.y("ClassicTypeSystemContext couldn't handle: ", gVar, ", ")).toString());
        }
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public j d(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar != null) {
            return a.e3(gVar);
        }
        i.f("$this$typeConstructor");
        throw null;
    }

    public boolean d0() {
        return this.f;
    }

    @Override // n0.a.a.a.u0.m.n1.l, n0.a.a.a.u0.m.g
    public n0.a.a.a.u0.m.n1.g e(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.i3(this, fVar);
        }
        i.f("$this$upperBoundIfFlexible");
        throw null;
    }

    public int e0(j jVar) {
        if (jVar == null) {
            i.f("$this$parametersCount");
            throw null;
        } else if (jVar instanceof v0) {
            return ((v0) jVar).f().size();
        } else {
            throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
        }
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public boolean f(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar != null) {
            return a.K1(gVar);
        }
        i.f("$this$isMarkedNullable");
        throw null;
    }

    public int f0(n0.a.a.a.u0.m.n1.h hVar) {
        return a.M2(this, hVar);
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public n0.a.a.a.u0.m.n1.g g(n0.a.a.a.u0.m.n1.g gVar, boolean z) {
        if (gVar != null) {
            return a.k3(gVar, z);
        }
        i.f("$this$withNullability");
        throw null;
    }

    public Collection<n0.a.a.a.u0.m.n1.f> g0(j jVar) {
        if (jVar == null) {
            i.f("$this$supertypes");
            throw null;
        } else if (jVar instanceof v0) {
            Collection<d0> e2 = ((v0) jVar).e();
            i.b(e2, "this.supertypes");
            return e2;
        } else {
            throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
        }
    }

    @Override // n0.a.a.a.u0.m.e1
    public boolean h(j jVar) {
        if (jVar != null) {
            return a.F1(jVar);
        }
        i.f("$this$isInlineClass");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.e1
    public n0.a.a.a.u0.m.n1.f i(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.X0(fVar);
        }
        i.f("$this$getSubstitutedUnderlyingType");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.e1
    public n0.a.a.a.u0.m.n1.f j(k kVar) {
        return a.W0(kVar);
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public n0.a.a.a.u0.m.n1.g k(e eVar) {
        return a.h3(eVar);
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public boolean l(j jVar) {
        if (jVar != null) {
            return a.M1(jVar);
        }
        i.f("$this$isNothingConstructor");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public n0.a.a.a.u0.m.n1.i m(n0.a.a.a.u0.m.n1.f fVar, int i) {
        if (fVar != null) {
            return a.s0(fVar, i);
        }
        i.f("$this$getArgument");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.l, n0.a.a.a.u0.m.g
    public n0.a.a.a.u0.m.n1.g n(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.e2(this, fVar);
        }
        i.f("$this$lowerBoundIfFlexible");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.l, n0.a.a.a.u0.m.g
    public j o(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.f3(this, fVar);
        }
        i.f("$this$typeConstructor");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public n p(n0.a.a.a.u0.m.n1.i iVar) {
        if (iVar != null) {
            return a.c1(iVar);
        }
        i.f("$this$getVariance");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.e1
    public boolean q(n0.a.a.a.u0.m.n1.f fVar, n0.a.a.a.u0.f.b bVar) {
        return a.g1(fVar, bVar);
    }

    @Override // n0.a.a.a.u0.m.e1
    public boolean r(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.J1(this, fVar);
        }
        i.f("$this$isMarkedNullable");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public boolean s(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.N1(fVar);
        }
        i.f("$this$isNullableType");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.e1
    public k t(j jVar) {
        if (jVar != null) {
            return a.Z0(jVar);
        }
        i.f("$this$getTypeParameterClassifier");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public boolean u(n0.a.a.a.u0.m.n1.i iVar) {
        if (iVar != null) {
            return a.P1(iVar);
        }
        i.f("$this$isStarProjection");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public e v(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar != null) {
            return a.p(fVar);
        }
        i.f("$this$asFlexibleType");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public n0.a.a.a.u0.m.n1.c w(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar != null) {
            return a.m(gVar);
        }
        i.f("$this$asDefinitelyNotNullType");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.m
    public boolean x(n0.a.a.a.u0.m.n1.g gVar, n0.a.a.a.u0.m.n1.g gVar2) {
        if (gVar == null) {
            i.f("a");
            throw null;
        } else if (gVar2 != null) {
            return a.l1(gVar, gVar2);
        } else {
            i.f("b");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public n0.a.a.a.u0.m.n1.f y(n0.a.a.a.u0.m.n1.i iVar) {
        if (iVar != null) {
            return a.Y0(iVar);
        }
        i.f("$this$getType");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.n1.l
    public d z(e eVar) {
        return a.n(eVar);
    }
}
