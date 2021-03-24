package n0.a.a.a.u0.d.a.b0.n;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.c1.h0;
import n0.a.a.a.u0.b.c1.j;
import n0.a.a.a.u0.b.c1.o0;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.g0;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.d.a.b0.n.k;
import n0.a.a.a.u0.d.a.d0.k;
import n0.a.a.a.u0.d.a.d0.n;
import n0.a.a.a.u0.d.a.d0.q;
import n0.a.a.a.u0.d.a.d0.v;
import n0.a.a.a.u0.d.a.d0.w;
import n0.a.a.a.u0.d.a.n;
import n0.a.a.a.u0.d.a.r;
import n0.a.a.a.u0.d.a.t;
import n0.a.a.a.u0.d.a.z.g;
import n0.a.a.a.u0.d.a.z.k;
import n0.a.a.a.u0.j.l;
import n0.a.a.a.u0.k.b.p;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.f1;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.o.m;
import n0.z.b.l;
import n0.z.c.u;

public final class g extends k {
    public final n0.a.a.a.u0.l.g<List<n0.a.a.a.u0.b.d>> m;
    public final n0.a.a.a.u0.l.g<Set<n0.a.a.a.u0.f.d>> n;
    public final n0.a.a.a.u0.l.g<Map<n0.a.a.a.u0.f.d, n>> o;
    public final n0.a.a.a.u0.l.e<n0.a.a.a.u0.f.d, j> p;
    public final n0.a.a.a.u0.b.e q;
    public final n0.a.a.a.u0.d.a.d0.g r;
    public final boolean s;

    public static final /* synthetic */ class a extends n0.z.c.h implements l<n0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public a(g gVar) {
            super(1, gVar);
        }

        @Override // n0.a.b, n0.z.c.b
        public final String d() {
            return "searchMethodsByNameWithoutBuiltinMagic";
        }

        @Override // n0.z.c.b
        public final n0.a.e f() {
            return u.a(g.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public Collection<? extends l0> i(n0.a.a.a.u0.f.d dVar) {
            n0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                return g.t((g) this.g, dVar2);
            }
            n0.z.c.i.f("p1");
            throw null;
        }

        @Override // n0.z.c.b
        public final String j() {
            return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }
    }

    public static final /* synthetic */ class b extends n0.z.c.h implements l<n0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public b(g gVar) {
            super(1, gVar);
        }

