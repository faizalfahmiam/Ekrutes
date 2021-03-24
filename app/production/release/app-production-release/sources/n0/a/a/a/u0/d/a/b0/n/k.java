package n0.a.a.a.u0.d.a.b0.n;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import n0.a.a.a.u0.b.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.v;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.d.a.d0.q;
import n0.a.a.a.u0.d.a.d0.w;
import n0.a.a.a.u0.d.a.z.g;
import n0.a.a.a.u0.d.a.z.k;
import n0.a.a.a.u0.j.w.c;
import n0.a.a.a.u0.j.w.d;
import n0.a.a.a.u0.j.w.i;
import n0.a.a.a.u0.l.b;
import n0.a.a.a.u0.m.d0;
import n0.v.m;
import n0.z.b.l;
import n0.z.c.p;
import n0.z.c.u;

public abstract class k extends n0.a.a.a.u0.j.w.j {
    public static final /* synthetic */ n0.a.j[] l = {u.c(new p(u.a(k.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), u.c(new p(u.a(k.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), u.c(new p(u.a(k.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};
    public final n0.a.a.a.u0.l.g<Collection<n0.a.a.a.u0.b.k>> b;
    public final n0.a.a.a.u0.l.g<b> c;
    public final n0.a.a.a.u0.l.d<n0.a.a.a.u0.f.d, Collection<l0>> d;
    public final n0.a.a.a.u0.l.e<n0.a.a.a.u0.f.d, f0> e;
    public final n0.a.a.a.u0.l.d<n0.a.a.a.u0.f.d, Collection<l0>> f;
    public final n0.a.a.a.u0.l.g g;
    public final n0.a.a.a.u0.l.g h;
    public final n0.a.a.a.u0.l.d<n0.a.a.a.u0.f.d, List<f0>> i;
    public final n0.a.a.a.u0.d.a.b0.h j;
    public final k k;

    public static final class a {
        public final d0 a;
        public final d0 b = null;
        public final List<w0> c;
        public final List<r0> d;
        public final boolean e;
        public final List<String> f;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends n0.a.a.a.u0.b.w0> */
        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends n0.a.a.a.u0.b.r0> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(d0 d0Var, d0 d0Var2, List<? extends w0> list, List<? extends r0> list2, boolean z, List<String> list3) {
            this.a = d0Var;
            this.c = list;
            this.d = list2;
            this.e = z;
            this.f = list3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return n0.z.c.i.a(this.a, aVar.a) && n0.z.c.i.a(this.b, aVar.b) && n0.z.c.i.a(this.c, aVar.c) && n0.z.c.i.a(this.d, aVar.d) && this.e == aVar.e && n0.z.c.i.a(this.f, aVar.f);
        }

        public int hashCode() {
            d0 d0Var = this.a;
            int i = 0;
            int hashCode = (d0Var != null ? d0Var.hashCode() : 0) * 31;
            d0 d0Var2 = this.b;
            int hashCode2 = (hashCode + (d0Var2 != null ? d0Var2.hashCode() : 0)) * 31;
            List<w0> list = this.c;
            int hashCode3 = (hashCode2 + (list != null ? list.hashCode() : 0)) * 31;
            List<r0> list2 = this.d;
            int hashCode4 = (hashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31;
            boolean z = this.e;
            if (z) {
                z = true;
            }
            int i2 = z ? 1 : 0;
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            int i5 = (hashCode4 + i2) * 31;
            List<String> list3 = this.f;
            if (list3 != null) {
                i = list3.hashCode();
            }
            return i5 + i;
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("MethodSignatureData(returnType=");
            s.append(this.a);
            s.append(", receiverType=");
            s.append(this.b);
            s.append(", valueParameters=");
            s.append(this.c);
            s.append(", typeParameters=");
            s.append(this.d);
            s.append(", hasStableParameterNames=");
            s.append(this.e);
            s.append(", errors=");
            s.append(this.f);
            s.append(")");
            return s.toString();
        }
    }

    public static final class b {
        public final List<w0> a;
        public final boolean b;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends n0.a.a.a.u0.b.w0> */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends w0> list, boolean z) {
            this.a = list;
            this.b = z;
        }
    }

    public static final class c extends n0.z.c.j implements n0.z.b.a<List<? extends n0.a.a.a.u0.b.k>> {
        public final /* synthetic */ k g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(k kVar) {
            super(0);
            this.g = kVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public List<? extends n0.a.a.a.u0.b.k> invoke() {
            k kVar = this.g;
            n0.a.a.a.u0.j.w.d dVar = n0.a.a.a.u0.j.w.d.n;
            Objects.requireNonNull(n0.a.a.a.u0.j.w.i.a);
            i.a.C0176a aVar = i.a.C0176a.g;
            Objects.requireNonNull(kVar);
            if (dVar != null) {
                n0.a.a.a.u0.c.a.d dVar2 = n0.a.a.a.u0.c.a.d.j;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                d.a aVar2 = n0.a.a.a.u0.j.w.d.u;
                if (dVar.a(n0.a.a.a.u0.j.w.d.k)) {
                    for (n0.a.a.a.u0.f.d dVar3 : kVar.g(dVar, aVar)) {
                        aVar.i(dVar3);
                        n0.a.a.a.u0.m.o1.c.c(linkedHashSet, kVar.b(dVar3, dVar2));
                    }
                }
                d.a aVar3 = n0.a.a.a.u0.j.w.d.u;
                if (dVar.a(n0.a.a.a.u0.j.w.d.h) && !dVar.b.contains(c.a.b)) {
                    for (n0.a.a.a.u0.f.d dVar4 : kVar.h(dVar, aVar)) {
                        aVar.i(dVar4);
                        linkedHashSet.addAll(kVar.a(dVar4, dVar2));
                    }
                }
                d.a aVar4 = n0.a.a.a.u0.j.w.d.u;
                if (dVar.a(n0.a.a.a.u0.j.w.d.i) && !dVar.b.contains(c.a.b)) {
                    for (n0.a.a.a.u0.f.d dVar5 : kVar.m(dVar, aVar)) {
                        aVar.i(dVar5);
                        linkedHashSet.addAll(kVar.d(dVar5, dVar2));
                    }
                }
                return n0.v.f.V(linkedHashSet);
            }
            n0.z.c.i.f("kindFilter");
            throw null;
        }
    }

    public static final class d extends n0.z.c.j implements n0.z.b.a<Set<? extends n0.a.a.a.u0.f.d>> {
        public final /* synthetic */ k g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(k kVar) {
            super(0);
            this.g = kVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public Set<? extends n0.a.a.a.u0.f.d> invoke() {
            return this.g.g(n0.a.a.a.u0.j.w.d.p, null);
        }
    }

    public static final class e extends n0.z.c.j implements l<n0.a.a.a.u0.f.d, f0> {
        public final /* synthetic */ k g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(k kVar) {
            super(1);
            this.g = kVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x010c, code lost:
            if (n0.a.a.a.u0.a.n.e.a(r4) == false) goto L_0x010f;
         */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x00aa  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00c2  */
        /* JADX WARNING: Removed duplicated region for block: B:52:0x0112  */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x0131  */
        @Override // n0.z.b.l
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public n0.a.a.a.u0.b.f0 i(n0.a.a.a.u0.f.d r14) {
            /*
            // Method dump skipped, instructions count: 319
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.a.b0.n.k.e.i(java.lang.Object):java.lang.Object");
        }
    }

    public static final class f extends n0.z.c.j implements l<n0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public final /* synthetic */ k g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(k kVar) {
            super(1);
            this.g = kVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public Collection<? extends l0> i(n0.a.a.a.u0.f.d dVar) {
            n0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                k kVar = this.g.k;
                if (kVar != null) {
                    return (Collection) ((b.m) kVar.d).i(dVar2);
                }
                ArrayList arrayList = new ArrayList();
                for (q qVar : ((b) this.g.c.invoke()).d(dVar2)) {
                    n0.a.a.a.u0.d.a.a0.f r = this.g.r(qVar);
                    if (this.g.p(r)) {
                        Objects.requireNonNull((g.a) this.g.j.c.g);
                        arrayList.add(r);
                    }
                }
                return arrayList;
            }
            n0.z.c.i.f("name");
            throw null;
        }
    }

    public static final class g extends n0.z.c.j implements n0.z.b.a<b> {
        public final /* synthetic */ k g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(k kVar) {
            super(0);
            this.g = kVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public b invoke() {
            return this.g.i();
        }
    }

    public static final class h extends n0.z.c.j implements n0.z.b.a<Set<? extends n0.a.a.a.u0.f.d>> {
        public final /* synthetic */ k g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(k kVar) {
            super(0);
            this.g = kVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public Set<? extends n0.a.a.a.u0.f.d> invoke() {
            return this.g.h(n0.a.a.a.u0.j.w.d.q, null);
        }
    }

    public static final class i extends n0.z.c.j implements l<n0.a.a.a.u0.f.d, List<? extends l0>> {
        public final /* synthetic */ k g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(k kVar) {
            super(1);
            this.g = kVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public List<? extends l0> i(n0.a.a.a.u0.f.d dVar) {
            n0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) ((b.m) this.g.d).i(dVar2));
                Collection<?> I2 = m0.k.a.a.I2(linkedHashSet, n0.a.a.a.u0.j.p.g);
                if (linkedHashSet.size() != I2.size()) {
                    linkedHashSet.retainAll(I2);
                }
                this.g.k(linkedHashSet, dVar2);
                n0.a.a.a.u0.d.a.b0.h hVar = this.g.j;
                return n0.v.f.V(hVar.c.r.a(hVar, linkedHashSet));
            }
            n0.z.c.i.f("name");
            throw null;
        }
    }

    public static final class j extends n0.z.c.j implements l<n0.a.a.a.u0.f.d, List<? extends f0>> {
        public final /* synthetic */ k g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public j(k kVar) {
            super(1);
            this.g = kVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public List<? extends f0> i(n0.a.a.a.u0.f.d dVar) {
            n0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                ArrayList arrayList = new ArrayList();
                n0.a.a.a.u0.m.o1.c.c(arrayList, this.g.e.i(dVar2));
                this.g.l(dVar2, arrayList);
                if (n0.a.a.a.u0.j.g.m(this.g.o())) {
                    return n0.v.f.V(arrayList);
                }
                n0.a.a.a.u0.d.a.b0.h hVar = this.g.j;
                return n0.v.f.V(hVar.c.r.a(hVar, arrayList));
            }
            n0.z.c.i.f("name");
            throw null;
        }
    }

    /* renamed from: n0.a.a.a.u0.d.a.b0.n.k$k  reason: collision with other inner class name */
    public static final class C0136k extends n0.z.c.j implements n0.z.b.a<Set<? extends n0.a.a.a.u0.f.d>> {
        public final /* synthetic */ k g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0136k(k kVar) {
            super(0);
            this.g = kVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public Set<? extends n0.a.a.a.u0.f.d> invoke() {
            return this.g.m(n0.a.a.a.u0.j.w.d.r, null);
        }
    }

    public k(n0.a.a.a.u0.d.a.b0.h hVar, k kVar) {
        if (hVar != null) {
            this.j = hVar;
            this.k = kVar;
            this.b = hVar.c.a.f(new c(this), n0.v.l.f);
            this.c = hVar.c.a.a(new g(this));
            this.d = hVar.c.a.g(new f(this));
            this.e = hVar.c.a.h(new e(this));
            this.f = hVar.c.a.g(new i(this));
            this.g = hVar.c.a.a(new h(this));
            this.h = hVar.c.a.a(new C0136k(this));
            hVar.c.a.a(new d(this));
            this.i = hVar.c.a.g(new j(this));
            return;
        }
        n0.z.c.i.f("c");
        throw null;
    }

    @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Collection<l0> a(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            n0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            return !e().contains(dVar) ? n0.v.l.f : (Collection) ((b.m) this.f).i(dVar);
        } else {
            n0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.j.w.j
    public Collection<n0.a.a.a.u0.b.k> c(n0.a.a.a.u0.j.w.d dVar, l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
        if (dVar == null) {
            n0.z.c.i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            return (Collection) this.b.invoke();
        } else {
            n0.z.c.i.f("nameFilter");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Collection<f0> d(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            n0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            return !f().contains(dVar) ? n0.v.l.f : (Collection) ((b.m) this.i).i(dVar);
        } else {
            n0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Set<n0.a.a.a.u0.f.d> e() {
        return (Set) m0.k.a.a.b1(this.g, l[0]);
    }

    @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Set<n0.a.a.a.u0.f.d> f() {
        return (Set) m0.k.a.a.b1(this.h, l[1]);
    }

    public abstract Set<n0.a.a.a.u0.f.d> g(n0.a.a.a.u0.j.w.d dVar, l<? super n0.a.a.a.u0.f.d, Boolean> lVar);

    public abstract Set<n0.a.a.a.u0.f.d> h(n0.a.a.a.u0.j.w.d dVar, l<? super n0.a.a.a.u0.f.d, Boolean> lVar);

    public abstract b i();

    public final d0 j(q qVar, n0.a.a.a.u0.d.a.b0.h hVar) {
        return hVar.b.d(qVar.i(), n0.a.a.a.u0.d.a.b0.o.g.c(n0.a.a.a.u0.d.a.z.l.COMMON, qVar.N().C(), null, 2));
    }

    public abstract void k(Collection<l0> collection, n0.a.a.a.u0.f.d dVar);

    public abstract void l(n0.a.a.a.u0.f.d dVar, Collection<f0> collection);

    public abstract Set<n0.a.a.a.u0.f.d> m(n0.a.a.a.u0.j.w.d dVar, l<? super n0.a.a.a.u0.f.d, Boolean> lVar);

    public abstract i0 n();

    public abstract n0.a.a.a.u0.b.k o();

    public boolean p(n0.a.a.a.u0.d.a.a0.f fVar) {
        return true;
    }

    public abstract a q(q qVar, List<? extends r0> list, d0 d0Var, List<? extends w0> list2);

    public final n0.a.a.a.u0.d.a.a0.f r(q qVar) {
        i0 i0Var;
        Map<? extends a.AbstractC0123a<?>, ?> map;
        if (qVar != null) {
            n0.a.a.a.u0.b.a1.h z2 = m0.k.a.a.z2(this.j, qVar);
            n0.a.a.a.u0.b.k o = o();
            n0.a.a.a.u0.f.d d2 = qVar.d();
            n0.a.a.a.u0.d.a.c0.a a2 = this.j.c.j.a(qVar);
            if (o == null) {
                n0.a.a.a.u0.d.a.a0.f.Z(5);
                throw null;
            } else if (d2 == null) {
                n0.a.a.a.u0.d.a.a0.f.Z(7);
                throw null;
            } else if (a2 != null) {
                n0.a.a.a.u0.d.a.a0.f fVar = new n0.a.a.a.u0.d.a.a0.f(o, null, z2, d2, b.a.DECLARATION, a2);
                n0.z.c.i.b(fVar, "JavaMethodDescriptor.cre….source(method)\n        )");
                n0.a.a.a.u0.d.a.b0.h x = m0.k.a.a.x(this.j, fVar, qVar, 0);
                List<w> A = qVar.A();
                ArrayList arrayList = new ArrayList(m0.k.a.a.A(A, 10));
                Iterator<T> it = A.iterator();
                while (it.hasNext()) {
                    r0 a3 = x.d.a(it.next());
                    if (a3 != null) {
                        arrayList.add(a3);
                    } else {
                        n0.z.c.i.e();
                        throw null;
                    }
                }
                b s = s(x, fVar, qVar.j());
                a q = q(qVar, arrayList, j(qVar, x), s.a);
                d0 d0Var = q.b;
                if (d0Var != null) {
                    Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
                    i0Var = m0.k.a.a.U(fVar, d0Var, h.a.a);
                } else {
                    i0Var = null;
                }
                i0 n = n();
                List<r0> list = q.d;
                List<w0> list2 = q.c;
                d0 d0Var2 = q.a;
                v vVar = qVar.F() ? v.ABSTRACT : qVar.x() ^ true ? v.OPEN : v.FINAL;
                z0 h2 = qVar.h();
                if (q.b != null) {
                    map = Collections.singletonMap(n0.a.a.a.u0.d.a.a0.f.J, n0.v.f.o(s.a));
                    n0.z.c.i.b(map, "java.util.Collections.si…(pair.first, pair.second)");
                } else {
                    map = m.f;
                }
                fVar.f1(i0Var, n, list, list2, d0Var2, vVar, h2, map);
                fVar.g1(q.e, s.b);
                if (!(!q.f.isEmpty())) {
                    return fVar;
                }
                n0.a.a.a.u0.d.a.z.k kVar = x.c.e;
                List<String> list3 = q.f;
                Objects.requireNonNull((k.a) kVar);
                if (list3 == null) {
                    k.a.a(6);
                    throw null;
                }
                throw new UnsupportedOperationException("Should not be called");
            } else {
                n0.a.a.a.u0.d.a.a0.f.Z(8);
                throw null;
            }
        } else {
            n0.z.c.i.f("method");
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0115  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final n0.a.a.a.u0.d.a.b0.n.k.b s(n0.a.a.a.u0.d.a.b0.h r21, n0.a.a.a.u0.b.s r22, java.util.List<? extends n0.a.a.a.u0.d.a.d0.y> r23) {
        /*
        // Method dump skipped, instructions count: 359
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.a.b0.n.k.s(n0.a.a.a.u0.d.a.b0.h, n0.a.a.a.u0.b.s, java.util.List):n0.a.a.a.u0.d.a.b0.n.k$b");
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("Lazy scope for ");
        s.append(o());
        return s.toString();
    }
}
