package p0.a.a.a.u0.d.a.b0.n;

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
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.c1.h0;
import p0.a.a.a.u0.b.c1.j;
import p0.a.a.a.u0.b.c1.o0;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.g0;
import p0.a.a.a.u0.b.i0;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.d.a.b0.n.k;
import p0.a.a.a.u0.d.a.d0.k;
import p0.a.a.a.u0.d.a.d0.n;
import p0.a.a.a.u0.d.a.d0.q;
import p0.a.a.a.u0.d.a.d0.v;
import p0.a.a.a.u0.d.a.d0.w;
import p0.a.a.a.u0.d.a.n;
import p0.a.a.a.u0.d.a.r;
import p0.a.a.a.u0.d.a.t;
import p0.a.a.a.u0.d.a.z.g;
import p0.a.a.a.u0.d.a.z.k;
import p0.a.a.a.u0.j.l;
import p0.a.a.a.u0.k.b.p;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.f1;
import p0.a.a.a.u0.m.v0;
import p0.a.a.a.u0.o.m;
import p0.z.b.l;
import p0.z.c.u;

public final class g extends k {
    public final p0.a.a.a.u0.l.g<List<p0.a.a.a.u0.b.d>> m;
    public final p0.a.a.a.u0.l.g<Set<p0.a.a.a.u0.f.d>> n;
    public final p0.a.a.a.u0.l.g<Map<p0.a.a.a.u0.f.d, n>> o;
    public final p0.a.a.a.u0.l.e<p0.a.a.a.u0.f.d, j> p;
    public final p0.a.a.a.u0.b.e q;
    public final p0.a.a.a.u0.d.a.d0.g r;
    public final boolean s;

    public static final /* synthetic */ class a extends p0.z.c.h implements l<p0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public a(g gVar) {
            super(1, gVar);
        }

        @Override // p0.z.c.b, p0.a.b
        public final String d() {
            return "searchMethodsByNameWithoutBuiltinMagic";
        }

        @Override // p0.z.c.b
        public final p0.a.e f() {
            return u.a(g.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Collection<? extends l0> i(p0.a.a.a.u0.f.d dVar) {
            p0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                return g.t((g) this.g, dVar2);
            }
            p0.z.c.i.f("p1");
            throw null;
        }

        @Override // p0.z.c.b
        public final String j() {
            return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }
    }

    public static final /* synthetic */ class b extends p0.z.c.h implements l<p0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public b(g gVar) {
            super(1, gVar);
        }