        @Override // n0.a.b, n0.z.c.b
        public final String d() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic";
        }

        @Override // n0.z.c.b
        public final n0.a.e f() {
            return u.a(g.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public Collection<? extends l0> i(n0.a.a.a.u0.f.d dVar) {
            n0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                return g.u((g) this.g, dVar2);
            }
            n0.z.c.i.f("p1");
            throw null;
        }

        @Override // n0.z.c.b
        public final String j() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }
    }

    public static final class c extends n0.z.c.j implements l<n0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public final /* synthetic */ g g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(g gVar) {
            super(1);
            this.g = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public Collection<? extends l0> i(n0.a.a.a.u0.f.d dVar) {
            n0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                return g.t(this.g, dVar2);
            }
            n0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class d extends n0.z.c.j implements l<n0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public final /* synthetic */ g g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(g gVar) {
            super(1);
            this.g = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public Collection<? extends l0> i(n0.a.a.a.u0.f.d dVar) {
            n0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                return g.u(this.g, dVar2);
            }
            n0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class e extends n0.z.c.j implements n0.z.b.a<List<? extends n0.a.a.a.u0.b.d>> {
        public final /* synthetic */ g g;
        public final /* synthetic */ n0.a.a.a.u0.d.a.b0.h h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(g gVar, n0.a.a.a.u0.d.a.b0.h hVar) {
            super(0);
            this.g = gVar;
            this.h = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public List<? extends n0.a.a.a.u0.b.d> invoke() {
            List<w0> list;
            n0.a.a.a.u0.d.a.a0.c cVar;
            ArrayList arrayList;
            ArrayList arrayList2;
            n0.a.a.a.u0.d.a.b0.o.a aVar;
            n0.l lVar;
            Collection<k> n = this.g.r.n();
            ArrayList arrayList3 = new ArrayList(n.size());
            Iterator<k> it = n.iterator();
            while (true) {
                n0.a.a.a.u0.d.a.a0.c cVar2 = null;
                if (it.hasNext()) {
                    k next = it.next();
                    g gVar = this.g;
                    n0.a.a.a.u0.b.e eVar = gVar.q;
                    n0.a.a.a.u0.d.a.a0.c f1 = n0.a.a.a.u0.d.a.a0.c.f1(eVar, m0.k.a.a.z2(gVar.j, next), false, gVar.j.c.j.a(next));
                    n0.z.c.i.b(f1, "JavaClassConstructorDesc…ce(constructor)\n        )");
                    n0.a.a.a.u0.d.a.b0.h x = m0.k.a.a.x(gVar.j, f1, next, eVar.z().size());
                    k.b s = gVar.s(x, f1, next.j());
                    List<r0> z = eVar.z();
                    n0.z.c.i.b(z, "classDescriptor.declaredTypeParameters");
                    List<w> A = next.A();
                    ArrayList arrayList4 = new ArrayList(m0.k.a.a.A(A, 10));
                    Iterator<T> it2 = A.iterator();
                    while (it2.hasNext()) {
                        r0 a = x.d.a(it2.next());
                        if (a != null) {
                            arrayList4.add(a);
                        } else {
                            n0.z.c.i.e();
                            throw null;
                        }
                    }
                    f1.e1(s.a, next.h(), n0.v.f.I(z, arrayList4));
                    f1.Y0(false);
                    f1.Z0(s.b);
                    f1.a1(eVar.p());
                    Objects.requireNonNull((g.a) x.c.g);
                    arrayList3.add(f1);
                } else {
                    n0.a.a.a.u0.d.a.b0.h hVar = this.h;
                    n0.a.a.a.u0.d.a.e0.l lVar2 = hVar.c.r;
                    boolean isEmpty = arrayList3.isEmpty();
                    Collection collection = arrayList3;
                    if (isEmpty) {
                        g gVar2 = this.g;
                        boolean C = gVar2.r.C();
                        if (!gVar2.r.E() || C) {
                            n0.a.a.a.u0.b.e eVar2 = gVar2.q;
                            Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
                            n0.a.a.a.u0.d.a.a0.c f12 = n0.a.a.a.u0.d.a.a0.c.f1(eVar2, h.a.a, true, gVar2.j.c.j.a(gVar2.r));
                            n0.z.c.i.b(f12, "JavaClassConstructorDesc….source(jClass)\n        )");
                            if (C) {
                                Collection<q> L = gVar2.r.L();
                                ArrayList arrayList5 = new ArrayList(L.size());
                                n0.a.a.a.u0.d.a.b0.o.a c = n0.a.a.a.u0.d.a.b0.o.g.c(n0.a.a.a.u0.d.a.z.l.COMMON, true, null, 2);
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                for (T t : L) {
                                    if (n0.z.c.i.a(t.d(), t.b)) {
                                        arrayList6.add(t);
                                    } else {
                                        arrayList7.add(t);
                                    }
                                }
                                arrayList6.size();
                                q qVar = (q) n0.v.f.q(arrayList6);
                                if (qVar != null) {
                                    v i = qVar.i();
                                    if (i instanceof n0.a.a.a.u0.d.a.d0.f) {
                                        n0.a.a.a.u0.d.a.d0.f fVar = (n0.a.a.a.u0.d.a.d0.f) i;
                                        lVar = new n0.l(gVar2.j.b.c(fVar, c, true), gVar2.j.b.d(fVar.t(), c));
                                    } else {
                                        lVar = new n0.l(gVar2.j.b.d(i, c), null);
                                    }
                                    arrayList2 = arrayList7;
                                    aVar = c;
                                    arrayList = arrayList5;
                                    cVar = f12;
                                    gVar2.v(arrayList5, f12, 0, qVar, lVar.f, lVar.g);
                                } else {
                                    arrayList2 = arrayList7;
                                    aVar = c;
                                    arrayList = arrayList5;
                                    cVar = f12;
                                }
                                int i2 = qVar != null ? 1 : 0;
                                Iterator it3 = arrayList2.iterator();
                                int i3 = 0;
                                while (it3.hasNext()) {
                                    q qVar2 = (q) it3.next();
                                    gVar2.v(arrayList, cVar, i3 + i2, qVar2, gVar2.j.b.d(qVar2.i(), aVar), null);
                                    i3++;
                                }
                                list = arrayList;
                            } else {
                                cVar = f12;
                                list = Collections.emptyList();
                            }
                            cVar.Z0(false);
                            z0 h2 = eVar2.h();
                            n0.z.c.i.b(h2, "classDescriptor.visibility");
                            if (n0.z.c.i.a(h2, r.b)) {
                                h2 = r.c;
                                n0.z.c.i.b(h2, "JavaVisibilities.PROTECTED_AND_PACKAGE");
                            }
                            cVar.d1(list, h2);
                            cVar.Y0(true);
                            cVar.a1(eVar2.p());
                            n0.a.a.a.u0.d.a.z.g gVar3 = gVar2.j.c.g;
                            n0.a.a.a.u0.d.a.d0.g gVar4 = gVar2.r;
                            Objects.requireNonNull((g.a) gVar3);
                            if (gVar4 != null) {
                                cVar2 = cVar;
                            } else {
                                g.a.a(3);
                                throw null;
                            }
                        }
                        collection = n0.v.f.C(cVar2);
                    }
                    return n0.v.f.V(lVar2.a(hVar, collection == 1 ? 1 : 0));
                }
            }
        }
    }

    public static final class f extends n0.z.c.j implements n0.z.b.a<Map<n0.a.a.a.u0.f.d, ? extends n>> {
        public final /* synthetic */ g g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(g gVar) {
            super(0);
            this.g = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public Map<n0.a.a.a.u0.f.d, ? extends n> invoke() {
            Collection<n> u = this.g.r.u();
            ArrayList arrayList = new ArrayList();
            for (T t : u) {
                if (t.y()) {
                    arrayList.add(t);
                }
            }
            int h2 = m0.k.a.a.h2(m0.k.a.a.A(arrayList, 10));
            if (h2 < 16) {
                h2 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(h2);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                linkedHashMap.put(((n) next).d(), next);
            }
            return linkedHashMap;
        }
    }

    /* renamed from: n0.a.a.a.u0.d.a.b0.n.g$g  reason: collision with other inner class name */
    public static final class C0134g extends n0.z.c.j implements l<n0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public final /* synthetic */ g g;
        public final /* synthetic */ l0 h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0134g(g gVar, l0 l0Var) {
            super(1);
            this.g = gVar;
            this.h = l0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public Collection<? extends l0> i(n0.a.a.a.u0.f.d dVar) {
            n0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                return n0.z.c.i.a(this.h.d(), dVar2) ? m0.k.a.a.c2(this.h) : n0.v.f.I(g.t(this.g, dVar2), g.u(this.g, dVar2));
            }
            n0.z.c.i.f("accessorName");
            throw null;
        }
    }

    public static final class h extends n0.z.c.j implements n0.z.b.a<Set<? extends n0.a.a.a.u0.f.d>> {
        public final /* synthetic */ g g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(g gVar) {
            super(0);
            this.g = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public Set<? extends n0.a.a.a.u0.f.d> invoke() {
            return n0.v.f.b0(this.g.r.I());
        }
    }

    public static final class i extends n0.z.c.j implements l<n0.a.a.a.u0.f.d, j> {
        public final /* synthetic */ g g;
        public final /* synthetic */ n0.a.a.a.u0.d.a.b0.h h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(g gVar, n0.a.a.a.u0.d.a.b0.h hVar) {
            super(1);
            this.g = gVar;
            this.h = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public j i(n0.a.a.a.u0.f.d dVar) {
            n0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 == null) {
                n0.z.c.i.f("name");
                throw null;
            } else if (!((Set) this.g.n.invoke()).contains(dVar2)) {
                n nVar = (n) ((Map) this.g.o.invoke()).get(dVar2);
                if (nVar == null) {
                    return null;
                }
                n0.a.a.a.u0.l.g a = this.h.c.a.a(new h(this));
                n0.a.a.a.u0.d.a.b0.h hVar = this.h;
                return n0.a.a.a.u0.b.c1.q.J0(hVar.c.a, this.g.q, dVar2, a, m0.k.a.a.z2(hVar, nVar), this.h.c.j.a(nVar));
            } else {
                n0.a.a.a.u0.d.a.n nVar2 = this.h.c.b;
                n0.a.a.a.u0.f.a g2 = n0.a.a.a.u0.j.u.b.g(this.g.q);
                if (g2 != null) {
                    n0.a.a.a.u0.f.a d = g2.d(dVar2);
                    n0.z.c.i.b(d, "ownerDescriptor.classId!…createNestedClassId(name)");
                    n0.a.a.a.u0.d.a.d0.g b = nVar2.b(new n.a(d, null, this.g.r, 2));
                    if (b == null) {
                        return null;
                    }
                    e eVar = new e(this.h, this.g.q, b, null);
                    this.h.c.s.a(eVar);
                    return eVar;
                }
                n0.z.c.i.e();
                throw null;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(n0.a.a.a.u0.d.a.b0.h hVar, n0.a.a.a.u0.b.e eVar, n0.a.a.a.u0.d.a.d0.g gVar, boolean z, g gVar2) {
        super(hVar, gVar2);
        if (hVar == null) {
            n0.z.c.i.f("c");
            throw null;
        } else if (eVar == null) {
            n0.z.c.i.f("ownerDescriptor");
            throw null;
        } else if (gVar != null) {
            this.q = eVar;
            this.r = gVar;
            this.s = z;
            this.m = hVar.c.a.a(new e(this, hVar));
            this.n = hVar.c.a.a(new h(this));
            this.o = hVar.c.a.a(new f(this));
            this.p = hVar.c.a.h(new i(this, hVar));
        } else {
            n0.z.c.i.f("jClass");
            throw null;
        }
    }

    public static final Collection t(g gVar, n0.a.a.a.u0.f.d dVar) {
        Collection<q> d2 = ((b) gVar.c.invoke()).d(dVar);
        ArrayList arrayList = new ArrayList(m0.k.a.a.A(d2, 10));
        Iterator<T> it = d2.iterator();
        while (it.hasNext()) {
            arrayList.add(gVar.r(it.next()));
        }
        return arrayList;
    }

    public static final Collection u(g gVar, n0.a.a.a.u0.f.d dVar) {
        Set<l0> J = gVar.J(dVar);
        ArrayList arrayList = new ArrayList();
        for (T t : J) {
            T t2 = t;
            if (!(m0.k.a.a.c0(t2) || n0.a.a.a.u0.d.a.e.a(t2) != null)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public final l0 A(l0 l0Var, n0.a.a.a.u0.b.a aVar, Collection<? extends l0> collection) {
        boolean z;
        boolean z2 = false;
        if (!(collection instanceof Collection) || !collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                T next = it.next();
                if (!(!n0.z.c.i.a(l0Var, next)) || next.E() != null || !E(next, aVar)) {
                    z = false;
                    continue;
                } else {
                    z = true;
                    continue;
                }
                if (z) {
                    break;
                }
            }
        }
        z2 = true;
        if (z2) {
            return l0Var;
        }
        s g = l0Var.w().m().g();
        if (g != null) {
            return (l0) g;
        }
        n0.z.c.i.e();
        throw null;
    }

    public final l0 B(l0 l0Var, n0.a.a.a.u0.f.d dVar) {
        s.a<? extends l0> w = l0Var.w();
        w.t(dVar);
        w.x();
        w.q();
        s g = w.g();
        if (g != null) {
            return (l0) g;
        }
        n0.z.c.i.e();
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0048  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final n0.a.a.a.u0.b.l0 C(n0.a.a.a.u0.b.l0 r6) {
        /*
        // Method dump skipped, instructions count: 130
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.a.b0.n.g.C(n0.a.a.a.u0.b.l0):n0.a.a.a.u0.b.l0");
    }

    public final boolean D(f0 f0Var, l<? super n0.a.a.a.u0.f.d, ? extends Collection<? extends l0>> lVar) {
        if (m0.k.a.a.I1(f0Var)) {
            return false;
        }
        l0 H = H(f0Var, lVar);
        l0 I = I(f0Var, lVar);
        if (H == null) {
            return false;
        }
        if (!f0Var.O()) {
            return true;
        }
        return I != null && I.m() == H.m();
    }

    public final boolean E(n0.a.a.a.u0.b.a aVar, n0.a.a.a.u0.b.a aVar2) {
        l.d n2 = n0.a.a.a.u0.j.l.d.n(aVar2, aVar, true);
        n0.z.c.i.b(n2, "OverridingUtil.DEFAULT.i…erDescriptor, this, true)");
        l.d.a c2 = n2.c();
        n0.z.c.i.b(c2, "OverridingUtil.DEFAULT.i…iptor, this, true).result");
        return c2 == l.d.a.OVERRIDABLE && !n0.a.a.a.u0.d.a.q.c(aVar2, aVar);
    }

    public final boolean F(l0 l0Var, s sVar) {
        n0.a.a.a.u0.d.a.d dVar = n0.a.a.a.u0.d.a.d.f;
        if (l0Var != null) {
            if (n0.z.c.i.a(l0Var.d().j(), "removeAt") && n0.z.c.i.a(m0.k.a.a.G(l0Var), n0.a.a.a.u0.d.a.d.a.b)) {
                sVar = sVar.a();
            }
            n0.z.c.i.b(sVar, "if (superDescriptor.isRe…iginal else subDescriptor");
            return E(sVar, l0Var);
        }
        n0.z.c.i.f("$this$isRemoveAtByIndex");
        throw null;
    }

    public final l0 G(f0 f0Var, String str, n0.z.b.l<? super n0.a.a.a.u0.f.d, ? extends Collection<? extends l0>> lVar) {
        l0 l0Var;
        n0.a.a.a.u0.f.d n2 = n0.a.a.a.u0.f.d.n(str);
        n0.z.c.i.b(n2, "Name.identifier(getterName)");
        Iterator it = ((Iterable) lVar.i(n2)).iterator();
        do {
            l0Var = null;
            if (!it.hasNext()) {
                break;
            }
            l0 l0Var2 = (l0) it.next();
            if (l0Var2.j().size() == 0) {
                n0.a.a.a.u0.m.l1.d dVar = n0.a.a.a.u0.m.l1.d.a;
                d0 i2 = l0Var2.i();
                if (i2 != null ? dVar.d(i2, f0Var.b()) : false) {
                    l0Var = l0Var2;
                    continue;
                } else {
                    continue;
                }
            }
        } while (l0Var == null);
        return l0Var;
    }

    public final l0 H(f0 f0Var, n0.z.b.l<? super n0.a.a.a.u0.f.d, ? extends Collection<? extends l0>> lVar) {
        g0 q2 = f0Var.q();
        String str = null;
        g0 g0Var = q2 != null ? (g0) m0.k.a.a.R0(q2) : null;
        if (g0Var != null) {
            str = n0.a.a.a.u0.d.a.g.e.a(g0Var);
        }
        if (str != null && !m0.k.a.a.i1(this.q, g0Var)) {
            return G(f0Var, str, lVar);
        }
        String b2 = n0.a.a.a.u0.d.a.s.b(f0Var.d().j());
        n0.z.c.i.b(b2, "JvmAbi.getterName(name.asString())");
        return G(f0Var, b2, lVar);
    }

    public final l0 I(f0 f0Var, n0.z.b.l<? super n0.a.a.a.u0.f.d, ? extends Collection<? extends l0>> lVar) {
        l0 l0Var;
        d0 i2;
        n0.a.a.a.u0.f.d n2 = n0.a.a.a.u0.f.d.n(n0.a.a.a.u0.d.a.s.c(f0Var.d().j()));
        n0.z.c.i.b(n2, "Name.identifier(JvmAbi.s…terName(name.asString()))");
        Iterator it = ((Iterable) lVar.i(n2)).iterator();
        do {
            l0Var = null;
            if (!it.hasNext()) {
                break;
            }
            l0 l0Var2 = (l0) it.next();
            if (l0Var2.j().size() == 1 && (i2 = l0Var2.i()) != null && n0.a.a.a.u0.a.g.O(i2)) {
                n0.a.a.a.u0.m.l1.d dVar = n0.a.a.a.u0.m.l1.d.a;
                List<w0> j = l0Var2.j();
                n0.z.c.i.b(j, "descriptor.valueParameters");
                Object O = n0.v.f.O(j);
                n0.z.c.i.b(O, "descriptor.valueParameters.single()");
                if (dVar.b(((w0) O).b(), f0Var.b())) {
                    l0Var = l0Var2;
                    continue;
                } else {
                    continue;
                }
            }
        } while (l0Var == null);
        return l0Var;
    }

    public final Set<l0> J(n0.a.a.a.u0.f.d dVar) {
        Collection<d0> z = z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = z.iterator();
        while (it.hasNext()) {
            n0.v.f.b(linkedHashSet, it.next().y().a(dVar, n0.a.a.a.u0.c.a.d.k));
        }
        return linkedHashSet;
    }

    public final Set<f0> K(n0.a.a.a.u0.f.d dVar) {
        Collection<d0> z = z();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = z.iterator();
        while (it.hasNext()) {
            Collection<? extends f0> d2 = it.next().y().d(dVar, n0.a.a.a.u0.c.a.d.k);
            ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(d2, 10));
            Iterator<T> it2 = d2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next());
            }
            n0.v.f.b(arrayList, arrayList2);
        }
        return n0.v.f.b0(arrayList);
    }

    public final boolean L(l0 l0Var, s sVar) {
        String F = m0.k.a.a.F(l0Var, false, false, 2);
        s a2 = sVar.a();
        n0.z.c.i.b(a2, "builtinWithErasedParameters.original");
        return n0.z.c.i.a(F, m0.k.a.a.F(a2, false, false, 2)) && !E(l0Var, sVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00be, code lost:
        if (r3.startsWith("set") == false) goto L_0x00c6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x00cb A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0154 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean M(n0.a.a.a.u0.b.l0 r11) {
        /*
        // Method dump skipped, instructions count: 502
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.a.b0.n.g.M(n0.a.a.a.u0.b.l0):boolean");
    }

    public void N(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
        m0.k.a.a.r2(this.j.c.n, bVar, this.q, dVar);
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k, n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Collection<l0> a(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            n0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            N(dVar, bVar);
            return super.a(dVar, bVar);
        } else {
            n0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.j.w.j
    public n0.a.a.a.u0.b.h b(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
        n0.a.a.a.u0.l.e<n0.a.a.a.u0.f.d, j> eVar;
        j i2;
        if (dVar == null) {
            n0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            N(dVar, bVar);
            g gVar = (g) this.k;
            return (gVar == null || (eVar = gVar.p) == null || (i2 = eVar.i(dVar)) == null) ? this.p.i(dVar) : i2;
        } else {
            n0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k, n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Collection<f0> d(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            n0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            N(dVar, bVar);
            return super.d(dVar, bVar);
        } else {
            n0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public Set<n0.a.a.a.u0.f.d> g(n0.a.a.a.u0.j.w.d dVar, n0.z.b.l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
        if (dVar != null) {
            return n0.v.f.K((Set) this.n.invoke(), ((Map) this.o.invoke()).keySet());
        }
        n0.z.c.i.f("kindFilter");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public Set h(n0.a.a.a.u0.j.w.d dVar, n0.z.b.l lVar) {
        if (dVar != null) {
            v0 l = this.q.l();
            n0.z.c.i.b(l, "ownerDescriptor.typeConstructor");
            Collection<d0> e2 = l.e();
            n0.z.c.i.b(e2, "ownerDescriptor.typeConstructor.supertypes");
            HashSet hashSet = new HashSet();
            Iterator<T> it = e2.iterator();
            while (it.hasNext()) {
                n0.v.f.b(hashSet, it.next().y().e());
            }
            hashSet.addAll(((b) this.c.invoke()).a());
            hashSet.addAll(g(dVar, lVar));
            return hashSet;
        }
        n0.z.c.i.f("kindFilter");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public b i() {
        return new a(this.r, f.g);
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public void k(Collection<l0> collection, n0.a.a.a.u0.f.d dVar) {
        boolean z;
        Set<l0> J = J(dVar);
        n0.a.a.a.u0.d.a.d dVar2 = n0.a.a.a.u0.d.a.d.f;
        if (!n0.a.a.a.u0.d.a.d.d.contains(dVar) && !n0.a.a.a.u0.d.a.e.g.b(dVar)) {
            if (!J.isEmpty()) {
                Iterator<T> it = J.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().q0()) {
                            z = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            z = true;
            if (z) {
                ArrayList arrayList = new ArrayList();
                for (T t : J) {
                    if (M(t)) {
                        arrayList.add(t);
                    }
                }
                w(collection, dVar, arrayList, false);
                return;
            }
        }
        Collection<l0> a2 = m.b.a();
        Collection<? extends l0> C2 = m0.k.a.a.C2(dVar, J, n0.v.l.f, this.q, p.a, this.j.c.u.a());
        n0.z.c.i.b(C2, "resolveOverridesForNonSt….overridingUtil\n        )");
        x(dVar, collection, C2, collection, new a(this));
        x(dVar, collection, C2, a2, new b(this));
        ArrayList arrayList2 = new ArrayList();
        for (T t2 : J) {
            if (M(t2)) {
                arrayList2.add(t2);
            }
        }
        w(collection, dVar, n0.v.f.I(arrayList2, a2), true);
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public void l(n0.a.a.a.u0.f.d dVar, Collection<f0> collection) {
        q qVar;
        if (this.r.C() && (qVar = (q) n0.v.f.P(((b) this.c.invoke()).d(dVar))) != null) {
            n0.a.a.a.u0.d.a.a0.g X0 = n0.a.a.a.u0.d.a.a0.g.X0(this.q, m0.k.a.a.z2(this.j, qVar), n0.a.a.a.u0.b.v.FINAL, qVar.h(), false, qVar.d(), this.j.c.j.a(qVar), false);
            n0.z.c.i.b(X0, "JavaPropertyDescriptor.c…inal = */ false\n        )");
            Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
            n0.a.a.a.u0.b.c1.g0 Q = m0.k.a.a.Q(X0, h.a.a);
            n0.z.c.i.b(Q, "DescriptorFactory.create…iptor, Annotations.EMPTY)");
            X0.A = Q;
            X0.B = null;
            X0.D = null;
            X0.E = null;
            d0 j = j(qVar, m0.k.a.a.x(this.j, X0, qVar, 0));
            X0.W0(j, n0.v.l.f, n(), null);
            Q.r = j;
            collection.add(X0);
        }
        Set<f0> K = K(dVar);
        if (!K.isEmpty()) {
            m a2 = m.b.a();
            y(K, collection, new c(this));
            y(K, a2, new d(this));
            Set K2 = n0.v.f.K(K, a2);
            n0.a.a.a.u0.b.e eVar = this.q;
            n0.a.a.a.u0.d.a.b0.c cVar = this.j.c;
            Collection<? extends f0> C2 = m0.k.a.a.C2(dVar, K2, collection, eVar, cVar.f, cVar.u.a());
            n0.z.c.i.b(C2, "resolveOverridesForNonSt…rridingUtil\n            )");
            collection.addAll(C2);
        }
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public Set<n0.a.a.a.u0.f.d> m(n0.a.a.a.u0.j.w.d dVar, n0.z.b.l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
        if (dVar == null) {
            n0.z.c.i.f("kindFilter");
            throw null;
        } else if (this.r.C()) {
            return e();
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet(((b) this.c.invoke()).c());
            v0 l = this.q.l();
            n0.z.c.i.b(l, "ownerDescriptor.typeConstructor");
            Collection<d0> e2 = l.e();
            n0.z.c.i.b(e2, "ownerDescriptor.typeConstructor.supertypes");
            Iterator<T> it = e2.iterator();
            while (it.hasNext()) {
                n0.v.f.b(linkedHashSet, it.next().y().f());
            }
            return linkedHashSet;
        }
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public i0 n() {
        n0.a.a.a.u0.b.e eVar = this.q;
        n0.a.a.a.u0.f.d dVar = n0.a.a.a.u0.j.g.a;
        if (eVar != null) {
            return eVar.U0();
        }
        n0.a.a.a.u0.j.g.a(0);
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public n0.a.a.a.u0.b.k o() {
        return this.q;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public boolean p(n0.a.a.a.u0.d.a.a0.f fVar) {
        if (this.r.C()) {
            return false;
        }
        return M(fVar);
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public k.a q(q qVar, List<? extends r0> list, d0 d0Var, List<? extends w0> list2) {
        if (list2 != null) {
            n0.a.a.a.u0.d.a.z.k kVar = this.j.c.e;
            n0.a.a.a.u0.b.e eVar = this.q;
            Objects.requireNonNull((k.a) kVar);
            if (eVar != null) {
                List emptyList = Collections.emptyList();
                if (emptyList != null) {
                    n0.z.c.i.b(d0Var, "propagated.returnType");
                    n0.z.c.i.b(list2, "propagated.valueParameters");
                    n0.z.c.i.b(list, "propagated.typeParameters");
                    n0.z.c.i.b(emptyList, "propagated.errors");
                    return new k.a(d0Var, null, list2, list, false, emptyList);
                }
                k.b.a(3);
                throw null;
            }
            k.a.a(1);
            throw null;
        }
        n0.z.c.i.f("valueParameters");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public String toString() {
        StringBuilder s2 = m0.b.a.a.a.s("Lazy Java member scope for ");
        s2.append(this.r.f());
        return s2.toString();
    }

    public final void v(List<w0> list, n0.a.a.a.u0.b.j jVar, int i2, q qVar, d0 d0Var, d0 d0Var2) {
        Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
        n0.a.a.a.u0.b.a1.h hVar = h.a.a;
        n0.a.a.a.u0.f.d d2 = qVar.d();
        d0 i3 = f1.i(d0Var);
        n0.z.c.i.b(i3, "TypeUtils.makeNotNullable(returnType)");
        list.add(new o0(jVar, null, i2, hVar, d2, i3, qVar.J(), false, false, d0Var2 != null ? f1.i(d0Var2) : null, this.j.c.j.a(qVar)));
    }

    public final void w(Collection<l0> collection, n0.a.a.a.u0.f.d dVar, Collection<? extends l0> collection2, boolean z) {
        n0.a.a.a.u0.b.e eVar = this.q;
        n0.a.a.a.u0.d.a.b0.c cVar = this.j.c;
        Collection<? extends l0> C2 = m0.k.a.a.C2(dVar, collection2, collection, eVar, cVar.f, cVar.u.a());
        n0.z.c.i.b(C2, "resolveOverridesForNonSt….overridingUtil\n        )");
        if (!z) {
            collection.addAll(C2);
            return;
        }
        List I = n0.v.f.I(collection, C2);
        ArrayList arrayList = new ArrayList(m0.k.a.a.A(C2, 10));
        for (l0 l0Var : C2) {
            l0 l0Var2 = (l0) m0.k.a.a.S0(l0Var);
            if (l0Var2 != null) {
                n0.z.c.i.b(l0Var, "resolvedOverride");
                l0Var = A(l0Var, l0Var2, I);
            }
            arrayList.add(l0Var);
        }
        collection.addAll(arrayList);
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x0111  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x(n0.a.a.a.u0.f.d r17, java.util.Collection<? extends n0.a.a.a.u0.b.l0> r18, java.util.Collection<? extends n0.a.a.a.u0.b.l0> r19, java.util.Collection<n0.a.a.a.u0.b.l0> r20, n0.z.b.l<? super n0.a.a.a.u0.f.d, ? extends java.util.Collection<? extends n0.a.a.a.u0.b.l0>> r21) {
        /*
        // Method dump skipped, instructions count: 328
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.a.b0.n.g.x(n0.a.a.a.u0.f.d, java.util.Collection, java.util.Collection, java.util.Collection, n0.z.b.l):void");
    }

    public final void y(Set<? extends f0> set, Collection<f0> collection, n0.z.b.l<? super n0.a.a.a.u0.f.d, ? extends Collection<? extends l0>> lVar) {
        l0 l0Var;
        h0 h0Var;
        for (f0 f0Var : set) {
            n0.a.a.a.u0.d.a.a0.e eVar = null;
            if (D(f0Var, lVar)) {
                l0 H = H(f0Var, lVar);
                if (H != null) {
                    if (f0Var.O()) {
                        l0Var = I(f0Var, lVar);
                        if (l0Var == null) {
                            n0.z.c.i.e();
                            throw null;
                        }
                    } else {
                        l0Var = null;
                    }
                    if (l0Var != null) {
                        l0Var.m();
                        H.m();
                    }
                    n0.a.a.a.u0.d.a.a0.e eVar2 = new n0.a.a.a.u0.d.a.a0.e(this.q, H, l0Var, f0Var);
                    d0 i2 = H.i();
                    if (i2 != null) {
                        eVar2.W0(i2, n0.v.l.f, n(), null);
                        n0.a.a.a.u0.b.c1.g0 W = m0.k.a.a.W(eVar2, H.r(), false, false, false, H.v());
                        W.q = H;
                        W.R0(eVar2.b());
                        n0.z.c.i.b(W, "DescriptorFactory.create…escriptor.type)\n        }");
                        if (l0Var != null) {
                            List<w0> j = l0Var.j();
                            n0.z.c.i.b(j, "setterMethod.valueParameters");
                            w0 w0Var = (w0) n0.v.f.q(j);
                            if (w0Var != null) {
                                h0Var = m0.k.a.a.a0(eVar2, l0Var.r(), w0Var.r(), false, false, false, l0Var.h(), l0Var.v());
                                h0Var.q = l0Var;
                            } else {
                                throw new AssertionError("No parameter found for " + l0Var);
                            }
                        } else {
                            h0Var = null;
                        }
                        eVar2.A = W;
                        eVar2.B = h0Var;
                        eVar2.D = null;
                        eVar2.E = null;
                        eVar = eVar2;
                    } else {
                        n0.z.c.i.e();
                        throw null;
                    }
                } else {
                    n0.z.c.i.e();
                    throw null;
                }
            }
            if (eVar != null) {
                collection.add(eVar);
                return;
            }
        }
    }

    public final Collection<d0> z() {
        if (!this.s) {
            return this.j.c.u.c().f(this.q);
        }
        v0 l = this.q.l();
        n0.z.c.i.b(l, "ownerDescriptor.typeConstructor");
        Collection<d0> e2 = l.e();
        n0.z.c.i.b(e2, "ownerDescriptor.typeConstructor.supertypes");
        return e2;
    }
}