        @Override // p0.z.c.b, p0.a.b
        public final String d() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic";
        }

        @Override // p0.z.c.b
        public final p0.a.e f() {
            return u.a(g.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Collection<? extends l0> i(p0.a.a.a.u0.f.d dVar) {
            p0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                return g.u((g) this.g, dVar2);
            }
            p0.z.c.i.f("p1");
            throw null;
        }

        @Override // p0.z.c.b
        public final String j() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }
    }

    public static final class c extends p0.z.c.j implements l<p0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public final /* synthetic */ g g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(g gVar) {
            super(1);
            this.g = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Collection<? extends l0> i(p0.a.a.a.u0.f.d dVar) {
            p0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                return g.t(this.g, dVar2);
            }
            p0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class d extends p0.z.c.j implements l<p0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public final /* synthetic */ g g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(g gVar) {
            super(1);
            this.g = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Collection<? extends l0> i(p0.a.a.a.u0.f.d dVar) {
            p0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                return g.u(this.g, dVar2);
            }
            p0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class e extends p0.z.c.j implements p0.z.b.a<List<? extends p0.a.a.a.u0.b.d>> {
        public final /* synthetic */ g g;
        public final /* synthetic */ p0.a.a.a.u0.d.a.b0.h h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(g gVar, p0.a.a.a.u0.d.a.b0.h hVar) {
            super(0);
            this.g = gVar;
            this.h = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public List<? extends p0.a.a.a.u0.b.d> invoke() {
            List<w0> list;
            p0.a.a.a.u0.d.a.a0.c cVar;
            ArrayList arrayList;
            ArrayList arrayList2;
            p0.a.a.a.u0.d.a.b0.o.a aVar;
            p0.l lVar;
            Collection<k> n = this.g.r.n();
            ArrayList arrayList3 = new ArrayList(n.size());
            Iterator<k> it = n.iterator();
            while (true) {
                p0.a.a.a.u0.d.a.a0.c cVar2 = null;
                if (it.hasNext()) {
                    k next = it.next();
                    g gVar = this.g;
                    p0.a.a.a.u0.b.e eVar = gVar.q;
                    p0.a.a.a.u0.d.a.a0.c f1 = p0.a.a.a.u0.d.a.a0.c.f1(eVar, o0.k.a.a.z2(gVar.j, next), false, gVar.j.c.j.a(next));
                    p0.z.c.i.b(f1, "JavaClassConstructorDesc…ce(constructor)\n        )");
                    p0.a.a.a.u0.d.a.b0.h x = o0.k.a.a.x(gVar.j, f1, next, eVar.z().size());
                    k.b s = gVar.s(x, f1, next.j());
                    List<r0> z = eVar.z();
                    p0.z.c.i.b(z, "classDescriptor.declaredTypeParameters");
                    List<w> A = next.A();
                    ArrayList arrayList4 = new ArrayList(o0.k.a.a.A(A, 10));
                    Iterator<T> it2 = A.iterator();
                    while (it2.hasNext()) {
                        r0 a = x.d.a(it2.next());
                        if (a != null) {
                            arrayList4.add(a);
                        } else {
                            p0.z.c.i.e();
                            throw null;
                        }
                    }
                    f1.e1(s.a, next.h(), p0.v.f.I(z, arrayList4));
                    f1.Y0(false);
                    f1.Z0(s.b);
                    f1.a1(eVar.p());
                    Objects.requireNonNull((g.a) x.c.g);
                    arrayList3.add(f1);
                } else {
                    p0.a.a.a.u0.d.a.b0.h hVar = this.h;
                    p0.a.a.a.u0.d.a.e0.l lVar2 = hVar.c.r;
                    boolean isEmpty = arrayList3.isEmpty();
                    Collection collection = arrayList3;
                    if (isEmpty) {
                        g gVar2 = this.g;
                        boolean C = gVar2.r.C();
                        if (!gVar2.r.E() || C) {
                            p0.a.a.a.u0.b.e eVar2 = gVar2.q;
                            Objects.requireNonNull(p0.a.a.a.u0.b.a1.h.c);
                            p0.a.a.a.u0.d.a.a0.c f12 = p0.a.a.a.u0.d.a.a0.c.f1(eVar2, h.a.a, true, gVar2.j.c.j.a(gVar2.r));
                            p0.z.c.i.b(f12, "JavaClassConstructorDesc….source(jClass)\n        )");
                            if (C) {
                                Collection<q> L = gVar2.r.L();
                                ArrayList arrayList5 = new ArrayList(L.size());
                                p0.a.a.a.u0.d.a.b0.o.a c = p0.a.a.a.u0.d.a.b0.o.g.c(p0.a.a.a.u0.d.a.z.l.COMMON, true, null, 2);
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                for (T t : L) {
                                    if (p0.z.c.i.a(t.d(), t.b)) {
                                        arrayList6.add(t);
                                    } else {
                                        arrayList7.add(t);
                                    }
                                }
                                arrayList6.size();
                                q qVar = (q) p0.v.f.q(arrayList6);
                                if (qVar != null) {
                                    v i = qVar.i();
                                    if (i instanceof p0.a.a.a.u0.d.a.d0.f) {
                                        p0.a.a.a.u0.d.a.d0.f fVar = (p0.a.a.a.u0.d.a.d0.f) i;
                                        lVar = new p0.l(gVar2.j.b.c(fVar, c, true), gVar2.j.b.d(fVar.t(), c));
                                    } else {
                                        lVar = new p0.l(gVar2.j.b.d(i, c), null);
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
                            p0.z.c.i.b(h2, "classDescriptor.visibility");
                            if (p0.z.c.i.a(h2, r.b)) {
                                h2 = r.c;
                                p0.z.c.i.b(h2, "JavaVisibilities.PROTECTED_AND_PACKAGE");
                            }
                            cVar.d1(list, h2);
                            cVar.Y0(true);
                            cVar.a1(eVar2.p());
                            p0.a.a.a.u0.d.a.z.g gVar3 = gVar2.j.c.g;
                            p0.a.a.a.u0.d.a.d0.g gVar4 = gVar2.r;
                            Objects.requireNonNull((g.a) gVar3);
                            if (gVar4 != null) {
                                cVar2 = cVar;
                            } else {
                                g.a.a(3);
                                throw null;
                            }
                        }
                        collection = p0.v.f.C(cVar2);
                    }
                    return p0.v.f.V(lVar2.a(hVar, collection == 1 ? 1 : 0));
                }
            }
        }
    }

    public static final class f extends p0.z.c.j implements p0.z.b.a<Map<p0.a.a.a.u0.f.d, ? extends n>> {
        public final /* synthetic */ g g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(g gVar) {
            super(0);
            this.g = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public Map<p0.a.a.a.u0.f.d, ? extends n> invoke() {
            Collection<n> u = this.g.r.u();
            ArrayList arrayList = new ArrayList();
            for (T t : u) {
                if (t.y()) {
                    arrayList.add(t);
                }
            }
            int h2 = o0.k.a.a.h2(o0.k.a.a.A(arrayList, 10));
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

    /* renamed from: p0.a.a.a.u0.d.a.b0.n.g$g  reason: collision with other inner class name */
    public static final class C0148g extends p0.z.c.j implements l<p0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public final /* synthetic */ g g;
        public final /* synthetic */ l0 h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0148g(g gVar, l0 l0Var) {
            super(1);
            this.g = gVar;
            this.h = l0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Collection<? extends l0> i(p0.a.a.a.u0.f.d dVar) {
            p0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                return p0.z.c.i.a(this.h.d(), dVar2) ? o0.k.a.a.c2(this.h) : p0.v.f.I(g.t(this.g, dVar2), g.u(this.g, dVar2));
            }
            p0.z.c.i.f("accessorName");
            throw null;
        }
    }

    public static final class h extends p0.z.c.j implements p0.z.b.a<Set<? extends p0.a.a.a.u0.f.d>> {
        public final /* synthetic */ g g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(g gVar) {
            super(0);
            this.g = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public Set<? extends p0.a.a.a.u0.f.d> invoke() {
            return p0.v.f.b0(this.g.r.I());
        }
    }

    public static final class i extends p0.z.c.j implements l<p0.a.a.a.u0.f.d, j> {
        public final /* synthetic */ g g;
        public final /* synthetic */ p0.a.a.a.u0.d.a.b0.h h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(g gVar, p0.a.a.a.u0.d.a.b0.h hVar) {
            super(1);
            this.g = gVar;
            this.h = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public j i(p0.a.a.a.u0.f.d dVar) {
            p0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 == null) {
                p0.z.c.i.f("name");
                throw null;
            } else if (!((Set) this.g.n.invoke()).contains(dVar2)) {
                n nVar = (n) ((Map) this.g.o.invoke()).get(dVar2);
                if (nVar == null) {
                    return null;
                }
                p0.a.a.a.u0.l.g a = this.h.c.a.a(new h(this));
                p0.a.a.a.u0.d.a.b0.h hVar = this.h;
                return p0.a.a.a.u0.b.c1.q.J0(hVar.c.a, this.g.q, dVar2, a, o0.k.a.a.z2(hVar, nVar), this.h.c.j.a(nVar));
            } else {
                p0.a.a.a.u0.d.a.n nVar2 = this.h.c.b;
                p0.a.a.a.u0.f.a g2 = p0.a.a.a.u0.j.u.b.g(this.g.q);
                if (g2 != null) {
                    p0.a.a.a.u0.f.a d = g2.d(dVar2);
                    p0.z.c.i.b(d, "ownerDescriptor.classId!…createNestedClassId(name)");
                    p0.a.a.a.u0.d.a.d0.g b = nVar2.b(new n.a(d, null, this.g.r, 2));
                    if (b == null) {
                        return null;
                    }
                    e eVar = new e(this.h, this.g.q, b, null);
                    this.h.c.s.a(eVar);
                    return eVar;
                }
                p0.z.c.i.e();
                throw null;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(p0.a.a.a.u0.d.a.b0.h hVar, p0.a.a.a.u0.b.e eVar, p0.a.a.a.u0.d.a.d0.g gVar, boolean z, g gVar2) {
        super(hVar, gVar2);
        if (hVar == null) {
            p0.z.c.i.f("c");
            throw null;
        } else if (eVar == null) {
            p0.z.c.i.f("ownerDescriptor");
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
            p0.z.c.i.f("jClass");
            throw null;
        }
    }

    public static final Collection t(g gVar, p0.a.a.a.u0.f.d dVar) {
        Collection<q> d2 = ((b) gVar.c.invoke()).d(dVar);
        ArrayList arrayList = new ArrayList(o0.k.a.a.A(d2, 10));
        Iterator<T> it = d2.iterator();
        while (it.hasNext()) {
            arrayList.add(gVar.r(it.next()));
        }
        return arrayList;
    }

    public static final Collection u(g gVar, p0.a.a.a.u0.f.d dVar) {
        Set<l0> J = gVar.J(dVar);
        ArrayList arrayList = new ArrayList();
        for (T t : J) {
            T t2 = t;
            if (!(o0.k.a.a.c0(t2) || p0.a.a.a.u0.d.a.e.a(t2) != null)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public final l0 A(l0 l0Var, p0.a.a.a.u0.b.a aVar, Collection<? extends l0> collection) {
        boolean z;
        boolean z2 = false;
        if (!(collection instanceof Collection) || !collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                T next = it.next();
                if (!(!p0.z.c.i.a(l0Var, next)) || next.E() != null || !E(next, aVar)) {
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
        p0.z.c.i.e();
        throw null;
    }

    public final l0 B(l0 l0Var, p0.a.a.a.u0.f.d dVar) {
        s.a<? extends l0> w = l0Var.w();
        w.t(dVar);
        w.x();
        w.q();
        s g = w.g();
        if (g != null) {
            return (l0) g;
        }
        p0.z.c.i.e();
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0048  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final p0.a.a.a.u0.b.l0 C(p0.a.a.a.u0.b.l0 r6) {
        /*
        // Method dump skipped, instructions count: 130
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.a.b0.n.g.C(p0.a.a.a.u0.b.l0):p0.a.a.a.u0.b.l0");
    }

    public final boolean D(f0 f0Var, l<? super p0.a.a.a.u0.f.d, ? extends Collection<? extends l0>> lVar) {
        if (o0.k.a.a.I1(f0Var)) {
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

    public final boolean E(p0.a.a.a.u0.b.a aVar, p0.a.a.a.u0.b.a aVar2) {
        l.d n2 = p0.a.a.a.u0.j.l.d.n(aVar2, aVar, true);
        p0.z.c.i.b(n2, "OverridingUtil.DEFAULT.i…erDescriptor, this, true)");
        l.d.a c2 = n2.c();
        p0.z.c.i.b(c2, "OverridingUtil.DEFAULT.i…iptor, this, true).result");
        return c2 == l.d.a.OVERRIDABLE && !p0.a.a.a.u0.d.a.q.c(aVar2, aVar);
    }

    public final boolean F(l0 l0Var, s sVar) {
        p0.a.a.a.u0.d.a.d dVar = p0.a.a.a.u0.d.a.d.f;
        if (l0Var != null) {
            if (p0.z.c.i.a(l0Var.d().j(), "removeAt") && p0.z.c.i.a(o0.k.a.a.G(l0Var), p0.a.a.a.u0.d.a.d.a.b)) {
                sVar = sVar.a();
            }
            p0.z.c.i.b(sVar, "if (superDescriptor.isRe…iginal else subDescriptor");
            return E(sVar, l0Var);
        }
        p0.z.c.i.f("$this$isRemoveAtByIndex");
        throw null;
    }

    public final l0 G(f0 f0Var, String str, p0.z.b.l<? super p0.a.a.a.u0.f.d, ? extends Collection<? extends l0>> lVar) {
        l0 l0Var;
        p0.a.a.a.u0.f.d n2 = p0.a.a.a.u0.f.d.n(str);
        p0.z.c.i.b(n2, "Name.identifier(getterName)");
        Iterator it = ((Iterable) lVar.i(n2)).iterator();
        do {
            l0Var = null;
            if (!it.hasNext()) {
                break;
            }
            l0 l0Var2 = (l0) it.next();
            if (l0Var2.j().size() == 0) {
                p0.a.a.a.u0.m.l1.d dVar = p0.a.a.a.u0.m.l1.d.a;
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

    public final l0 H(f0 f0Var, p0.z.b.l<? super p0.a.a.a.u0.f.d, ? extends Collection<? extends l0>> lVar) {
        g0 q2 = f0Var.q();
        String str = null;
        g0 g0Var = q2 != null ? (g0) o0.k.a.a.R0(q2) : null;
        if (g0Var != null) {
            str = p0.a.a.a.u0.d.a.g.e.a(g0Var);
        }
        if (str != null && !o0.k.a.a.i1(this.q, g0Var)) {
            return G(f0Var, str, lVar);
        }
        String b2 = p0.a.a.a.u0.d.a.s.b(f0Var.d().j());
        p0.z.c.i.b(b2, "JvmAbi.getterName(name.asString())");
        return G(f0Var, b2, lVar);
    }

    public final l0 I(f0 f0Var, p0.z.b.l<? super p0.a.a.a.u0.f.d, ? extends Collection<? extends l0>> lVar) {
        l0 l0Var;
        d0 i2;
        p0.a.a.a.u0.f.d n2 = p0.a.a.a.u0.f.d.n(p0.a.a.a.u0.d.a.s.c(f0Var.d().j()));
        p0.z.c.i.b(n2, "Name.identifier(JvmAbi.s…terName(name.asString()))");
        Iterator it = ((Iterable) lVar.i(n2)).iterator();
        do {
            l0Var = null;
            if (!it.hasNext()) {
                break;
            }
            l0 l0Var2 = (l0) it.next();
            if (l0Var2.j().size() == 1 && (i2 = l0Var2.i()) != null && p0.a.a.a.u0.a.g.O(i2)) {
                p0.a.a.a.u0.m.l1.d dVar = p0.a.a.a.u0.m.l1.d.a;
                List<w0> j = l0Var2.j();
                p0.z.c.i.b(j, "descriptor.valueParameters");
                Object O = p0.v.f.O(j);
                p0.z.c.i.b(O, "descriptor.valueParameters.single()");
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

    public final Set<l0> J(p0.a.a.a.u0.f.d dVar) {
        Collection<d0> z = z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = z.iterator();
        while (it.hasNext()) {
            p0.v.f.b(linkedHashSet, it.next().y().a(dVar, p0.a.a.a.u0.c.a.d.k));
        }
        return linkedHashSet;
    }

    public final Set<f0> K(p0.a.a.a.u0.f.d dVar) {
        Collection<d0> z = z();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = z.iterator();
        while (it.hasNext()) {
            Collection<? extends f0> d2 = it.next().y().d(dVar, p0.a.a.a.u0.c.a.d.k);
            ArrayList arrayList2 = new ArrayList(o0.k.a.a.A(d2, 10));
            Iterator<T> it2 = d2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next());
            }
            p0.v.f.b(arrayList, arrayList2);
        }
        return p0.v.f.b0(arrayList);
    }

    public final boolean L(l0 l0Var, s sVar) {
        String F = o0.k.a.a.F(l0Var, false, false, 2);
        s a2 = sVar.a();
        p0.z.c.i.b(a2, "builtinWithErasedParameters.original");
        return p0.z.c.i.a(F, o0.k.a.a.F(a2, false, false, 2)) && !E(l0Var, sVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00be, code lost:
        if (r3.startsWith("set") == false) goto L_0x00c6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x00cb A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0154 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean M(p0.a.a.a.u0.b.l0 r11) {
        /*
        // Method dump skipped, instructions count: 502
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.a.b0.n.g.M(p0.a.a.a.u0.b.l0):boolean");
    }

    public void N(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.c.a.b bVar) {
        o0.k.a.a.r2(this.j.c.n, bVar, this.q, dVar);
    }

    @Override // p0.a.a.a.u0.j.w.j, p0.a.a.a.u0.j.w.i, p0.a.a.a.u0.d.a.b0.n.k
    public Collection<l0> a(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            p0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            N(dVar, bVar);
            return super.a(dVar, bVar);
        } else {
            p0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.k, p0.a.a.a.u0.j.w.j
    public p0.a.a.a.u0.b.h b(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.c.a.b bVar) {
        p0.a.a.a.u0.l.e<p0.a.a.a.u0.f.d, j> eVar;
        j i2;
        if (dVar == null) {
            p0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            N(dVar, bVar);
            g gVar = (g) this.k;
            return (gVar == null || (eVar = gVar.p) == null || (i2 = eVar.i(dVar)) == null) ? this.p.i(dVar) : i2;
        } else {
            p0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.j, p0.a.a.a.u0.j.w.i, p0.a.a.a.u0.d.a.b0.n.k
    public Collection<f0> d(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            p0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            N(dVar, bVar);
            return super.d(dVar, bVar);
        } else {
            p0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public Set<p0.a.a.a.u0.f.d> g(p0.a.a.a.u0.j.w.d dVar, p0.z.b.l<? super p0.a.a.a.u0.f.d, Boolean> lVar) {
        if (dVar != null) {
            return p0.v.f.K((Set) this.n.invoke(), ((Map) this.o.invoke()).keySet());
        }
        p0.z.c.i.f("kindFilter");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public Set h(p0.a.a.a.u0.j.w.d dVar, p0.z.b.l lVar) {
        if (dVar != null) {
            v0 l = this.q.l();
            p0.z.c.i.b(l, "ownerDescriptor.typeConstructor");
            Collection<d0> e2 = l.e();
            p0.z.c.i.b(e2, "ownerDescriptor.typeConstructor.supertypes");
            HashSet hashSet = new HashSet();
            Iterator<T> it = e2.iterator();
            while (it.hasNext()) {
                p0.v.f.b(hashSet, it.next().y().e());
            }
            hashSet.addAll(((b) this.c.invoke()).a());
            hashSet.addAll(g(dVar, lVar));
            return hashSet;
        }
        p0.z.c.i.f("kindFilter");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public b i() {
        return new a(this.r, f.g);
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public void k(Collection<l0> collection, p0.a.a.a.u0.f.d dVar) {
        boolean z;
        Set<l0> J = J(dVar);
        p0.a.a.a.u0.d.a.d dVar2 = p0.a.a.a.u0.d.a.d.f;
        if (!p0.a.a.a.u0.d.a.d.d.contains(dVar) && !p0.a.a.a.u0.d.a.e.g.b(dVar)) {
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
        Collection<? extends l0> C2 = o0.k.a.a.C2(dVar, J, p0.v.l.f, this.q, p.a, this.j.c.u.a());
        p0.z.c.i.b(C2, "resolveOverridesForNonSt….overridingUtil\n        )");
        x(dVar, collection, C2, collection, new a(this));
        x(dVar, collection, C2, a2, new b(this));
        ArrayList arrayList2 = new ArrayList();
        for (T t2 : J) {
            if (M(t2)) {
                arrayList2.add(t2);
            }
        }
        w(collection, dVar, p0.v.f.I(arrayList2, a2), true);
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public void l(p0.a.a.a.u0.f.d dVar, Collection<f0> collection) {
        q qVar;
        if (this.r.C() && (qVar = (q) p0.v.f.P(((b) this.c.invoke()).d(dVar))) != null) {
            p0.a.a.a.u0.d.a.a0.g X0 = p0.a.a.a.u0.d.a.a0.g.X0(this.q, o0.k.a.a.z2(this.j, qVar), p0.a.a.a.u0.b.v.FINAL, qVar.h(), false, qVar.d(), this.j.c.j.a(qVar), false);
            p0.z.c.i.b(X0, "JavaPropertyDescriptor.c…inal = */ false\n        )");
            Objects.requireNonNull(p0.a.a.a.u0.b.a1.h.c);
            p0.a.a.a.u0.b.c1.g0 Q = o0.k.a.a.Q(X0, h.a.a);
            p0.z.c.i.b(Q, "DescriptorFactory.create…iptor, Annotations.EMPTY)");
            X0.A = Q;
            X0.B = null;
            X0.D = null;
            X0.E = null;
            d0 j = j(qVar, o0.k.a.a.x(this.j, X0, qVar, 0));
            X0.W0(j, p0.v.l.f, n(), null);
            Q.r = j;
            collection.add(X0);
        }
        Set<f0> K = K(dVar);
        if (!K.isEmpty()) {
            m a2 = m.b.a();
            y(K, collection, new c(this));
            y(K, a2, new d(this));
            Set K2 = p0.v.f.K(K, a2);
            p0.a.a.a.u0.b.e eVar = this.q;
            p0.a.a.a.u0.d.a.b0.c cVar = this.j.c;
            Collection<? extends f0> C2 = o0.k.a.a.C2(dVar, K2, collection, eVar, cVar.f, cVar.u.a());
            p0.z.c.i.b(C2, "resolveOverridesForNonSt…rridingUtil\n            )");
            collection.addAll(C2);
        }
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public Set<p0.a.a.a.u0.f.d> m(p0.a.a.a.u0.j.w.d dVar, p0.z.b.l<? super p0.a.a.a.u0.f.d, Boolean> lVar) {
        if (dVar == null) {
            p0.z.c.i.f("kindFilter");
            throw null;
        } else if (this.r.C()) {
            return e();
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet(((b) this.c.invoke()).c());
            v0 l = this.q.l();
            p0.z.c.i.b(l, "ownerDescriptor.typeConstructor");
            Collection<d0> e2 = l.e();
            p0.z.c.i.b(e2, "ownerDescriptor.typeConstructor.supertypes");
            Iterator<T> it = e2.iterator();
            while (it.hasNext()) {
                p0.v.f.b(linkedHashSet, it.next().y().f());
            }
            return linkedHashSet;
        }
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public i0 n() {
        p0.a.a.a.u0.b.e eVar = this.q;
        p0.a.a.a.u0.f.d dVar = p0.a.a.a.u0.j.g.a;
        if (eVar != null) {
            return eVar.U0();
        }
        p0.a.a.a.u0.j.g.a(0);
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public p0.a.a.a.u0.b.k o() {
        return this.q;
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public boolean p(p0.a.a.a.u0.d.a.a0.f fVar) {
        if (this.r.C()) {
            return false;
        }
        return M(fVar);
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public k.a q(q qVar, List<? extends r0> list, d0 d0Var, List<? extends w0> list2) {
        if (list2 != null) {
            p0.a.a.a.u0.d.a.z.k kVar = this.j.c.e;
            p0.a.a.a.u0.b.e eVar = this.q;
            Objects.requireNonNull((k.a) kVar);
            if (eVar != null) {
                List emptyList = Collections.emptyList();
                if (emptyList != null) {
                    p0.z.c.i.b(d0Var, "propagated.returnType");
                    p0.z.c.i.b(list2, "propagated.valueParameters");
                    p0.z.c.i.b(list, "propagated.typeParameters");
                    p0.z.c.i.b(emptyList, "propagated.errors");
                    return new k.a(d0Var, null, list2, list, false, emptyList);
                }
                k.b.a(3);
                throw null;
            }
            k.a.a(1);
            throw null;
        }
        p0.z.c.i.f("valueParameters");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public String toString() {
        StringBuilder s2 = o0.b.a.a.a.s("Lazy Java member scope for ");
        s2.append(this.r.f());
        return s2.toString();
    }

    public final void v(List<w0> list, p0.a.a.a.u0.b.j jVar, int i2, q qVar, d0 d0Var, d0 d0Var2) {
        Objects.requireNonNull(p0.a.a.a.u0.b.a1.h.c);
        p0.a.a.a.u0.b.a1.h hVar = h.a.a;
        p0.a.a.a.u0.f.d d2 = qVar.d();
        d0 i3 = f1.i(d0Var);
        p0.z.c.i.b(i3, "TypeUtils.makeNotNullable(returnType)");
        list.add(new o0(jVar, null, i2, hVar, d2, i3, qVar.J(), false, false, d0Var2 != null ? f1.i(d0Var2) : null, this.j.c.j.a(qVar)));
    }

    public final void w(Collection<l0> collection, p0.a.a.a.u0.f.d dVar, Collection<? extends l0> collection2, boolean z) {
        p0.a.a.a.u0.b.e eVar = this.q;
        p0.a.a.a.u0.d.a.b0.c cVar = this.j.c;
        Collection<? extends l0> C2 = o0.k.a.a.C2(dVar, collection2, collection, eVar, cVar.f, cVar.u.a());
        p0.z.c.i.b(C2, "resolveOverridesForNonSt….overridingUtil\n        )");
        if (!z) {
            collection.addAll(C2);
            return;
        }
        List I = p0.v.f.I(collection, C2);
        ArrayList arrayList = new ArrayList(o0.k.a.a.A(C2, 10));
        for (l0 l0Var : C2) {
            l0 l0Var2 = (l0) o0.k.a.a.S0(l0Var);
            if (l0Var2 != null) {
                p0.z.c.i.b(l0Var, "resolvedOverride");
                l0Var = A(l0Var, l0Var2, I);
            }
            arrayList.add(l0Var);
        }
        collection.addAll(arrayList);
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x0111  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x(p0.a.a.a.u0.f.d r17, java.util.Collection<? extends p0.a.a.a.u0.b.l0> r18, java.util.Collection<? extends p0.a.a.a.u0.b.l0> r19, java.util.Collection<p0.a.a.a.u0.b.l0> r20, p0.z.b.l<? super p0.a.a.a.u0.f.d, ? extends java.util.Collection<? extends p0.a.a.a.u0.b.l0>> r21) {
        /*
        // Method dump skipped, instructions count: 328
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.a.b0.n.g.x(p0.a.a.a.u0.f.d, java.util.Collection, java.util.Collection, java.util.Collection, p0.z.b.l):void");
    }

    public final void y(Set<? extends f0> set, Collection<f0> collection, p0.z.b.l<? super p0.a.a.a.u0.f.d, ? extends Collection<? extends l0>> lVar) {
        l0 l0Var;
        h0 h0Var;
        for (f0 f0Var : set) {
            p0.a.a.a.u0.d.a.a0.e eVar = null;
            if (D(f0Var, lVar)) {
                l0 H = H(f0Var, lVar);
                if (H != null) {
                    if (f0Var.O()) {
                        l0Var = I(f0Var, lVar);
                        if (l0Var == null) {
                            p0.z.c.i.e();
                            throw null;
                        }
                    } else {
                        l0Var = null;
                    }
                    if (l0Var != null) {
                        l0Var.m();
                        H.m();
                    }
                    p0.a.a.a.u0.d.a.a0.e eVar2 = new p0.a.a.a.u0.d.a.a0.e(this.q, H, l0Var, f0Var);
                    d0 i2 = H.i();
                    if (i2 != null) {
                        eVar2.W0(i2, p0.v.l.f, n(), null);
                        p0.a.a.a.u0.b.c1.g0 W = o0.k.a.a.W(eVar2, H.r(), false, false, false, H.v());
                        W.q = H;
                        W.R0(eVar2.b());
                        p0.z.c.i.b(W, "DescriptorFactory.create…escriptor.type)\n        }");
                        if (l0Var != null) {
                            List<w0> j = l0Var.j();
                            p0.z.c.i.b(j, "setterMethod.valueParameters");
                            w0 w0Var = (w0) p0.v.f.q(j);
                            if (w0Var != null) {
                                h0Var = o0.k.a.a.a0(eVar2, l0Var.r(), w0Var.r(), false, false, false, l0Var.h(), l0Var.v());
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
                        p0.z.c.i.e();
                        throw null;
                    }
                } else {
                    p0.z.c.i.e();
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
        p0.z.c.i.b(l, "ownerDescriptor.typeConstructor");
        Collection<d0> e2 = l.e();
        p0.z.c.i.b(e2, "ownerDescriptor.typeConstructor.supertypes");
        return e2;
    }
}
